/*package ro.gearmaniacs.teamcode.pedro

import com.pedropathing.control.FilteredPIDFCoefficients
import com.pedropathing.control.PIDFCoefficients
import com.pedropathing.follower.Follower
import com.pedropathing.follower.FollowerConstants
import com.pedropathing.ftc.FollowerBuilder
import com.pedropathing.ftc.drivetrains.MecanumConstants
import com.pedropathing.ftc.localization.Encoder
import com.pedropathing.ftc.localization.constants.PinpointConstants
import com.pedropathing.ftc.localization.constants.ThreeWheelConstants
import com.pedropathing.paths.PathConstraints
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit
import ro.gearmaniacs.teamcode.pedro.Constants.localizerConstants


object Constants {
    var followerConstants: FollowerConstants? = FollowerConstants()
        .mass(8.0)
        .forwardZeroPowerAcceleration(-52.61258550528765)
        .lateralZeroPowerAcceleration(-99.03841536301793)
        .useSecondaryTranslationalPIDF(false)
        .useSecondaryHeadingPIDF(false)
        .useSecondaryDrivePIDF(false)
        .centripetalScaling(0.0005)
        .translationalPIDFCoefficients(PIDFCoefficients(0.5, 0.0, 0.05, 0.0))
        .headingPIDFCoefficients(PIDFCoefficients(3.0, 0.0, 0.1, 0.0))
        .drivePIDFCoefficients(
            FilteredPIDFCoefficients(0.01, 0.0, 0.00001, 0.6, 0.0)
        )

    var driveConstants: MecanumConstants? = MecanumConstants()
        .leftFrontMotorName("lf")
        .leftRearMotorName("lr")
        .rightFrontMotorName("rf")
        .rightRearMotorName("rr")
        .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
        .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
        .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
        .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
        .xVelocity(63.81283798210565)
        .yVelocity(45.34621518320061)

    /*var localizerConstants: ThreeWheelConstants? = ThreeWheelConstants()
        .forwardTicksToInches(-0.0029751574529113)
        .strafeTicksToInches(0.002961654916281677)
        .turnTicksToInches(0.0031812761530491717)
        .leftPodY(7.48031)
        .rightPodY(-7.48031)
        .strafePodX(-6.29922126)
        .leftEncoder_HardwareMapName("leftFront")
        .rightEncoder_HardwareMapName("leftRear")
        .strafeEncoder_HardwareMapName("rightFront")
        .leftEncoderDirection(Encoder.REVERSE)
        .rightEncoderDirection(Encoder.FORWARD)
        .strafeEncoderDirection(Encoder.REVERSE)
        */


    var localizerConstants: PinpointConstants? = PinpointConstants()
        .forwardPodY(-5.0)
        .strafePodX(0.5)
        .distanceUnit(DistanceUnit.CM)
        .hardwareMapName("pinpoint")
        .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
        .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
        .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)


    var pathConstraints: PathConstraints = PathConstraints(
        0.995,
        500.0,
        1.0,
        1.0
    )

    fun createFollower(hardwareMap: HardwareMap?): Follower? {
        return FollowerBuilder(followerConstants, hardwareMap)
            .mecanumDrivetrain(driveConstants)
            .pinpointLocalizer(localizerConstants)
            .pathConstraints(pathConstraints)
            .build()
        }
}

 */

package ro.gearmaniacs.teamcode.pedro

import com.pedropathing.control.FilteredPIDFCoefficients
import com.pedropathing.control.PIDFCoefficients
import com.pedropathing.follower.Follower
import com.pedropathing.follower.FollowerConstants
import com.pedropathing.ftc.FollowerBuilder
import com.pedropathing.ftc.drivetrains.MecanumConstants
import com.pedropathing.ftc.localization.Encoder
import com.pedropathing.ftc.localization.constants.PinpointConstants
import com.pedropathing.ftc.localization.constants.ThreeWheelConstants
import com.pedropathing.paths.PathConstraints
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit
import ro.gearmaniacs.teamcode.pedro.Constants.localizerConstants


object Constants {
    var followerConstants: FollowerConstants? = FollowerConstants()
        .mass(7.0)
        .forwardZeroPowerAcceleration(-40.25)
        .lateralZeroPowerAcceleration(-65.4)
        .useSecondaryTranslationalPIDF(false)
        .useSecondaryHeadingPIDF(false)
        .useSecondaryDrivePIDF(false)
        //.centripetalScaling(0.0005)
        //.translationalPIDFCoefficients(PIDFCoefficients(0.5, 0.0, 0.05, 0.0))
        //.headingPIDFCoefficients(PIDFCoefficients(3.0, 0.0, 0.1, 0.0))
        .drivePIDFCoefficients(FilteredPIDFCoefficients(0.01, 0.0, 0.00001, 0.6, 0.0))

    var driveConstants: MecanumConstants? = MecanumConstants()
        .maxPower(1.0)
        .leftFrontMotorName("lf")
        .leftRearMotorName("lr")
        .rightFrontMotorName("rf")
        .rightRearMotorName("rr")
        .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
        .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
        .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
        .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
        .xVelocity(98.0)
        .yVelocity(77.62)
        .useBrakeModeInTeleOp(true)

    /*var localizerConstants: ThreeWheelConstants? = ThreeWheelConstants()
        .forwardTicksToInches(-0.0029751574529113)
        .strafeTicksToInches(0.002961654916281677)
        .turnTicksToInches(0.0031812761530491717)
        .leftPodY(7.48031)
        .rightPodY(-7.48031)
        .strafePodX(-6.29922126)
        .leftEncoder_HardwareMapName("leftFront")
        .rightEncoder_HardwareMapName("leftRear")
        .strafeEncoder_HardwareMapName("rightFront")
        .leftEncoderDirection(Encoder.REVERSE)
        .rightEncoderDirection(Encoder.FORWARD)
        .strafeEncoderDirection(Encoder.REVERSE)
        */


    var localizerConstants: PinpointConstants? = PinpointConstants()
        .forwardPodY(0.0)
        .strafePodX(4.75)
        .distanceUnit(DistanceUnit.CM)
        .hardwareMapName("pinpoint")
        .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
        .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED)
        .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)


    var pathConstraints: PathConstraints = PathConstraints(
        0.995,
        500.0,
        1.0,
        1.0
    )

    fun createFollower(hardwareMap: HardwareMap?): Follower? {
        return FollowerBuilder(followerConstants, hardwareMap)
            .mecanumDrivetrain(driveConstants)
            .pinpointLocalizer(localizerConstants)
            .pathConstraints(pathConstraints)
            .build()
    }
}