package ro.gearmaniacs.teamcode.components.subsystems.turret

import com.qualcomm.robotcore.util.ElapsedTime
import ro.gearmaniacs.teamcode.RTPAxon

import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sign
import ro.gearmaniacs.teamcode.components.hardware.RobotHardware
import ro.gearmaniacs.teamcode.myaxon

class TurretAimer(private val axon: RTPAxon) {

    //var gearRatio = RobotHardware.TURRET_GEAR_RATIO
    //var limitDeg = RobotHardware.TURRET_LIMIT_DEG
    //var flipHysteresisDeg = RobotHardware.TURRET_FLIP_HYSTERESIS
    //var kStatic = 0.0

    private var flipped = false

    //fun turretAngleDeg(): Double = axon.totalRotation / gearRatio

    fun aimAtGoal(robotX: Double, robotY: Double, robotHeadingRad: Double,
                  goalX: Double, goalY: Double) {
        val toGoalRad = atan2(goalY - robotY, goalX - robotX)
        val toGoalDeg = Math.toDegrees(toGoalRad)
        val headingDeg = Math.toDegrees(robotHeadingRad)
        //val desiredOutDeg = wrapDeg(toGoalDeg - headingDeg)
        //aimToOutputAngleDeg(desiredOutDeg)
    }

    private fun aimToOutputAngleDeg(desiredOutputDeg: Double) {
        /*
        val desired = wrapDeg(desiredOutputDeg)
        val normal = wrapDeg(desired)
        val flipped180 = wrapDeg(desired + 180.0)

        val normalOk = abs(normal) <= limitDeg
        val flipOk = abs(flipped180) <= limitDeg

        val (chooseFlip, chosenOut) = when {
            normalOk && flipOk -> {
                val preferFlip = if (flipped) {
                    abs(flipped180) <= abs(normal) + flipHysteresisDeg
                } else {
                    abs(flipped180) + flipHysteresisDeg < abs(normal)
                }
                preferFlip to if (preferFlip) flipped180 else normal
            }
            normalOk -> false to normal
            flipOk -> true to flipped180
            else -> {
                val pickFlip = abs(flipped180) < abs(normal)
                pickFlip to clampDeg(if (pickFlip) flipped180 else normal, limitDeg)
            }
            */

        }
/*
        flipped = chooseFlip
        val err = chosenOut - turretAngleDeg()
        if (kStatic > 0.0 && abs(err) > 1.0) {
            val ff = kStatic * sign(err)
            axon.setPower(ff)
        }

        val servoTarget = chosenOut * gearRatio
        axon.setTargetRotation(servoTarget)

 */
    }

    //fun isFlipped(): Boolean = flipped
    //fun update() = axon.update()

    //private fun wrapDeg(a: Double): Double {
     /*
        var x = a % 360.0
        if (x <= -180.0) x += 360.0
        if (x > 180.0) x -= 360.0
        return x
        */
    //}

    //private fun clampDeg(a: Double, lim: Double): Double =
        //max(-lim, min(lim, a))

