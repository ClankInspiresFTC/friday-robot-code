package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.Gamepad
import kotlin.math.atan2
import kotlin.math.pow
import kotlin.math.sqrt

@TeleOp(name = "TeleOp2", group = "TeleOp")
class TeleOp2 : LinearOpMode() {

    fun gamepadControlRobot(robot: Robot, gamepad: Gamepad){
        val gamepad1Direction = atan2(-gamepad.left_stick_y, gamepad.left_stick_x).toDouble()
        val gamepad1Speed = sqrt(
            gamepad.left_stick_y.toDouble().pow(2.0) + gamepad.left_stick_x.toDouble().pow(2.0)
        )
        val turnSpeed = gamepad.right_stick_x.toDouble()

        robot.setDrive(gamepad1Direction, gamepad1Speed, turnSpeed)

        robot.intake.power = gamepad1.right_trigger.toDouble()
        robot.shooter.power = gamepad1.left_trigger.toDouble()
        robot.transfer.power = gamepad1.left_trigger.toDouble()
    }

    override fun runOpMode() {
        val opModeIsActiveFn = { opModeIsActive() }
        val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)

        //print to the driver hub
        telemetry.addLine("Initialized - waiting for start")
        telemetry.update()

        waitForStart()

        //repeat while running
        while (opModeIsActive()) {
            gamepadControlRobot(robot, gamepad1)
        }
    }
}
