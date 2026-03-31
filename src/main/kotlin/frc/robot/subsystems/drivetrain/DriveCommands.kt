package frc.robot.subsystems.drivetrain

import edu.wpi.first.math.kinematics.ChassisSpeeds
import edu.wpi.first.wpilibj2.command.RunCommand
import frc.robot.controllers.DriverController
import frc.robot.subsystems.drivetrain.DrivetrainSubsystem.Companion.MAX_ANGULAR_SPEED_RAD_S
import frc.robot.subsystems.drivetrain.DrivetrainSubsystem.Companion.MAX_SPEED_MPS

fun DrivetrainSubsystem.manualDriveCommand(controller: DriverController) = RunCommand({
    driveFieldRelative(ChassisSpeeds(
        controller.getLeftY() * MAX_SPEED_MPS,
        controller.getLeftX() * MAX_SPEED_MPS,
        controller.getRightX() * MAX_ANGULAR_SPEED_RAD_S
    ))
}, this)

fun DrivetrainSubsystem.autoAimDriveCommand(controller: DriverController, rotation: () -> Double) = RunCommand({
    driveFieldRelative(ChassisSpeeds(
        controller.getLeftY() * MAX_SPEED_MPS,
        controller.getLeftX() * MAX_SPEED_MPS,
        rotation() * MAX_ANGULAR_SPEED_RAD_S
    ))
}, this)
