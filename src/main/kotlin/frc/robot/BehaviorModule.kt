package frc.robot

import frc.robot.behavior.*
import frc.robot.controllers.DriverController

class BehaviorModule(private val subsystems: SubsystemsModule) {
    private val controller = DriverController()

    fun getAll(): List<Behavior> = with(subsystems) {
        listOf(
            ManualDriveBehavior(drivetrain, controller),
            IntakeBehavior(drivetrain, intake, feeder, controller),
            ShootBehavior(drivetrain, shooter, hood, feeder, vision, controller),
            ClimbBehavior(climber, drivetrain, controller)
        )
    }
}
