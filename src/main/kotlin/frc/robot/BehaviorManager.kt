package frc.robot

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.CommandScheduler
import frc.robot.behavior.Behavior

class BehaviorManager(private val behaviors: List<Behavior>) {
    private var currentCommand: Command? = null
    private var currentBehavior: Behavior? = null

    fun periodic() {
        val bestBehavior = behaviors
            .asSequence()
            .filter { it.shouldRun() }
            .maxByOrNull { it.priority() }
            ?: return

        if (currentBehavior !== bestBehavior) {
            currentCommand?.cancel()
            currentBehavior = bestBehavior
            currentCommand = bestBehavior.getCommand()

            CommandScheduler
                .getInstance()
                .schedule(currentCommand)
        }
    }

    fun cancelAll() {
        currentCommand?.cancel()
        currentCommand = null
        currentBehavior = null
    }
}