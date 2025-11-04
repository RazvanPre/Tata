package ro.gearmaniacs.teamcode.components.subsystems

import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorSimple
import ro.gearmaniacs.teamcode.components.hardware.RobotHardware

class IntakeSubsystem(private val robot: RobotHardware) {

    private val motor: DcMotor = robot.coreHexMotor
    private val aruncare1: DcMotorSimple = robot.tun1
    private val aruncare2: DcMotorSimple = robot.tun2
    fun run(power: Double) {
        motor.power = power.coerceIn(-1.0, 1.0)
    }

    fun stop() {
        motor.power = 0.0
    }

    fun runToPosition(targetPosition: Int, power: Double) {
        motor.targetPosition = targetPosition
        motor.mode = DcMotor.RunMode.RUN_TO_POSITION
        motor.power = power.coerceIn(-1.0, 1.0)
    }

    fun isBusy(): Boolean = motor.isBusy

    fun getEncoderPosition(): Int = motor.currentPosition

    fun resetEncoder() {
        motor.mode = DcMotor.RunMode.STOP_AND_RESET_ENCODER
        motor.mode = DcMotor.RunMode.RUN_USING_ENCODER
    }
    fun Start_aruncare() {
        aruncare1.power = 1.0
        aruncare2.power = 1.0
    }
    fun Stop_aruncare() {
        aruncare1.power = 0.0
        aruncare2.power = 0.0
    }
}
