package ro.gearmaniacs.teamcode.commands.subsystemcommands

import com.pedropathing.follower.Follower
import dev.nextftc.core.commands.Command
import ro.gearmaniacs.teamcode.components.subsystems.turret.TurretSubsystem

/**
 * Command that continuously points the turret toward a fixed global goal
 * using the live robot pose from Pedro follower.
 */
class AimAtGoalCommand(
    private val turret: TurretSubsystem,
    private val follower: Follower,
    private val goalX: Double,
    private val goalY: Double
) : Command() {

    init {
        requires(turret)
        setInterruptible(true)
    }

    override val isDone: Boolean
        get() = false // run until canceled

    override fun start() {
        //turret.resetPID()
    }

    override fun update() {
        /*
        val pose = follower.pose
        turret.aimAtGoal(
            robotX = pose.x,
            robotY = pose.y,
            robotHeadingRad = pose.heading,
            goalX = goalX,
            goalY = goalY
        )
        */

    }

    override fun stop(interrupted: Boolean) {
        //if (interrupted) turret.stopTurret()
    }
}




