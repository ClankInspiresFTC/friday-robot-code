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


        //Step 1 cross field
        robot.driveWithEncoders(Robot.CardinalDirection.BACKWARD, 4800, 3.5)
        robot.turnWithGyroscope(0.0,0.25)
        //step 2 drift right
        robot.driveWithEncoders(Robot.CardinalDirection.RIGHT, 1500, 1.5)
        robot.turnWithGyroscope(0.0,0.25)
        //step 3 shoot
        robot.shootForTime(1, 2)
        //step 4 drift left
        robot.driveWithEncoders(Robot.CardinalDirection.LEFT, 1500, 1.5)
        robot.turnWithGyroscope(0.0,0.25)
        //step 5 Go forward after flower
        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 2000, 2.5)
        robot.turnWithGyroscope(0.0,0.25)
        //step 6 drift left
        robot.driveWithEncoders(Robot.CardinalDirection.LEFT, 700, 1.0)
        robot.turnWithGyroscope(0.0,0.25)
        //step 7 go forward to the fucking parking zone
        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 800, 1.5)
        robot.turnWithGyroscope(0.0,0.25)

    }

}
        //move toward hive on other side

//        //step 1 cross feild
//        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 4800, 4)
//        //step 2 turn left
//        robot.turnWithGyroscope(90.0, 2)
//        //step 3 go forward
//        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 1500, 3)
//        //step 4 turn left
//        robot.turnWithGyroscope(180.0, 2)
//        //step 9 shoot
//        robot.shootForTime(1, 2)
//        //#1 turn after shoot left
//        robot.turnWithGyroscope(270.0, 2)
//        //#1 forward after shoot
//        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 1500, 2)
//        //#2 turn after shoot right
//        robot.turnWithGyroscope(180.0, 4)
//        //# 2 forward after shoot
//        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 2000, 5)
//        //#3 turn after shoot left
//        robot.turnWithGyroscope(270.0, 2)
//        //#3 forward after shoot
//        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 700, 5)
//        //#4 turn after
//        robot.turnWithGyroscope(180.0, 3)
//
//        robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 1200, 5)
//    }
//
//}