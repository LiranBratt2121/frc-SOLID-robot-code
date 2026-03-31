package frc.robot.subsystems.vision

import frc.robot.io.VisionCamera
import kotlin.math.tan

class VisionSubsystem(private val camera: VisionCamera) {
    fun hasTarget() = camera.hasTarget()
    fun getTargetYawDegrees() = camera.getTargetYawDegrees()

    fun getDistanceToTargetMeters(): Double {
        if (!camera.hasTarget()) return 0.0

        val angle = Math.toRadians(MOUNT_ANGLE_DEG + camera.getTargetPitchDegrees())
        return (TARGET_HEIGHT_M - CAMERA_HEIGHT_M) / tan(angle)
    }

    fun getEstimatedPose() = camera.getEstimatedRobotPose()
    fun getPoseTimestamp() = camera.getPoseTimestampSeconds()

    companion object {
        const val MOUNT_ANGLE_DEG = 30.0
        const val CAMERA_HEIGHT_M = 0.6
        const val TARGET_HEIGHT_M = 2.64
    }
}
