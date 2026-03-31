package frc.robot.io.mock

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.math.system.plant.LinearSystemId
import edu.wpi.first.wpilibj.Timer
import edu.wpi.first.wpilibj.simulation.DCMotorSim
import frc.robot.io.Motor

class MotorMock(
    motorType: DCMotor = DCMotor.getFalcon500(1),
    gearing: Double = 1.0,
    moiKgM2: Double = 0.001,
    velocityPidGains: Triple<Double, Double, Double> = Triple(0.01, 0.0, 0.0),
    positionPidGains: Triple<Double, Double, Double> = Triple(0.5, 0.0, 0.0)
) : Motor {
    private val sim = DCMotorSim(LinearSystemId.createDCMotorSystem(motorType, moiKgM2, gearing), motorType)
    private var lastTime = Timer.getFPGATimestamp()

    private var targetRpm: Double? = null
    private var targetRotations: Double? = null
    private val velocityPid = PIDController(velocityPidGains.first, velocityPidGains.second, velocityPidGains.third)
    private val positionPid = PIDController(positionPidGains.first, positionPidGains.second, positionPidGains.third)

    private fun tick() {
        val now = Timer.getFPGATimestamp()
        val dt = now - lastTime
        if (dt < 1e-6) return
        lastTime = now

        targetRpm?.let {
            sim.setInputVoltage(velocityPid.calculate(sim.angularVelocityRPM, it).coerceIn(-12.0, 12.0))
        }

        targetRotations?.let {
            sim.setInputVoltage(positionPid.calculate(sim.angularPositionRotations, it).coerceIn(-12.0, 12.0))
        }

        sim.update(dt)
    }

    override fun setVoltage(volts: Double) {
        targetRpm = null; targetRotations = null
        sim.setInputVoltage(volts.coerceIn(-12.0, 12.0))
    }

    override fun setVelocityRpm(rpm: Double) {
        targetRotations = null; targetRpm = rpm
    }

    override fun setPositionRotations(rotations: Double) {
        targetRpm = null; targetRotations = rotations
    }

    override fun getVelocityRpm(): Double = tick().run { sim.angularVelocityRPM }
    override fun getPositionRotations(): Double = tick().run { sim.angularPositionRotations }
    override fun getCurrentAmps(): Double = sim.currentDrawAmps
    override fun getTempCelsius(): Double = 0.0
}
