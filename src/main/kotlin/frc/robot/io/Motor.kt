package frc.robot.io

interface Motor {
    fun setVoltage(volts: Double)
    fun setVelocityRpm(rpm: Double)
    fun setPositionRotations(rotations: Double)
    fun getVelocityRpm(): Double
    fun getPositionRotations(): Double
    fun getCurrentAmps(): Double
    fun getTempCelsius(): Double
}
