package ro.gearmaniacs.teamcode.opmode.teleop

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.config.Config
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.qualcomm.robotcore.eventloop.opmode.OpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.pedropathing.follower.Follower
import com.pedropathing.geometry.Pose
import ro.gearmaniacs.teamcode.components.hardware.RobotHardware
import ro.gearmaniacs.teamcode.pedro.Constants
import java.lang.Math.toDegrees
import kotlin.math.atan2
import kotlin.math.abs

@Config
@TeleOp(name = "Turret Pedro Aim Test", group = "Test")
class TurretPedroAimTest : OpMode() {

    companion object {
        // Dashboard-tunable parameters
        @JvmField
        var GOAL_X = 36.0
        @JvmField
        var GOAL_Y = 36.0
        @JvmField
        var START_X = 0.0
        @JvmField
        var START_Y = 0.0
        @JvmField
        var START_HEADING_DEG = 0.0
    }

    private var lastTargetDeg: Double? = null


    private lateinit var robot: RobotHardware
    private lateinit var follower: Follower
    private val dashboard = FtcDashboard.getInstance()

    override fun init() {
        /*
    }
        telemetry = MultipleTelemetry(telemetry, dashboard.telemetry)

        // === Initialize hardware (includes turret) ===
        robot = RobotHardware.getInstance()
        robot.init(hardwareMap)

        // === Initialize Pedro follower ===
        follower = Constants.createFollower(hardwareMap)!!
        follower.setStartingPose(Pose(START_X, START_Y, Math.toRadians(START_HEADING_DEG)))
        follower.update()

        // === Ready message ===
        telemetry.addLine("✅ Turret Pedro Aim Test Ready")
        telemetry.addLine("Use Dashboard to adjust GOAL_X / GOAL_Y.")
        telemetry.update()

         */
    }

    override fun loop() {
        /*
        // --- Update pose from Pedro ---
        follower.update()
        val pose = follower.pose

        val toGoalRad = atan2(GOAL_Y - pose.y, GOAL_X - pose.x)
        val headingDeg = toDegrees(pose.heading)
        val desiredTurretDeg = toDegrees(toGoalRad) - headingDeg

// --- Only update the turret if target changed significantly ---
        if (lastTargetDeg == null || kotlin.math.abs(desiredTurretDeg - lastTargetDeg!!) > 0.5) {
            robot.turret.aimAtGoal(
                robotX = pose.x,
                robotY = pose.y,
                robotHeadingRad = pose.heading,
                goalX = GOAL_X,
                goalY = GOAL_Y
            )
            lastTargetDeg = desiredTurretDeg
        }

// --- Run PID ---
        robot.turret.periodic()



        // --- Telemetry debug ---
        telemetry.addLine("📡 Turret Aim Debug")
        telemetry.addData("Robot Pose", "x=%.1f, y=%.1f, h=%.1f°", pose.x, pose.y, headingDeg)
        telemetry.addData("Goal", "x=%.1f, y=%.1f", GOAL_X, GOAL_Y)
        telemetry.addData("Desired Turret Angle", "%.1f°", desiredTurretDeg)
        telemetry.addData("Actual Turret Angle", "%.1f°", robot.turret.turretAngleDeg())
        telemetry.addData("At Target?", abs(robot.turret.turretAngleDeg() - desiredTurretDeg) < 3.0)

        // --- Extra diagnostic telemetry (PID & feedback) ---
        telemetry.addData("Encoder Voltage", "%.3f V", robot.turretEncoder.voltage)
        telemetry.addData("Axon Power", "%.3f", robot.turretAxon.getPower())
        telemetry.addData("Axon Total Rot", "%.1f°", robot.turretAxon.getTotalRotation())
        telemetry.addLine(robot.turretAxon.log())

        telemetry.update()
    }
    */
    }
}