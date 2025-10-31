/*package ro.gearmaniacs.teamcode.opmode.teleop

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.arcrobotics.ftclib.command.CommandScheduler
import com.arcrobotics.ftclib.gamepad.GamepadEx
import com.arcrobotics.ftclib.gamepad.GamepadKeys
import com.bylazar.telemetry.PanelsTelemetry
import com.bylazar.telemetry.TelemetryManager
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import dev.nextftc.ftc.NextFTCOpMode
import com.pedropathing.follower.Follower
import com.pedropathing.geometry.Pose
import dev.nextftc.core.commands.CommandManager
import ro.gearmaniacs.teamcode.components.hardware.RobotHardware
import ro.gearmaniacs.teamcode.opmode.teleop.ExampleTeleOp.Companion.startingPose
import ro.gearmaniacs.teamcode.pedro.Constants

@TeleOp(name = "MainTeleOp")
class MainTeleOp : NextFTCOpMode() {

    private lateinit var robot: RobotHardware
    private lateinit var gamepadEx1: GamepadEx
    private lateinit var gamepadEx2: GamepadEx
    private var follower: Follower? = null
    private var telemetryM: TelemetryManager? = null


    override fun onInit() {
        // --- Hardware & Follower setup ---
        robot = RobotHardware.getInstance()
        robot.init(hardwareMap)

        follower = Constants.createFollower(hardwareMap)
        follower!!.setStartingPose(if (startingPose == null) Pose() else startingPose)
        follower!!.update()
        telemetryM = PanelsTelemetry.telemetry



        // --- Dashboard Telemetry setup ---
        telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry)

        // --- Gamepad Wrappers ---
        gamepadEx1 = GamepadEx(gamepad1)
        gamepadEx2 = GamepadEx(gamepad2)

        // --- Bind Commands ---
        setupControls()
    }

    private fun setupControls() {

    }

    override fun onStartButtonPressed() {
        // Start follower teleop drive mode after init
        follower!!.startTeleopDrive()
    }

    override fun onUpdate() {
        // --- Update Command Scheduler & Clear Cache ---
        CommandScheduler.getInstance().run()
        robot.clearBulkCache()

        follower!!.update()
        telemetryM!!.update()

        // --- Drivetrain Control ---
        follower!!.setTeleOpDrive(
            -(gamepad1.left_trigger - gamepad1.right_trigger).toDouble(),
            gamepad1.left_stick_x.toDouble(),
            -gamepad1.right_stick_x.toDouble(),
            true // Robot Centric
        )


        telemetry.addData("Pose", follower!!.pose)
        telemetry.update()

        telemetryM!!.debug("position", follower!!.pose)
        telemetryM!!.debug("velocity", follower!!.velocity)
    }

    override fun onStop() {
        CommandManager.cancelAll()
        follower!!.breakFollowing()
    }
}

*/



package ro.gearmaniacs.teamcode.opmode.teleop

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.config.Config
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.arcrobotics.ftclib.command.Command
import com.arcrobotics.ftclib.command.CommandScheduler
import com.arcrobotics.ftclib.gamepad.GamepadEx
import com.bylazar.telemetry.PanelsTelemetry
import com.bylazar.telemetry.TelemetryManager
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import dev.nextftc.ftc.NextFTCOpMode
import com.pedropathing.follower.Follower
import com.pedropathing.geometry.Pose
import dev.nextftc.core.commands.CommandManager
import ro.gearmaniacs.teamcode.components.hardware.RobotHardware
import ro.gearmaniacs.teamcode.pedro.Constants
import java.lang.Math.toRadians

@Config
@TeleOp(name = "MainTeleOp")
class MainTeleOp : NextFTCOpMode() {

    companion object {
        @JvmField var START_X = 0.0
        @JvmField var START_Y = 0.0
        @JvmField var START_HEADING_DEG = 0.0
        @JvmField var GOAL_X = 36.0
        @JvmField var GOAL_Y = 36.0
    }

    private lateinit var robot: RobotHardware
    private lateinit var follower: Follower
    private lateinit var telemetryM: TelemetryManager

    override fun onInit() {
        robot = RobotHardware.getInstance()
        robot.init(hardwareMap)
        follower = Constants.createFollower(hardwareMap)!!
        follower.setStartingPose(Pose(START_X, START_Y, toRadians(START_HEADING_DEG)))
        follower.update()

        telemetryM = PanelsTelemetry.telemetry
        telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry)

        telemetry.addLine("Center the turret manually, then press INIT.")
        telemetry.update()

        robot.turret.resetPID()
        robot.turret.stopTurret()
    }

    override fun onStartButtonPressed() {
        follower.startTeleopDrive()
    }

    override fun onUpdate() {
        CommandScheduler.getInstance().run()
        //robot.clearBulkCache()
        follower.update()
        telemetryM.update()

        val pose = follower.pose

        follower.setTeleOpDrive(
            -(gamepad1.left_trigger - gamepad1.right_trigger).toDouble(),
            gamepad1.left_stick_x.toDouble(),
            -gamepad1.right_stick_x.toDouble(),
            true
        )

        robot.turret.aimAtGoal(
            robotX = pose.x,
            robotY = pose.y,
            robotHeadingRad = pose.heading,
            goalX = GOAL_X,
            goalY = GOAL_Y
        )

        telemetry.addData("Pose", "x=%.1f y=%.1f h=%.1f°", pose.x, pose.y, Math.toDegrees(pose.heading))
        telemetry.addData("Turret Angle", "%.1f°", robot.turret.turretAngleDeg())
        telemetry.addData("Flipped", robot.turret.isFlipped())
        telemetry.update()
    }

    override fun onStop() {
        CommandManager.cancelAll()
        follower.breakFollowing()
        robot.turret.stopTurret()
    }
}







/*

package ro.gearmaniacs.teamcode.opmode.teleop

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.bylazar.telemetry.PanelsTelemetry
import com.bylazar.telemetry.TelemetryManager
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import dev.nextftc.ftc.NextFTCOpMode
import dev.nextftc.ftc.Gamepads
import dev.nextftc.bindings.BindingManager
import dev.nextftc.bindings.Button
import com.pedropathing.follower.Follower
import com.pedropathing.geometry.Pose
import dev.nextftc.ftc.GamepadEx
import ro.gearmaniacs.teamcode.components.hardware.RobotHardware
import ro.gearmaniacs.teamcode.components.subsystems.IntakeSubsystem
import ro.gearmaniacs.teamcode.components.subsystems.LiftSubsystem
import ro.gearmaniacs.teamcode.components.subsystems.OuttakeSubsystem
import ro.gearmaniacs.teamcode.commandbase.commands.*
import ro.gearmaniacs.teamcode.commandbase.subsystemcommand.*
import ro.gearmaniacs.teamcode.opmode.teleop.ExampleTeleOp.Companion.startingPose
import ro.gearmaniacs.teamcode.pedro.Constants

@TeleOp(name = "MainTeleOp")
class MainTeleOp : NextFTCOpMode() {

    private lateinit var robot: RobotHardware
    private var follower: Follower? = null
    private var telemetryM: TelemetryManager? = null
    private var forward = 0.0
    private var reverse = 0.0

    private lateinit var gp1: GamepadEx
    private lateinit var gp2: GamepadEx

    override fun onInit() {
        // --- Hardware & Follower setup ---
        robot = RobotHardware.getInstance()
        robot.init(hardwareMap)


        follower = Constants.createFollower(hardwareMap)
        follower!!.setStartingPose(if (startingPose == null) Pose() else startingPose)
        follower!!.update()
        telemetryM = PanelsTelemetry.telemetry



        // --- Dashboard Telemetry setup ---
        telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry)

        gp1 = Gamepads.gamepad1
        gp2 = Gamepads.gamepad2

        // --- Bind Commands ---
        setupControls()
    }

    private fun setupControls() {


        // --- Outtake Claw ---
        gp2.leftBumper.whenBecomesTrue { ClawCommand(OuttakeSubsystem.ClawState.OPEN).schedule() }
        gp2.rightBumper.whenBecomesTrue { ClawCommand(OuttakeSubsystem.ClawState.CLOSED).schedule() }

        // --- Outtake Arm ---
        gp1.dpadUp.whenBecomesTrue { ArmCommand(OuttakeSubsystem.ArmState.SCOR).schedule() }

        // --- Lift presets ---
        gp2.dpadDown.whenBecomesTrue {
            LiftCommand(LiftSubsystem.LiftState.FIRST, 0).schedule()
            ArmCommand(OuttakeSubsystem.ArmState.SCOR).schedule()
        }
        gp2.dpadUp.whenBecomesTrue {
            LiftCommand(LiftSubsystem.LiftState.SECOND, 0).schedule()
            ArmCommand(OuttakeSubsystem.ArmState.SCOR).schedule()
        }

        // --- Specimen Handling ---
        gp2.dpadLeft.whenBecomesTrue { SpecimenCommand().schedule() }
        gp2.dpadRight.whenBecomesTrue { ResetOuttakeSpecimenCommand().schedule() }

        // --- Extendo ---
        gp2.leftStickButton.whenBecomesTrue { RetractIntakeCommand().schedule() }
        gp2.rightStickButton.whenBecomesTrue { ExtendIntakeCommand().schedule() }

        // --- Intake Pivot ---
        gp2.a.whenBecomesTrue { PivotIntakeCommand(IntakeSubsystem.RaiseIntakeState.DOWN).schedule() }
        gp2.x.whenBecomesTrue { PivotIntakeCommand(IntakeSubsystem.RaiseIntakeState.UP).schedule() }

        // --- Hanging System ---
        gp1.y.whenBecomesTrue { HangUpCommand().schedule() }
        gp1.x.whenBecomesTrue { HangDownCommand().schedule() }

        // --- Reset and Transfer ---
        gp2.y.whenBecomesTrue { ResetOuttakeCommand().schedule() }
        gp2.b.whenBecomesTrue { TransferCommand().schedule() }

        // --- Emergency reset combo ---
        gp2.ps.and(gp2.options).whenBecomesTrue { robot.resetMotorPositions() }
    }

    override fun onStartButtonPressed() {
        // Start follower teleop drive mode after init
        follower!!.startTeleopDrive()
    }

    override fun onUpdate() {
        // --- Update Command Scheduler & Clear Cache ---
        BindingManager.update()
        robot.clearBulkCache()

        follower!!.update()
        telemetryM!!.update()

        // --- Drivetrain Control ---
        follower!!.setTeleOpDrive(
            -gamepad1.left_stick_y.toDouble(),
            -gamepad1.left_stick_x.toDouble(),
            -gamepad1.right_stick_x.toDouble(),
            true // Robot Centric
        )
/*
        follower!!.setTeleOpDrive(
            -(gp1.leftTrigger.get() - gp1.rightTrigger.get()),
            -gp1.rightStickX.get(),
            -gp1.leftStickX.get(),
            true
        )*/

        // --- Intake Control ---
        forward = gamepad2.left_trigger.toDouble()
        reverse = gamepad2.right_trigger.toDouble()

        when {
            reverse > 0.3 -> {
                robot.intake.runIntake(1.0)
                robot.setIntakeDirection(true)
            }
            forward > 0.3 -> {
                robot.intake.runIntake(1.0)
                robot.setIntakeDirection(false)
            }
            else -> robot.intake.runIntake(0.0)
        }


        telemetry.addData("Pose", follower!!.pose)
        telemetry.update()

        telemetryM!!.debug("position", follower!!.pose)
        telemetryM!!.debug("velocity", follower!!.velocity)
    }

    override fun onStop() {
        BindingManager.reset()
    }
}*/