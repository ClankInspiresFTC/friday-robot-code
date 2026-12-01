package org.firstinspires.ftc.teamcode

import com.qualcomm.hardware.bosch.BHI260IMU
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.DcMotorSimple
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference

@TeleOp(name = "TevorMakersTeleOpKT", group = "TeleOp")
class TevorMakersTeleOpKT : LinearOpMode() {
        override fun runOpMode() {
                val opModeIsActiveFn = { opModeIsActive() }
                val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)

                //print to the driver hub
                telemetry.addLine("Initialized - waiting for start")
                telemetry.update()

                waitForStart()

                //repeat while running
                while (opModeIsActive()) {

                        val controlY = gamepad1.left_stick_y.toDouble()
                        val controlX = gamepad1.left_stick_y.toDouble()

                        //backRightMoter and frontRightMotor is reverse
                        robot.backRight.power = controlY
                        robot.backLeft.power = controlY
                        robot.frontLeft.power = controlY
                        robot.frontRight.power = controlY


                        val inTakeAndOutTakeAndTransfer = gamepad1.a
                        if(inTakeAndOutTakeAndTransfer) {
                                robot.intake.power = 1.0
                                robot.shooter.power = 1.0
                                robot.transfer.power = 1.0
                        }
                        else {
                                robot.intake.power = 0.0
                                robot.shooter.power = 0.0
                                robot.transfer.power = 0.0
                        }


                        if

                        val inTake = gamepad1.x
                        if(inTake) {
                                robot.intake.power = 1.0
                        }
                        else {
                                robot.intake.power = 0.0
                        }

                        val left = gamepad1.dpad_left
                        if(left) {
                                robot.backRight.power = 1.0
                                robot.backLeft.power = -1.0
                                robot.frontLeft.power = -1.0
                                robot.frontRight.power = 1.0
                        }

                        val right = gamepad1.dpad_right
                        if(right) {
                                robot.backRight.power = -1.0
                                robot.backLeft.power = 1.0
                                robot.frontLeft.power = 1.0
                                robot.frontRight.power = -1.0
                        }



//                        val imuParameters = BHI260IMU.Parameters().apply {
//                                angleUnit = BHI260IMU.AngleUnit.DEGREES
//                                accelUnit = BHI260IMU.AccelUnit.METERS_PERSEC_PERSEC;
//                                loggingEnabled = false
//                        }
                        //BHI260AP
//                        val imu = hardwareMap.get(BHI260IMU::class.java, "imu")
//                        imu.initialize(imuParameters)


//                        val angles = imu.getAngularOrientation(
//                                AxesReference.INTRINSIC,
//                                AxesOrder.ZYX,
//                                AngleUnit.DEGREES
//                        )
//                        telemetry.addData("First Angle", angles.firstAngle)
//                        telemetry.addData("Second Angle", angles.secondAngle)
//                        telemetry.addData("Third Angle", angles.thirdAngle)
//                        telemetry.update()
                }



                //val controlX = gamepad1.left_stick_x.toDouble()
                //val rBumper = gamepad1.left_bumper
                //backRightMotor.power = 1.0
        }
}
