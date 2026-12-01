package org.firstinspires.ftc.teamcode

import com.qualcomm.hardware.bosch.BHI260IMU
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.Gamepad
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference
import kotlin.math.atan2
import kotlin.math.pow

@TeleOp(name = "TeleOp2", group = "TeleOp")
class TeleOp2 : LinearOpMode() {

    fun gamepadControlRobot(robot: Robot, gamepad: Gamepad){
        val direction = atan2(gamepad.left_stick_y, gamepad.left_stick_x).toDouble()
        val speed = Math.sqrt(gamepad.left_stick_y.toDouble().pow(2.0) + gamepad.left_stick_x.toDouble().pow(2.0))
        val turnSpeed = gamepad.right_stick_x.toDouble()

        robot.setDrive(direction, speed, turnSpeed)

        if(gamepad.x){
            robot.intake.power = 1.0
        }else{
            robot.intake.power = 0.0
        }

        if (gamepad.a) {
            robot.shooter.power = 1.0
            robot.transfer.power = 1.0
        }else {
            robot.shooter.power = 0.0
            robot.transfer.power = 0.0
        }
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
//            gamepadControlRobot(robot, gamepad2)
        }
    }
}
