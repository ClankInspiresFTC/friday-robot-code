package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode


/*
AUTONOMOUS LASTS EXACTLY 30 SECONDS.
IF YOUR ROBOT GOES OVER THAT TIME YOU ARE DISQUALIFIED, SO YOU SHOULD MAKE YOUR AUTONOMOUS LAST AT MOST 25 SECONDS

YOU ONLY NEED TO CHANGE THE DISTANCES IN TICKS USING TRIAL AND ERROR
 */





@Autonomous(name = "AutonomousClose", group = "Autonomous")
class  AutonomousClose : LinearOpMode() {


    override fun runOpMode() {
        val opModeIsActiveFn = { opModeIsActive() }
        val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)

        //print to the driver hub
        telemetry.addLine("Initialized - waiting for start")
        telemetry.update()

        waitForStart()

        //Step 1: drive forward


        //Step 2: shoot
        robot.shootForTime(1, 3)

        //Step 3: Turn right (90 deg)
        //robot.turnWithEncoders(20, runtime, 5)
        robot.turnWithGyroscope(90.0, 2.0)

        //Step 4: drive f1orward
        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 1000, 2.0)

        //Step 5: second turn left (90 deg)
        //robot.turnWithEncoders(-20, runtime, 5)
        robot.turnWithGyroscope(0.0, 2.0)

        robot.turnWithGyroscope(90.0, 2.0)

        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 800, 2.0)

        robot.turnWithGyroscope(0.0, 2.0)

        //Step 6: drive forward
        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 3500, 5.0)

        //Step 7: third turn right (90 deg)
        //robot.turnWithEncoders(20, runtime, 5)


        //Step 8: drive forward


    }
}