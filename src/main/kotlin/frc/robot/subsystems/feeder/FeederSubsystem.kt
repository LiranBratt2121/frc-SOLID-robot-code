package frc.robot.subsystems.feeder

import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.robot.io.BeamBreak
import frc.robot.io.Motor

class FeederSubsystem(
    private val motor: Motor,
    private val bottomSensor: BeamBreak,
    private val topSensor: BeamBreak
) : SubsystemBase() {
    fun feed(speed: Double) = motor.setVoltage(speed * 12.0)
    fun stop() = motor.setVoltage(0.0)
    fun isCargoAtTop() = topSensor.isTriggered()
    fun isCargoAtBottom() = bottomSensor.isTriggered()
    fun hasCargo() = topSensor.isTriggered() || bottomSensor.isTriggered()
}
