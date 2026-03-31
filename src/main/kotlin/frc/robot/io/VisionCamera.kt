package frc.robot.io

import edu.wpi.first.math.geometry.Pose2d

interface VisionCamera {
    fun hasTarget(): Boolean
    fun getTargetYawDegrees(): Double
    fun getTargetPitchDegrees(): Double
    fun getTargetAreaPercent(): Double
    fun getLatencyMs(): Double
    fun getEstimatedRobotPose(): Pose2d?
    fun getPoseTimestampSeconds(): Double
}
