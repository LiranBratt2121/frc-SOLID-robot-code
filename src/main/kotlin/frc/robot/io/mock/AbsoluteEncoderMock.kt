package frc.robot.io.mock

import frc.robot.io.AbsoluteEncoder

class AbsoluteEncoderMock(private val offsetDegrees: Double = 0.0) : AbsoluteEncoder {
    override fun getAbsoluteAngleDegrees() = offsetDegrees
    override fun getVelocityDegreesPerSec() = 0.0
}
