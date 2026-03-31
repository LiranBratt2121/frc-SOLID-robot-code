package frc.robot.subsystems.climber

import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.robot.io.BeamBreak
import frc.robot.io.Motor

class ClimberSubsystem(
    private val motor: Motor,
    private val topLimit: BeamBreak,
    private val bottomLimit: BeamBreak
) : SubsystemBase() {
    fun extend(speed: Double) {
        if (!topLimit.isTriggered()) motor.setVoltage(speed.coerceIn(0.0, 1.0) * 12.0)
        else stop()
    }

    fun retract(speed: Double) {
        if (!bottomLimit.isTriggered()) motor.setVoltage(-speed.coerceIn(0.0, 1.0) * 12.0)
        else stop()
    }

    fun stop() = motor.setVoltage(0.0)
    fun isAtTop() = topLimit.isTriggered()
    fun isAtBottom() = bottomLimit.isTriggered()
}
