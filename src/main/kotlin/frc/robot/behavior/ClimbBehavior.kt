package frc.robot.behavior

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.Commands
import edu.wpi.first.wpilibj2.command.RunCommand
import frc.robot.controllers.DriverController
import frc.robot.subsystems.climber.ClimberSubsystem
import frc.robot.subsystems.drivetrain.DrivetrainSubsystem
import frc.robot.subsystems.drivetrain.manualDriveCommand

class ClimbBehavior(
    private val climber: ClimberSubsystem,
    private val drivetrain: DrivetrainSubsystem,
    private val controller: DriverController
) : Behavior {
    private var climbMode = false
    private var prevTogglePressed = false

    override fun shouldRun(): Boolean {
        val pressed = controller.isClimbTogglePressed()

        if (pressed && !prevTogglePressed)  {
            climbMode = !climbMode
        }

        prevTogglePressed = pressed
        return climbMode
    }

    override fun priority() = 20

    override fun getCommand(): Command = Commands.parallel(
        drive(),
        RunCommand(::controlClimber, climber),
    )

    private fun drive() = drivetrain.manualDriveCommand(controller)

    private fun controlClimber() {
        val speed = controller.getRightY()

        when {
            speed > DEADBAND -> climber.extend(speed)
            speed < -DEADBAND -> climber.retract(-speed)
            else -> climber.stop()
        }
    }

    companion object {
        const val DEADBAND = 0.1
    }
}
