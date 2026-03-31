package frc.robot.io.mock

import frc.robot.io.BeamBreak

class BeamBreakMock : BeamBreak {
    var triggered = false
    override fun isTriggered() = triggered
}
