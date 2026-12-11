package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.util.ElapsedTime

@TeleOp(name = "WheelTest", group = "TeleOp")
class WheelTest : LinearOpMode() {
    override fun runOpMode() {
        val opModeIsActiveFn = { opModeIsActive() }
        val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)
        val runtime = ElapsedTime()

        waitForStart()


        while(runtime.seconds() < 5){
            robot.frontRight.power = 1.0

            telemetry.addData("Control Y", gamepad1.left_stick_y)
            telemetry.update()
        }
        while(runtime.seconds() < 10){
            robot.frontLeft.power = 1.0

            telemetry.addData("Control Y", gamepad1.left_stick_y)
            telemetry.update()
        }
        while(runtime.seconds() < 15){
            robot.backLeft.power = 1.0

            telemetry.addData("Control Y", gamepad1.left_stick_y)
            telemetry.update()
        }
        while(runtime.seconds() < 20){
            robot.backRight.power = 1.0

            telemetry.addData("Control Y", gamepad1.left_stick_y)
            telemetry.update()
        }
    }
}