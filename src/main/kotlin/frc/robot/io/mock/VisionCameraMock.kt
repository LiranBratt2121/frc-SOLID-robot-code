package frc.robot.io.mock

import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.wpilibj.Timer
import frc.robot.io.VisionCamera

class VisionCameraMock : VisionCamera {
    var hasTarget = false
    var yawDegrees = 0.0
    var pitchDegrees = 0.0
    var estimatedPose: Pose2d? = null

    override fun hasTarget() = hasTarget
    override fun getTargetYawDegrees() = yawDegrees
    override fun getTargetPitchDegrees() = pitchDegrees
    override fun getTargetAreaPercent() = 0.0
    override fun getLatencyMs() = 0.0
    override fun getEstimatedRobotPose() = estimatedPose
    override fun getPoseTimestampSeconds() = Timer.getFPGATimestamp()
}
