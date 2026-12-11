package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode

@Autonomous(name = "AutonomousFar", group = "Autonomous")
class  AutonomousFar : LinearOpMode() {


    override fun runOpMode() {
        val opModeIsActiveFn = { opModeIsActive() }
        val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)

        //first autonomous = go forward than shoot
        //second autonomous = go right, forward, right forward, right forward shoot
        //BHI260AP

        //print to the driver hub
        telemetry.addLine("Initialized - waiting for start")
        telemetry.update()

        waitForStart()

        //move toward hive on other side

        //step 1 go forward
        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 4800, 5)
        //step 2 turn left
        robot.turnWithGyroscope(90.0, 2)
        //step 3 go forward
        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 1000, 2)
        //step 4 turn left
        robot.turnWithGyroscope(180.0, 2)



        //step 9 shoot
        robot.shootForTime(3, 2)

//        //after shoot turn
//
//        //step 4 turn right
//        robot.turnWithGyroscope(270.0, runtime, 2)
//        //step 5 go forward
//        robot.driveForwardWithEncoders(1000, runtime, 2)
//        //step 6 turn left
//        robot.turnWithGyroscope(180.0, runtime, 2)
//        //step 7 go forward LONG
//        robot.driveForwardWithEncoders(3500, runtime, 5)
//        //step 8 turn right
//        robot.turnWithGyroscope(270.0, runtime, 2)
//        //step 9 go forward
//        robot.driveForwardWithEncoders(300, runtime, 2)
//
//        robot.turnWithGyroscope(90.0, runtime, 2)
//
//        //Step 4: drive f1orward
//        robot.driveForwardWithEncoders(1000, runtime, 2)


        robot.turnWithGyroscope(270.0, 2)

        robot.turnWithGyroscope(360.0, 2)

        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 800, 2)

        robot.turnWithGyroscope(270.0, 2)

        //Step 6: drive forward
        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 3500, 5)

    }

}