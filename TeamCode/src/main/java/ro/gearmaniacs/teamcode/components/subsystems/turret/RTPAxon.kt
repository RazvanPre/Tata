package ro.gearmaniacs.teamcode.components.subsystems.turret

import com.qualcomm.robotcore.hardware.AnalogInput
import com.qualcomm.robotcore.hardware.CRServo
import com.qualcomm.robotcore.util.ElapsedTime
import kotlin.math.abs
import kotlin.math.sign


class RTPAxon(
    private val servo: CRServo,
    private val servoEncoder: AnalogInput,
    private var direction: Direction = Direction.FORWARD
) {
    enum class Direction { FORWARD, REVERSE }

    private var rtp = true
    private var power = 0.0
    private var maxPower = 0.35   // slightly stronger default
    private var previousAngle = 0.0
    var totalRotation = 0.0
        private set
    private var targetRotation = 0.0
    private var homeAngle = 0.0
    private var cliffs = 0

    // --- PID ---
    private var kP = 0.03
    private var kI = 0.0003
    private var kD = 0.0015
    private var integralSum = 0.0
    private var lastError = 0.0
    private var maxIntegralSum = 200.0
    private val pidTimer = ElapsedTime()

    // --- initialization ---
    init {
        initialize()
    }

    private fun initialize() {
        setPower(0.0)
        // Take a few samples to average out analog noise
        var avg = 0.0
        repeat(5) { avg += currentAngle() / 5.0 }
        previousAngle = avg
        totalRotation = 0.0
        homeAngle = previousAngle
        cliffs = 0
        integralSum = 0.0
        lastError = 0.0
        pidTimer.reset()
    }

    fun setDirection(dir: Direction) { direction = dir }

    fun setPower(pwr: Double) {
        power = pwr.coerceIn(-maxPower, maxPower)
        val sign = if (direction == Direction.REVERSE) -1.0 else 1.0
        servo.power = power * sign
    }

    fun stop() = setPower(0.0)
    fun getPower() = power

    fun setMaxPower(max: Double) { maxPower = max }

    fun setPidCoeffs(p: Double, i: Double, d: Double) {
        kP = p; kI = i; kD = d
        resetPID()
    }

    fun setTargetRotation(target: Double) {
        targetRotation = target
        resetPID()
    }

    fun changeTargetRotation(delta: Double) {
        targetRotation += delta
    }

    fun currentAngle(): Double {
        // Map encoder voltage to 0–360°
        val volts = servoEncoder.voltage
        val deg = (volts / 3.265) * 360.0
        return if (direction == Direction.REVERSE) -deg else deg
    }

    fun resetPID() {
        integralSum = 0.0
        lastError = 0.0
        pidTimer.reset()
    }

    fun forceResetTotalRotation() {
        totalRotation = 0.0
        previousAngle = currentAngle()
        resetPID()
    }

    @Synchronized
    fun update() {
        val current = currentAngle()
        var d = current - previousAngle
        if (d > 180) { d -= 360.0; cliffs-- }
        else if (d < -180) { d += 360.0; cliffs++ }

        totalRotation = current - homeAngle + cliffs * 360.0
        previousAngle = current

        if (!rtp) return

        val dt = pidTimer.seconds()
        pidTimer.reset()
        if (dt < 0.001 || dt > 0.5) return

        val error = targetRotation - totalRotation
        integralSum = (integralSum + error * dt).coerceIn(-maxIntegralSum, maxIntegralSum)
        if (abs(error) < 2.0) integralSum *= 0.95
        val derivative = (error - lastError) / dt
        lastError = error

        val output = kP * error + kI * integralSum + kD * derivative
        val deadzone = 0.4

        if (abs(error) > deadzone) setPower(output.coerceIn(-maxPower, maxPower))
        else setPower(0.0)
    }

    fun log(): String = """
        Volt=${"%.2f".format(servoEncoder.voltage)}V
        Cur=${"%.1f".format(currentAngle())}°
        Tot=${"%.1f".format(totalRotation)}°
        Tar=${"%.1f".format(targetRotation)}°
        Pwr=${"%.2f".format(power)}
        Err=${"%.1f".format(targetRotation - totalRotation)}
    """.trimIndent()
}


/*
package ro.gearmaniacs.teamcode.components.subsystems.turret

import android.annotation.SuppressLint
import com.acmerobotics.dashboard.FtcDashboard
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.AnalogInput
import com.qualcomm.robotcore.hardware.CRServo
import com.qualcomm.robotcore.util.ElapsedTime
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sign

class RTPAxon(// Continuous rotation servo
    private var servo: CRServo, encoder: AnalogInput?
) {
    // Encoder for servo position feedback
    private val servoEncoder: AnalogInput?

    // Run-to-position mode flag
    private var rtp = true

    // Current power applied to servo
    private var power = 0.0

    // Set maximum allowed power
    // Get maximum allowed power
    // Maximum allowed power
    var maxPower: Double = 0.0

    // Direction of servo movement
    private var direction: Direction

    // Last measured angle
    private var previousAngle = 0.0

    // Get total rotation since initialization
    // Accumulated rotation in degrees
    var totalRotation: Double = 0.0
        private set

    // Target rotation in degrees
    private var targetRotation = 0.0

    // Set PID P coefficient
    // Get PID P coefficient
    // PID controller coefficients and state
    var kP: Double = 0.0
    private var kI = 0.0

    // Set PID D coefficient
    // Get PID D coefficient
    var kD: Double = 0.0
    private var integralSum = 0.0
    private var lastError = 0.0

    // Set maximum allowed integral sum
    // Get maximum allowed integral sum
    var maxIntegralSum: Double = 0.0
    private var pidTimer: ElapsedTime? = null

    // Initialization and debug fields
    var STARTPOS: Double = 0.0
    var ntry: Int = 0
    var cliffs: Int = 0
    var homeAngle: Double = 0.0

    // Direction enum for servo
    enum class Direction {
        FORWARD,
        REVERSE
    }

    // region constructors
    // Basic constructor, defaults to FORWARD direction
    init {
        this.servo = servo
        servoEncoder = encoder
        direction = Direction.FORWARD
        initialize()
    }

    // Constructor with explicit direction
    constructor(servo: CRServo, encoder: AnalogInput?, direction: Direction) : this(
        servo,
        encoder
    ) {
        this.direction = direction
        initialize()
    }

    // Initialization logic for servo and encoder
    private fun initialize() {
        servo.setPower(0.0)
        try {
            Thread.sleep(50)
        } catch (ignored: InterruptedException) {
        }

        // Try to get a valid starting position
        do {
            STARTPOS = this.currentAngle
            if (abs(STARTPOS) > 1) {
                previousAngle = this.currentAngle
            } else {
                try {
                    Thread.sleep(50)
                } catch (ignored: InterruptedException) {
                }
            }
            ntry++
        } while (abs(previousAngle) < 0.2 && (ntry < 50))

        totalRotation = 0.0
        homeAngle = previousAngle

        // Default PID coefficients
        kP = 0.015
        kI = 0.0005
        kD = 0.0025
        integralSum = 0.0
        lastError = 0.0
        maxIntegralSum = 100.0
        pidTimer = ElapsedTime()
        pidTimer!!.reset()

        maxPower = 0.25
        cliffs = 0
    }

    // endregion
    // Set servo direction
    fun setDirection(direction: Direction) {
        this.direction = direction
    }

    // Set power to servo, respecting direction and maxPower
    fun setPower(power: Double) {
        this.power = max(-maxPower, min(maxPower, power))
        servo.setPower(this.power * (if (direction == Direction.REVERSE) -1 else 1))
    }

    // Get current power
    fun getPower(): Double {
        return power
    }

    // Enable or disable run-to-position mode
    fun setRtp(rtp: Boolean) {
        this.rtp = rtp
        if (rtp) {
            resetPID()
        }
    }

    // Get run-to-position mode state
    fun getRtp(): Boolean {
        return rtp
    }

    // Set PID I coefficient and reset integral
    fun setKI(kI: Double) {
        this.kI = kI
        resetIntegral()
    }

    // Set all PID coefficients
    fun setPidCoeffs(kP: Double, kI: Double, kD: Double) {
        this.kP = kP
        setKI(kI)
        this.kD = kD
    }

    // Get PID I coefficient
    fun getKI(): Double {
        return kI
    }

    var k: Double
        // Get only P coefficient (alias)
        get() = this.kP
        // Set only P coefficient (alias)
        set(k) {
            this.kP = k
        }

    // Get current target rotation
    fun getTargetRotation(): Double {
        return targetRotation
    }

    // Increment target rotation by a value
    fun changeTargetRotation(change: Double) {
        targetRotation += change
    }

    // Set target rotation and reset PID
    fun setTargetRotation(target: Double) {
        targetRotation = target
        resetPID()
    }

    val currentAngle: Double
        // Get current angle from encoder (in degrees)
        get() {
            if (servoEncoder == null) return 0.0
            return (servoEncoder.getVoltage() / 3.3) * (if (direction == Direction.REVERSE) -360 else 360)
        }

    val isAtTarget: Boolean
        // Check if servo is at target (default tolerance)
        get() = isAtTarget(5.0)

    // Check if servo is at target (custom tolerance)
    fun isAtTarget(tolerance: Double): Boolean {
        return abs(targetRotation - totalRotation) < tolerance
    }

    // Force reset total rotation and PID state
    fun forceResetTotalRotation() {
        totalRotation = 0.0
        previousAngle = this.currentAngle
        resetPID()
    }

    // Reset PID controller state
    fun resetPID() {
        resetIntegral()
        lastError = 0.0
        pidTimer!!.reset()
    }

    // Reset integral sum
    fun resetIntegral() {
        integralSum = 0.0
    }

    // Main update loop: updates rotation, computes PID, applies power
    @Synchronized
    fun update() {
        val currentAngle = this.currentAngle
        var angleDifference = currentAngle - previousAngle

        // Handle wraparound at 0/360 degrees
        if (angleDifference > 180) {
            angleDifference -= 360.0
            cliffs--
        } else if (angleDifference < -180) {
            angleDifference += 360.0
            cliffs++
        }

        // Update total rotation with wraparound correction
        totalRotation = currentAngle - homeAngle + cliffs * 360
        previousAngle = currentAngle

        if (!rtp) return

        val dt = pidTimer!!.seconds()
        pidTimer!!.reset()

        // Ignore unreasonable dt values
        if (dt < 0.001 || dt > 1.0) {
            return
        }

        val error = targetRotation - totalRotation

        // PID integral calculation with clamping
        integralSum += error * dt
        integralSum = max(-maxIntegralSum, min(maxIntegralSum, integralSum))

        // Integral wind-down in deadzone
        val INTEGRAL_DEADZONE = 2.0
        if (abs(error) < INTEGRAL_DEADZONE) {
            integralSum *= 0.95
        }

        // PID derivative calculation
        val derivative = (error - lastError) / dt
        lastError = error

        // PID output calculation
        val pTerm = kP * error
        val iTerm = kI * integralSum
        val dTerm = kD * derivative

        val output = pTerm + iTerm + dTerm

        // Deadzone for output
        val DEADZONE = 0.5
        if (abs(error) > DEADZONE) {
            val power = min(maxPower, abs(output)) * sign(output)
            setPower(power)
        } else {
            setPower(0.0)
        }
    }

    // Log current state for telemetry/debug
    @SuppressLint("DefaultLocale")
    fun log(): String {
        return String.format(
            "Current Volts: %.3f\n" +
                    "Current Angle: %.2f\n" +
                    "Total Rotation: %.2f\n" +
                    "Target Rotation: %.2f\n" +
                    "Current Power: %.3f\n" +
                    "PID Values: P=%.3f I=%.3f D=%.3f\n" +
                    "PID Terms: Error=%.2f Integral=%.2f",
            servoEncoder!!.getVoltage(),
            this.currentAngle,
            totalRotation,
            targetRotation,
            power,
            kP, kI, kD,
            targetRotation - totalRotation,
            integralSum
        )
    }
/*
    // TeleOp test class for manual tuning and testing
    @TeleOp(name = "Cont. Rotation Axon Test", group = "test")
    class CRAxonTest : LinearOpMode() {
        @Throws(InterruptedException::class)
        override fun runOpMode() {
            telemetry = MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry())
            val crservo = hardwareMap.crservo.get("rightHorizSlide")
            val encoder =
                hardwareMap.get<AnalogInput?>(AnalogInput::class.java, "rightHorizSlideEncoder")
            val gamepads: GamepadPair = GamepadPair(gamepad1, gamepad2)
            val servo = RTPAxon(crservo, encoder)

            waitForStart()

            while (!isStopRequested()) {
                gamepads.copyStates()
                servo.update()

                // Manual controls for target and PID tuning
                if (gamepads.isPressed(-1, "dpad_up")) {
                    servo.changeTargetRotation(15.0)
                }
                if (gamepads.isPressed(-1, "dpad_down")) {
                    servo.changeTargetRotation(-15.0)
                }
                if (gamepads.isPressed(-1, "cross")) {
                    servo.setTargetRotation(0.0)
                }

                if (gamepads.isPressed(-1, "triangle")) {
                    servo.kP = servo.kP + 0.001
                }
                if (gamepads.isPressed(-1, "square")) {
                    servo.kP = max(0.0, servo.kP - 0.001)
                }

                if (gamepads.isPressed(-1, "right_bumper")) {
                    servo.setKI(servo.getKI() + 0.0001)
                }
                if (gamepads.isPressed(-1, "left_bumper")) {
                    servo.setKI(max(0.0, servo.getKI() - 0.0001))
                }

                if (gamepads.isPressed(-1, "touchpad")) {
                    servo.kP = 0.015
                    servo.setKI(0.0005)
                    servo.kD = 0.0025
                    servo.resetPID()
                }

                telemetry.addData("Starting angle", servo.STARTPOS)
                telemetry.addLine(servo.log())
                telemetry.addData("NTRY", servo.ntry)
                telemetry.update()
            }
        }
    }
    */
}



 */


