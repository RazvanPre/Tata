package ro.gearmaniacs.teamcode.components.hardware

import com.acmerobotics.dashboard.config.Config
import com.qualcomm.hardware.lynx.LynxModule
import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap

@Config
class RobotHardware {

	private lateinit var controlHub: LynxModule
	private lateinit var modules: List<LynxModule>

	lateinit var coreHexMotor: DcMotor

	lateinit var tun1: DcMotorSimple

	lateinit var tun2: DcMotorSimple


	// --- Initialize hardware ---
	fun init(hardwareMap: HardwareMap) {
		tun1 = hardwareMap.get(DcMotor::class.java, "tun1")
		tun2 = hardwareMap.get(DcMotor::class.java, "tun2")

		tun1.direction = DcMotorSimple.Direction.REVERSE
		tun2.direction = DcMotorSimple.Direction.REVERSE
		// --- Enable automatic bulk caching ---
		modules = hardwareMap.getAll(LynxModule::class.java)
		modules.forEach { it.bulkCachingMode = LynxModule.BulkCachingMode.AUTO }
		modules.forEach {
			if (it.isParent) controlHub = it
		}

		// --- Example motor setup ---
		coreHexMotor = hardwareMap.get(DcMotor::class.java, "coreHexMotor")
		coreHexMotor.direction = DcMotorSimple.Direction.FORWARD
		coreHexMotor.mode = DcMotor.RunMode.STOP_AND_RESET_ENCODER
		coreHexMotor.mode = DcMotor.RunMode.RUN_USING_ENCODER
	}

	// Optional: helper to clear bulk cache if needed
	fun clearBulkCache() {
		modules.forEach { it.clearBulkCache() }
	}

	companion object {
		private var instance: RobotHardware? = null
		fun getInstance(): RobotHardware {
			if (instance == null) instance = RobotHardware()
			return instance!!
		}
	}
}
