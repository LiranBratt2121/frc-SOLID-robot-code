package frc.robot.controllers

import edu.wpi.first.math.MathUtil
import edu.wpi.first.wpilibj.XboxController

class DriverController(port: Int = 0) {
    private val controller = XboxController(port)

    fun getLeftY() = MathUtil.applyDeadband(-controller.leftY, DEADBAND)
    fun getLeftX() = MathUtil.applyDeadband(-controller.leftX, DEADBAND)
    fun getRightX() = MathUtil.applyDeadband(-controller.rightX, DEADBAND)
    fun getRightY() = MathUtil.applyDeadband(-controller.rightY, DEADBAND)

    fun isIntakeHeld() = controller.leftBumperButton
    fun isShootHeld() = controller.rightBumperButton
    fun isClimbTogglePressed() = controller.startButton

    companion object {
        const val DEADBAND = 0.1
    }
}
