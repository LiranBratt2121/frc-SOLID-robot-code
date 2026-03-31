package frc.robot.behavior

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.Commands
import edu.wpi.first.wpilibj2.command.RunCommand
import frc.robot.controllers.DriverController
import frc.robot.subsystems.drivetrain.DrivetrainSubsystem
import frc.robot.subsystems.drivetrain.manualDriveCommand
import frc.robot.subsystems.feeder.FeederSubsystem
import frc.robot.subsystems.intake.IntakeSubsystem

class IntakeBehavior(
    private val drivetrain: DrivetrainSubsystem,
    private val intake: IntakeSubsystem,
    private val feeder: FeederSubsystem,
    private val controller: DriverController
) : Behavior {
    override fun shouldRun() = controller.isIntakeHeld() && !feeder.isCargoAtTop()
    override fun priority() = 5

    override fun getCommand(): Command =
        Commands.runOnce({ intake.deploy() }, intake)
            .andThen(
                drivetrain.manualDriveCommand(controller)
                    .alongWith(RunCommand(::runIntake, intake, feeder))
                    .until { feeder.isCargoAtTop() }
            )
            .andThen(Commands.runOnce(::cleanup, intake, feeder))

    private fun runIntake() {
        intake.runRollers(ROLLER_SPEED)
        feeder.feed(FEEDER_SPEED)
    }

    private fun cleanup() {
        intake.retract()
        intake.stopRollers()
        feeder.stop()
    }

    companion object {
        const val ROLLER_SPEED = 1.0
        const val FEEDER_SPEED = 0.4
    }
}
