package frc.robot.subsystems.shooter

import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.robot.io.Motor
import kotlin.math.abs

class ShooterSubsystem(
    private val topMotor: Motor,
    private val bottomMotor: Motor
) : SubsystemBase() {
    private var targetRpm = 0.0

    fun setTargetRpm(rpm: Double) {
        targetRpm = rpm
        topMotor.setVelocityRpm(rpm)
        bottomMotor.setVelocityRpm(rpm)
    }

    fun isReady() = targetRpm > 0 && abs(topMotor.getVelocityRpm() - targetRpm) < RPM_TOLERANCE

    fun stop() {
        targetRpm = 0.0
        topMotor.setVoltage(0.0)
        bottomMotor.setVoltage(0.0)
    }

    fun getVelocityRpm() = topMotor.getVelocityRpm()

    companion object {
        const val RPM_TOLERANCE = 50.0
    }
}
