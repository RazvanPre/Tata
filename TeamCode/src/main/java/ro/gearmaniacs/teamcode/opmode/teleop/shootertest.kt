/*package ro.gearmaniacs.teamcode.opmode.teleop

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.config.Config
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.qualcomm.robotcore.eventloop.opmode.OpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.Servo

@Config
@TeleOp(name = "Dashboard Shooter + Servo Tuner", group = "Test")
class DashboardShooterServoTuner : OpMode() {

    private lateinit var shooter: DcMotorEx
    private lateinit var servo: Servo

    companion object {
        // Velocity target (ticks/sec)
        @JvmField var TARGET_VELOCITY = 0.0

        // Servo target (0–1)
        @JvmField var SERVO_POS = 0.47

        // PIDF values for DC motor
        @JvmField var kP = 400.0
        @JvmField var kI = 0.02
        @JvmField var kD = 0.0
        @JvmField var kF = 0.0
    }

    override fun init() {
        telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry)

        shooter = hardwareMap.get(DcMotorEx::class.java, "shooterMotor")
        servo = hardwareMap.get(Servo::class.java, "positionServo")

        shooter.direction = DcMotorSimple.Direction.REVERSE
        shooter.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.FLOAT
        shooter.mode = DcMotor.RunMode.RUN_USING_ENCODER

        shooter.setMotorEnable()

        telemetry.addLine("Dashboard Tuner Ready")
        telemetry.update()
    }

    override fun loop() {
        // Apply PIDF
        shooter.setVelocityPIDFCoefficients(kP, kI, kD, kF)


        // Set velocity
        shooter.velocity = TARGET_VELOCITY

        // Set servo position
        servo.position = SERVO_POS

        // Telemetry
        telemetry.addData("Target Velocity (t/s)", TARGET_VELOCITY)
        telemetry.addData("Current Velocity (t/s)", shooter.velocity)
        telemetry.addData("Servo Pos", SERVO_POS)
        telemetry.addData("kP", kP)
        telemetry.addData("kI", kI)
        telemetry.addData("kD", kD)
        telemetry.addData("kF", kF)
        telemetry.update()
    }

    override fun stop() {
        shooter.velocity = 0.0
        shooter.power = 0.0
        shooter.setMotorDisable()
        servo.position = SERVO_POS
    }
}

*/

package ro.gearmaniacs.teamcode.opmode.teleop

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.config.Config
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.qualcomm.robotcore.eventloop.opmode.OpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.Servo

@Config
@TeleOp(name = "Dashboard Shooter + Servo Tuner", group = "Test")
class DashboardShooterServoTuner : OpMode() {

    private lateinit var shooter: DcMotorEx
    private lateinit var servo: Servo

    companion object {
        // PIDF values for DC motor
        @JvmField var kP = 400.0
        @JvmField var kI = 0.02
        @JvmField var kD = 0.0
        @JvmField var kF = 0.0
        @JvmField var distance = 70.0
    }

    override fun init() {
        telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry)

        shooter = hardwareMap.get(DcMotorEx::class.java, "shooterMotor")
        servo = hardwareMap.get(Servo::class.java, "positionServo")

        shooter.direction = DcMotorSimple.Direction.REVERSE
        shooter.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.FLOAT
        shooter.mode = DcMotor.RunMode.RUN_USING_ENCODER

        shooter.setMotorEnable()

        telemetry.addLine("Dashboard Tuner Ready")
        telemetry.update()
    }

    override fun loop() {
        // Apply PIDF
        shooter.setVelocityPIDFCoefficients(kP, kI, kD, kF)

        var targetvel = 2.3913*distance+1034.783
        var targetpos = -0.000739*distance+0.53651
        // Set velocity
        shooter.velocity = targetvel

        // Set servo position
        servo.position = targetpos

        // Telemetry
        telemetry.addData("Target Velocity (t/s)", targetvel)
        telemetry.addData("Current Velocity (t/s)", shooter.velocity)
        telemetry.addData("Servo Pos", targetpos)
        telemetry.addData("kP", kP)
        telemetry.addData("kI", kI)
        telemetry.addData("kD", kD)
        telemetry.addData("kF", kF)
        telemetry.addData("distance", distance)
        telemetry.update()
    }

    override fun stop() {
        shooter.velocity = 0.0
        shooter.power = 0.0
        shooter.setMotorDisable()
    }
}


