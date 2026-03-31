package frc.robot.behavior

import edu.wpi.first.wpilibj2.command.Command

interface Behavior {
    fun shouldRun() : Boolean
    fun priority(): Int
    fun getCommand(): Command
}