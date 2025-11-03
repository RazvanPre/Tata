package ro.gearmaniacs.teamcode.components.subsystems.turret

import dev.nextftc.core.subsystems.Subsystem
import ro.gearmaniacs.teamcode.RTPAxon

class TurretSubsystem(
    private val axon: RTPAxon,
    private val gearRatio: Double,
    private val limitDeg: Double,
    private val flipHysteresis: Double
) : Subsystem {
    /*
    private val aimer = TurretAimer(axon).apply {
        this.gearRatio = gearRatio
        this.limitDeg = limitDeg
        this.flipHysteresisDeg = flipHysteresis
    }
*/
    override fun periodic() {
        //aimer.update()
    }

    //fun aimAtGoal(
        /*
        robotX: Double,
        robotY: Double,
        robotHeadingRad: Double,
        goalX: Double,
        goalY: Double
    ) = aimer.aimAtGoal(robotX, robotY, robotHeadingRad, goalX, goalY)

    fun turretAngleDeg(): Double = aimer.turretAngleDeg()
    fun isFlipped(): Boolean = aimer.isFlipped()

    fun resetPID() = axon.resetPID()
    fun stopTurret() = axon.setPower(0.0)
    */

}
