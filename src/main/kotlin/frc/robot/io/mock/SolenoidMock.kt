package frc.robot.io.mock

import frc.robot.io.Solenoid

class SolenoidMock : Solenoid {
    private var extended = false
    override fun set(extended: Boolean) { this.extended = extended }
    override fun isExtended() = extended
    override fun toggle() { extended = !extended }
}
