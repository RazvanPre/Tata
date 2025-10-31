/*package ro.gearmaniacs.teamcode.components.subsystems

import com.qualcomm.robotcore.hardware.DcMotor
import dev.nextftc.control.builder.controlSystem
import dev.nextftc.core.subsystems.Subsystem
import ro.gearmaniacs.teamcode.components.hardware.RobotHardware
import dev.nextftc.hardware.controllable.RunToPosition
import dev.nextftc.hardware.positionable.SetPosition
import dev.nextftc.hardware.powerable.SetPower

class IntakeSubsystem(private val robot: RobotHardware) : Subsystem {

    enum class IntakeState { ON, OFF, REVERSE }

    init {

        // Match your original SDK modes using the wrapped motors
        robot.intakeMotor.motor.mode = DcMotor.RunMode.RUN_WITHOUT_ENCODER

    }


    fun runIntake(power: Double) {
        robot.intakeMotor.power = power
    }

    fun updateIntakeState(state: IntakeState) {
        val power = when (state) {
            IntakeState.ON -> -0.6
            IntakeState.OFF -> 0.0
            IntakeState.REVERSE -> 0.6
        }
        robot.intakeMotor.power = power
    }



    override fun periodic() {

    }

}

 */

