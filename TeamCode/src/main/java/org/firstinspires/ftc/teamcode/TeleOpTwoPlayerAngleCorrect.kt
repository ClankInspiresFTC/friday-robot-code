package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import kotlin.math.atan2
import kotlin.math.pow
import kotlin.math.sqrt

@TeleOp(name = "TeleOpTwoPlayerAngleCorrect", group = "TeleOp")
class TeleOpTwoPlayerAngleCorrect : LinearOpMode() {

    override fun runOpMode() {
        val opModeIsActiveFn = { opModeIsActive() }
        val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)

        //print to the driver hub
        telemetry.addLine("Initialized - waiting for start")
        telemetry.update()

        waitForStart()

        //repeat while running
        while (opModeIsActive()) {
            val direction = atan2(
                (-gamepad1.left_stick_y - gamepad2.left_stick_y).toDouble().coerceIn(-1.0, 1.0),
                (gamepad1.left_stick_x + gamepad2.left_stick_x).toDouble().coerceIn(-1.0, 1.0)
            ) - robot.imu.robotYawPitchRollAngles.getYaw(AngleUnit.RADIANS)

            val speed = (sqrt(
                gamepad1.left_stick_y.toDouble().pow(2.0) + gamepad1.left_stick_x.toDouble().pow(2.0)
            ) + sqrt(
                gamepad2.left_stick_y.toDouble().pow(2.0) + gamepad2.left_stick_x.toDouble().pow(2.0)
            )).coerceIn(0.0, 1.0)

            val turnSpeed = (gamepad1.right_stick_x.toDouble() + gamepad2.right_stick_x.toDouble()).coerceIn(-1.0, 1.0)

            robot.setDrive(direction, speed, turnSpeed)

            if(gamepad1.x || gamepad2.x){
                robot.intake.power = 1.0
            }else if (gamepad1.dpad_down || gamepad2.dpad_down){
                robot.intake.power = -1.0
            }else{
                robot.intake.power = (gamepad1.right_trigger.toDouble() + gamepad2.right_trigger.toDouble()).coerceIn(0.0, 1.0)
            }
            if(gamepad1.dpad_up || gamepad2.dpad_up){
                robot.imu.resetYaw()
            }
            if(gamepad2.a || gamepad1.a){
                robot.shooter.power = 1.0
                robot.transfer.power = 1.0
            }else{
                robot.shooter.power = (gamepad1.left_trigger.toDouble() + gamepad2.left_trigger.toDouble()).coerceIn(0.0, 1.0)
                robot.transfer.power = (gamepad1.left_trigger.toDouble() + gamepad2.left_trigger.toDouble()).coerceIn(0.0, 1.0)
            }


            telemetry.addData("Heading Angle", robot.imu.robotYawPitchRollAngles.getYaw(AngleUnit.DEGREES))
            telemetry.update()
        }
    }
}
