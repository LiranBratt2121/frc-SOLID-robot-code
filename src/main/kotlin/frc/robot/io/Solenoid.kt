package frc.robot.io

interface Solenoid {
    fun set(extended: Boolean)
    fun isExtended(): Boolean
    fun toggle()
}
