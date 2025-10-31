package org.firstinspires.ftc.teamcode.opmode.tests

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.config.Config
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.qualcomm.robotcore.eventloop.opmode.OpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.AnalogInput
import com.qualcomm.robotcore.hardware.DcMotorSimple
import ro.gearmaniacs.teamcode.CRServoConfig
import ro.gearmaniacs.teamcode.RTPAxon

@Config
@TeleOp(name = "RTPAxon Test (Correct Reset Logic)", group = "test")
class RTPAxonTestCorrectReset : OpMode() {

    companion object {
        @JvmField var TARGET = 90.0
        @JvmField var KP = 0.008
        @JvmField var KI = 0.001
        @JvmField var KD = 0.00013
        @JvmField var MAX_POWER = 1.0
        @JvmField var LIMIT = 720.0
    }

    private lateinit var cfg: CRServoConfig
    private lateinit var encoder: AnalogInput
    private lateinit var axon: RTPAxon

    private var oldTarget = 0.0

    override fun init() {
        telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry)

        encoder = hardwareMap.get(AnalogInput::class.java, "encoder")

        cfg = CRServoConfig(
            hardwareMap,
            "turretAxon",
            DcMotorSimple.Direction.REVERSE,
            encoder
        )

        axon = RTPAxon(cfg)

        axon.setKP(KP)
        axon.setKI(KI)
        axon.setKD(KD)
        axon.setMaxPower(MAX_POWER)
        axon.setLimit(LIMIT)

        axon.forceResetTotalRotation()

        telemetry.addLine("READY")
        telemetry.update()
    }

    override fun loop() {
        // live tune PID
        axon.setKP(KP)
        axon.setKI(KI)
        axon.setKD(KD)
        axon.setMaxPower(MAX_POWER)

        // only update target when it changes (CRITICAL)
        if (TARGET != oldTarget) {
            axon.setTargetRotation(TARGET)
            oldTarget = TARGET
        }

        axon.update()

        telemetry.addData("Target", "%.1f", TARGET)
        telemetry.addData("Position", "%.1f", axon.totalRotation)
        telemetry.addData("Error", "%.1f", TARGET - axon.totalRotation)
        telemetry.addData("Power", "%.3f", axon.power)
        telemetry.addData("At Target", axon.isAtTarget())
        telemetry.addLine(axon.log())
        telemetry.update()
    }
}
