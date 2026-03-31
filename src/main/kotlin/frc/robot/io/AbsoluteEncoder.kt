package frc.robot.io

interface AbsoluteEncoder {
    fun getAbsoluteAngleDegrees(): Double
    fun getVelocityDegreesPerSec(): Double
}
