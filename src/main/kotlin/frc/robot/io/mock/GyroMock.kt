package frc.robot.io.mock

import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.geometry.Rotation3d
import frc.robot.io.Gyro

class GyroMock : Gyro {
    override fun getYaw() = Rotation2d()
    override fun getPitch() = Rotation2d()
    override fun getRoll() = Rotation2d()
    override fun getRotation3d() = Rotation3d()
    override fun isConnected() = true
    override fun reset() {}
}
