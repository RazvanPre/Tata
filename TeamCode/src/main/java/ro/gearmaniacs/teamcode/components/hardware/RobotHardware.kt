package ro.gearmaniacs.teamcode.components.hardware

import com.acmerobotics.dashboard.config.Config
import com.qualcomm.hardware.lynx.LynxModule
import com.qualcomm.robotcore.hardware.AnalogInput
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.configuration.LynxConstants
import ro.gearmaniacs.teamcode.CRServoConfig
import ro.gearmaniacs.teamcode.RTPAxon
import ro.gearmaniacs.teamcode.components.subsystems.turret.TurretSubsystem

@Config
class RobotHardware {

	private lateinit var controlHub: LynxModule
	private lateinit var modules: List<LynxModule>

	lateinit var turretEncoder: AnalogInput
	lateinit var turretConfig: CRServoConfig
	lateinit var turretAxon: RTPAxon
	lateinit var turret: TurretSubsystem

	fun init(hardwareMap: HardwareMap) {
		// --- Enable automatic bulk caching ---
		modules = hardwareMap.getAll(LynxModule::class.java)
		modules.forEach { it.bulkCachingMode = LynxModule.BulkCachingMode.AUTO }
		modules.forEach {
			if (it.isParent && LynxConstants.isEmbeddedSerialNumber(it.serialNumber))
				controlHub = it
		}

		// --- Encoder + Servo config ---
		turretEncoder = hardwareMap.get(AnalogInput::class.java, TURRET_ENCODER_NAME)
		turretConfig = CRServoConfig(
			hardwareMap,
			TURRET_SERVO_NAME,
			DcMotorSimple.Direction.REVERSE,
			turretEncoder
		)

		// --- Axon setup identical to your test TeleOp ---
		turretAxon = RTPAxon(turretConfig)
		turretAxon.setKP(0.0065)
		turretAxon.setKI(0.0008)
		turretAxon.setKD(0.00035)
		turretAxon.setMaxPower(1.0)          // full power
		turretAxon.setLimit(720.0)
		turretAxon.forceResetTotalRotation()
		turretAxon.setRtp(true)

		// --- Subsystem assembly ---
		turret = TurretSubsystem(
			axon = turretAxon,
			gearRatio = TURRET_GEAR_RATIO,
			limitDeg = TURRET_LIMIT_DEG,
			flipHysteresis = TURRET_FLIP_HYSTERESIS
		)
	}

	companion object {
		private var instance: RobotHardware? = null
		fun getInstance(): RobotHardware {
			if (instance == null) instance = RobotHardware()
			return instance!!
		}

		const val TURRET_SERVO_NAME = "turretAxon"
		const val TURRET_ENCODER_NAME = "turretEncoder"

		@JvmField var TURRET_GEAR_RATIO = 4.0
		@JvmField var TURRET_LIMIT_DEG = 120.0
		@JvmField var TURRET_FLIP_HYSTERESIS = 10.0
	}
}
