package frc.robot.subsystems.intake

import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.robot.io.Motor
import frc.robot.io.Solenoid

class IntakeSubsystem(
    private val rollerMotor: Motor,
    private val piston: Solenoid
) : SubsystemBase() {
    fun deploy() = piston.set(true)

    fun retract() {
        piston.set(false);
        rollerMotor.setVoltage(0.0)
    }

    fun runRollers(speed: Double) = rollerMotor.setVoltage(speed * 12.0)
    fun stopRollers() = rollerMotor.setVoltage(0.0)
    fun isDeployed() = piston.isExtended()
}
