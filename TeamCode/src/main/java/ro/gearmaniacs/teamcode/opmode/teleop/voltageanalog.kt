package ro.gearmaniacs.teamcode.opmode.teleop

import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.AnalogInput

@TeleOp(name = "Analog Scanner", group = "Test")
class AnalogScanner : LinearOpMode() {
    override fun runOpMode() {
        telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry)

        // Grab every AnalogInput that actually exists in the ACTIVE robot configuration
        val analogs: List<AnalogInput> = hardwareMap.getAll(AnalogInput::class.java)
        val names = analogs.map { hardwareMap.getNamesOf(it).joinToString("|") }

        telemetry.addLine("Found AnalogInputs:")
        names.forEachIndexed { i, n -> telemetry.addData("A[$i] name(s)", n) }
        telemetry.addLine("-> If this list is EMPTY, your active robot config has no Analog Inputs defined.")
        telemetry.update()

        waitForStart()
        while (opModeIsActive()) {
            analogs.forEachIndexed { i, a ->
                telemetry.addData("A[$i] volts", "%.3f V", a.voltage)
            }
            telemetry.update()
            sleep(50)
        }
    }
}
