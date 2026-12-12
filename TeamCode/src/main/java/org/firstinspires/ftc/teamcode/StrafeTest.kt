package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.util.ElapsedTime

@TeleOp(name = "StrafTest", group = "TeleOp")
class StrafeTest : LinearOpMode() {
    override fun runOpMode() {
        val opModeIsActiveFn = { opModeIsActive() }
        val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)
        val runtime = ElapsedTime()

        waitForStart()


        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 1000, 3.0)
        robot.driveWithEncoders(Robot.CardinalDirection.LEFT, 1000, 3.0)
        robot.driveWithEncoders(Robot.CardinalDirection.BACKWARD, 1000, 3.0)
        robot.driveWithEncoders(Robot.CardinalDirection.RIGHT, 1000, 3.0)
    }
}