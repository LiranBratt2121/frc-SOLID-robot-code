package frc.robot.io

import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.geometry.Rotation3d

interface Gyro {
    fun getYaw(): Rotation2d
    fun getPitch(): Rotation2d
    fun getRoll(): Rotation2d
    fun getRotation3d(): Rotation3d
    fun isConnected(): Boolean
    fun reset()
}
