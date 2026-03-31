# FRC Behavior Model - 2022 Rapid React

A behavior-based WPILib robot framework written in Kotlin for the 2022 FRC Rapid React game. The robot is a swerve drive with a shooter, hood, intake, feeder, climber, and vision system.

## Core Idea: Behavior System

Instead of binding every button to a command in `RobotContainer`, the robot is controlled by **behaviors** - objects that describe when they should be active and what to do when they are.

`BehaviorManager` runs every periodic cycle:
1. Filters all behaviors to those where `shouldRun()` is true
2. Picks the single highest-`priority()` one
3. Schedules its command, cancelling the previous if it changed

Only one behavior is active at a time. Parallelism (e.g. driving while shooting) happens inside the behavior's command using `alongWith`, `andThen`, and `until`.

### Behaviors

| Behavior | Priority | Condition | What it does |
|---|---|---|---|
| `ManualDriveBehavior` | 0 | always | Driver controls drivetrain |
| `IntakeBehavior` | 5 | intake held + no cargo at top | Deploys intake, runs rollers and feeder until cargo loaded |
| `ShootBehavior` | 10 | shoot held + has cargo | Phase 1: auto-aim + spin up + adjust hood. Phase 2: feed while driver drives manually |
| `ClimbBehavior` | 20 | climb mode toggled on | Runs climber with right stick; toggle button edge-detected inside the behavior |

## Architecture

### Hardware Abstraction (Composition over Inheritance)

Subsystems never import hardware classes directly. They take hardware **interfaces** as constructor parameters:

```
io/
  Motor.kt             - setVoltage, setVelocityRpm, setPositionRotations, getVelocityRpm, ...
  AbsoluteEncoder.kt
  Gyro.kt
  VisionCamera.kt
  BeamBreak.kt
  Solenoid.kt

io/mock/               - Simulation implementations (DCMotorSim, settable stubs)
io/talonfx/            - Real hardware (TalonFX via Phoenix 6)
```

Control logic (PID, Motion Magic) lives inside the motor implementation, not the subsystem. The subsystem calls `motor.setVelocityRpm(3000.0)` and the implementation decides whether to use Motion Magic, a software PID, or a physics sim.

### Subsystems

```
subsystems/
  drivetrain/
    SwerveModule.kt        - drive motor + steer motor + absolute encoder; steer PID with continuous input
    DrivetrainSubsystem.kt - 4x SwerveModule + Gyro; SwerveDrivePoseEstimator; driveFieldRelative()
    DriveCommands.kt       - manualDriveCommand() and autoAimDriveCommand() as extension functions
  shooter/ShooterSubsystem.kt   - two motors; setTargetRpm(); isReady() within RPM tolerance
  hood/HoodSubsystem.kt         - position-controlled motor; setAngleDegrees(); isAtTarget()
  intake/IntakeSubsystem.kt     - roller motor + solenoid piston
  feeder/FeederSubsystem.kt     - motor + two beam-break sensors (bottom and top)
  climber/ClimberSubsystem.kt   - motor + limit switches
  vision/VisionSubsystem.kt     - plain class (no SubsystemBase); distance from pitch angle geometry
```

### Wiring

```
SubsystemsModule.kt   - creates all subsystems wired with mock implementations
BehaviorModule.kt     - creates all behavior instances
RobotContainer.kt     - wires SubsystemsModule -> BehaviorModule -> BehaviorManager
Robot.kt              - calls behaviorManager.periodic() each loop
```

## Key Design Decisions

**Single-winner behaviors**: only one behavior runs at a time, forcing clarity about robot state. Higher-priority behaviors that need driving take `DrivetrainSubsystem` as a dependency and include it in their command - the drivetrain is never left uncontrolled.

**No PID in subsystems**: subsystems express intent (`setVelocityRpm`), implementations decide how. Swapping CTRE Motion Magic for a simulated PID requires zero subsystem changes.

**Vision is not a subsystem**: it owns no hardware exclusively and just reads data - no reason for `SubsystemBase`.

**ClimbMode state lives in `ClimbBehavior`**: the behavior is responsible for its own activation logic, not the controller or container.

