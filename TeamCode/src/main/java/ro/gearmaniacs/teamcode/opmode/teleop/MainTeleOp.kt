package ro.gearmaniacs.teamcode.opmode.teleop

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.config.Config
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.arcrobotics.ftclib.command.CommandScheduler
import com.bylazar.telemetry.PanelsTelemetry
import com.bylazar.telemetry.TelemetryManager
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import dev.nextftc.ftc.NextFTCOpMode
import com.pedropathing.follower.Follower
import com.pedropathing.geometry.Pose
import dev.nextftc.core.commands.CommandManager
import ro.gearmaniacs.teamcode.components.hardware.RobotHardware
import ro.gearmaniacs.teamcode.components.subsystems.IntakeSubsystem
import ro.gearmaniacs.teamcode.pedro.Constants
import java.lang.Math.toRadians

@Config
@TeleOp(name = "MainTeleOp")
class MainTeleOp : NextFTCOpMode() {

    companion object {
        @JvmField var START_X = 0.0
        @JvmField var START_Y = 0.0
        @JvmField var START_HEADING_DEG = 0.0
    }

    private lateinit var robot: RobotHardware
    private lateinit var follower: Follower
    private lateinit var telemetryM: TelemetryManager
    private lateinit var intake: IntakeSubsystem

    override fun onInit() {
        // --- Hardware & Subsystems ---
        robot = RobotHardware.getInstance()
        robot.init(hardwareMap)
        intake = IntakeSubsystem(robot)

        // --- Drive follower setup ---
        follower = Constants.createFollower(hardwareMap)!!
        follower.setStartingPose(Pose(START_X, START_Y, toRadians(START_HEADING_DEG)))
        follower.update()

        // --- Telemetry setup ---
        telemetryM = PanelsTelemetry.telemetry
        telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry)

        telemetry.addLine("TeleOp Initialized. Ready to drive and operate intake.")
        telemetry.update()
    }

    override fun onStartButtonPressed() {
        follower.startTeleopDrive()
    }

    override fun onUpdate() {
        CommandScheduler.getInstance().run()
        robot.clearBulkCache()

        follower.update()
        telemetryM.update()

        val pose = follower.pose

        // --- Drivetrain Control ---
        follower.setTeleOpDrive(
            -(gamepad1.left_trigger - gamepad1.right_trigger).toDouble(),
            gamepad1.left_stick_x.toDouble(),
            -gamepad1.right_stick_x.toDouble(),
            true
        )

        // --- Intake Control with gamepad2 left joystick ---
        val intakePower = -gamepad2.left_stick_y.toDouble() // up = positive, down = negative
        if (Math.abs(intakePower) > 0.1) { // deadzone
            intake.run(intakePower)
        } else {
            intake.stop()
        }

        // --- Telemetry ---
        telemetry.addData("Pose", "x=%.1f y=%.1f h=%.1f°", pose.x, pose.y, Math.toDegrees(pose.heading))
        telemetry.addData("Intake Encoder", intake.getEncoderPosition())
        telemetry.update()
        if (gamepad2.right_trigger > 0.1) {
            intake.Start_aruncare()
        } else {
            intake.Stop_aruncare()
        }
    }


    override fun onStop() {
        CommandManager.cancelAll()
        follower.breakFollowing()
        intake.stop()
    }
}
