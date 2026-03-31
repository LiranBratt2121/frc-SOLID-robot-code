package frc.robot.subsystems.drivetrain

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.kinematics.SwerveModulePosition
import edu.wpi.first.math.kinematics.SwerveModuleState
import frc.robot.io.AbsoluteEncoder
import frc.robot.io.Motor

class SwerveModule(
    private val driveMotor: Motor,
    private val steerMotor: Motor,
    private val absoluteEncoder: AbsoluteEncoder
) {
    private val steerPid = PIDController(STEER_KP, 0.0, 0.0).apply {
        enableContinuousInput(-180.0, 180.0)
    }

    fun setDesiredState(desiredState: SwerveModuleState) {
        val currentAngle = Rotation2d.fromDegrees(absoluteEncoder.getAbsoluteAngleDegrees())
        val optimized = SwerveModuleState.optimize(desiredState, currentAngle)

        val driveVolts = (optimized.speedMetersPerSecond / MAX_SPEED_MPS) * 12.0
        val steerVolts = steerPid.calculate(currentAngle.degrees, optimized.angle.degrees)

        driveMotor.setVoltage(driveVolts.coerceIn(-12.0, 12.0))
        steerMotor.setVoltage(steerVolts.coerceIn(-12.0, 12.0))
    }

    fun getState() = SwerveModuleState(
        driveMotor.getVelocityRpm() / 60.0 * WHEEL_CIRCUMFERENCE_METERS / DRIVE_GEAR_RATIO,
        Rotation2d.fromDegrees(absoluteEncoder.getAbsoluteAngleDegrees())
    )

    fun getPosition() = SwerveModulePosition(
        driveMotor.getPositionRotations() * WHEEL_CIRCUMFERENCE_METERS / DRIVE_GEAR_RATIO,
        Rotation2d.fromDegrees(absoluteEncoder.getAbsoluteAngleDegrees())
    )

    fun stop() { driveMotor.setVoltage(0.0); steerMotor.setVoltage(0.0) }

    companion object {
        const val STEER_KP = 0.5
        const val MAX_SPEED_MPS = 4.5
        const val WHEEL_CIRCUMFERENCE_METERS = Math.PI * 0.1016 // 4 inch wheel
        const val DRIVE_GEAR_RATIO = 6.75 // SDS MK4i L2
    }
}
