package frc.robot.behavior

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.Commands
import edu.wpi.first.wpilibj2.command.RunCommand
import frc.robot.controllers.DriverController
import frc.robot.subsystems.drivetrain.DrivetrainSubsystem
import frc.robot.subsystems.drivetrain.autoAimDriveCommand
import frc.robot.subsystems.drivetrain.manualDriveCommand
import frc.robot.subsystems.feeder.FeederSubsystem
import frc.robot.subsystems.hood.HoodSubsystem
import frc.robot.subsystems.shooter.ShooterSubsystem
import frc.robot.subsystems.vision.VisionSubsystem

class ShootBehavior(
    private val drivetrain: DrivetrainSubsystem,
    private val shooter: ShooterSubsystem,
    private val hood: HoodSubsystem,
    private val feeder: FeederSubsystem,
    private val vision: VisionSubsystem,
    private val controller: DriverController
) : Behavior {
    private val aimPid = PIDController(AIM_kP, 0.0, AIM_kD).apply {
        setTolerance(AIM_TOLERANCE_DEG)
    }

    override fun shouldRun() = controller.isShootHeld() && feeder.hasCargo()
    override fun priority() = 10

    override fun getCommand(): Command =
        // Phase 1: auto-aim drivetrain + spin up + adjust hood
        drivetrain.autoAimDriveCommand(controller, ::aimRotation)
            .alongWith(RunCommand(::prepareShot, shooter, hood))
            .until(::isReadyToShoot)
            // Phase 2: feed while driver resumes manual control
            .andThen(
                drivetrain.manualDriveCommand(controller)
                    .alongWith(RunCommand({ feeder.feed(FEED_SPEED) }, feeder))
                    .until { !feeder.hasCargo() }
            )
            .andThen(Commands.runOnce({ shooter.stop(); feeder.stop() }, shooter, feeder))

    private fun aimRotation() = if (vision.hasTarget())
        aimPid.calculate(vision.getTargetYawDegrees(), 0.0)
    else
        controller.getRightX()

    private fun prepareShot() {
        val dist = vision.getDistanceToTargetMeters()
        shooter.setTargetRpm(dist.toShooterRpm())
        hood.setAngleDegrees(dist.toHoodAngle())
    }

    private fun isReadyToShoot() = shooter.isReady() && hood.isAtTarget() && aimPid.atSetpoint()

    private fun Double.toShooterRpm() = (BASE_RPM + this * RPM_PER_METER).coerceIn(MIN_RPM, MAX_RPM)
    private fun Double.toHoodAngle() = (BASE_HOOD_ANGLE + this * ANGLE_PER_METER).coerceIn(HoodSubsystem.MIN_ANGLE, HoodSubsystem.MAX_ANGLE)

    companion object {
        const val BASE_RPM = 3000.0
        const val RPM_PER_METER = 250.0
        const val MIN_RPM = 2500.0
        const val MAX_RPM = 5000.0

        const val BASE_HOOD_ANGLE = 20.0
        const val ANGLE_PER_METER = 4.0

        const val AIM_kP = 0.05
        const val AIM_kD = 0.002
        const val AIM_TOLERANCE_DEG = 2.0

        const val FEED_SPEED = 1.0
    }
}
