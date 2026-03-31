package frc.robot

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.Commands

class RobotContainer {
    private val subsystems = SubsystemsModule()
    private val behaviors = BehaviorModule(subsystems)
    val behaviorManager = BehaviorManager(behaviors.getAll())

    init {
        configureBindings()
    }

    private fun configureBindings() {}

    val autonomousCommand: Command
        get() = Commands.print("No autonomous command configured")
}
