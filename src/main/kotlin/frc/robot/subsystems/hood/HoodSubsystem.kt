package frc.robot.subsystems.hood

import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.robot.io.AbsoluteEncoder
import frc.robot.io.Motor
import kotlin.math.abs

class HoodSubsystem(
    private val motor: Motor,
    private val encoder: AbsoluteEncoder
) : SubsystemBase() {
    private var targetDegrees = MIN_ANGLE

    fun setAngleDegrees(degrees: Double) {
        targetDegrees = degrees.coerceIn(MIN_ANGLE, MAX_ANGLE)
        motor.setPositionRotations(targetDegrees / 360.0 * GEAR_RATIO)
    }

    fun getAngleDegrees() = encoder.getAbsoluteAngleDegrees()
    fun isAtTarget() = abs(getAngleDegrees() - targetDegrees) < TOLERANCE_DEG

    companion object {
        const val MIN_ANGLE = 20.0
        const val MAX_ANGLE = 60.0
        const val TOLERANCE_DEG = 0.5
        const val GEAR_RATIO = 10.0
    }
}
