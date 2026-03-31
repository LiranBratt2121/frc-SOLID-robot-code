package frc.robot.behavior

import edu.wpi.first.wpilibj2.command.Command
import frc.robot.controllers.DriverController
import frc.robot.subsystems.drivetrain.DrivetrainSubsystem
import frc.robot.subsystems.drivetrain.manualDriveCommand

class ManualDriveBehavior(
    private val drivetrain: DrivetrainSubsystem,
    private val controller: DriverController
) : Behavior {
    override fun shouldRun() = true
    override fun priority() = 0
    override fun getCommand(): Command = drivetrain.manualDriveCommand(controller)
}
