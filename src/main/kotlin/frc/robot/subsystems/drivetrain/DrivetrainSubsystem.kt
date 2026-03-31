package frc.robot.subsystems.drivetrain

import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.geometry.Translation2d
import edu.wpi.first.math.kinematics.ChassisSpeeds
import edu.wpi.first.math.kinematics.SwerveDriveKinematics
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.robot.io.Gyro

class DrivetrainSubsystem(
    private val frontLeft: SwerveModule,
    private val frontRight: SwerveModule,
    private val backLeft: SwerveModule,
    private val backRight: SwerveModule,
    private val gyro: Gyro
) : SubsystemBase() {
    val kinematics = SwerveDriveKinematics(
        Translation2d(TRACK_WIDTH / 2, WHEELBASE / 2),
        Translation2d(TRACK_WIDTH / 2, -WHEELBASE / 2),
        Translation2d(-TRACK_WIDTH / 2, WHEELBASE / 2),
        Translation2d(-TRACK_WIDTH / 2, -WHEELBASE / 2)
    )

    private val poseEstimator = SwerveDrivePoseEstimator(
        kinematics, gyro.getYaw(),
        arrayOf(
            frontLeft.getPosition(),
            frontRight.getPosition(),
            backLeft.getPosition(),
            backRight.getPosition()
        ),
        Pose2d()
    )

    override fun periodic() {
        poseEstimator.update(
            gyro.getYaw(),
            arrayOf(
                frontLeft.getPosition(),
                frontRight.getPosition(),
                backLeft.getPosition(),
                backRight.getPosition()
            )
        )
    }

    fun drive(speeds: ChassisSpeeds) {
        val states = kinematics.toSwerveModuleStates(speeds)
        SwerveDriveKinematics.desaturateWheelSpeeds(
            states,
            SwerveModule.MAX_SPEED_MPS
        )

        frontLeft.setDesiredState(states[0])
        frontRight.setDesiredState(states[1])
        backLeft.setDesiredState(states[2])
        backRight.setDesiredState(states[3])
    }

    fun driveFieldRelative(speeds: ChassisSpeeds) =
        drive(ChassisSpeeds.fromFieldRelativeSpeeds(speeds, gyro.getYaw()))

    fun getPose(): Pose2d = poseEstimator.estimatedPosition
    fun getHeading(): Rotation2d = gyro.getYaw()
    fun addVisionMeasurement(pose: Pose2d, timestampSeconds: Double) =
        poseEstimator.addVisionMeasurement(pose, timestampSeconds)

    fun resetPose(pose: Pose2d) = poseEstimator.resetPosition(
        gyro.getYaw(),
        arrayOf(frontLeft.getPosition(), frontRight.getPosition(), backLeft.getPosition(), backRight.getPosition()),
        pose
    )

    fun stop() {
        frontLeft.stop()
        frontRight.stop()
        backLeft.stop()
        backRight.stop()
    }

    companion object {
        const val TRACK_WIDTH = 0.6096
        const val WHEELBASE = 0.6096
        const val MAX_SPEED_MPS = SwerveModule.MAX_SPEED_MPS
        const val MAX_ANGULAR_SPEED_RAD_S = Math.PI
    }
}
