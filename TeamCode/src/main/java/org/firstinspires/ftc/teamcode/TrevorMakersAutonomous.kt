package org.firstinspires.ftc.teamcode

import com.qualcomm.hardware.bosch.BNO055IMU
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorSimple
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference
import com.qualcomm.robotcore.util.ElapsedTime




/*
AUTONOMOUS LASTS EXACTLY 30 SECONDS.
IF YOUR ROBOT GOES OVER THAT TIME YOU ARE DISQUALIFIED, SO YOU SHOULD MAKE YOUR AUTONOMOUS LAST AT MOST 25 SECONDS

YOU ONLY NEED TO CHANGE THE DISTANCES IN TICKS USING TRIAL AND ERROR
 */





@Autonomous(name = "TrevorMakersAutonomousClose", group = "Autonomous")
class  TrevorMakersAutonomous : LinearOpMode() {


    override fun runOpMode() {
        val opModeIsActiveFn = { opModeIsActive() }
        val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)
        val runtime = ElapsedTime()

        //print to the driver hub
        telemetry.addLine("Initialized - waiting for start")
        telemetry.update()

        waitForStart()

        //Step 1: drive forward
        robot.driveForwardWithEncoders(1000, runtime, 2)

        //Step 2: shoot
        robot.shootForTime(runtime, 3)

        //Step 3: Turn right (90 deg)
        //robot.turnWithEncoders(20, runtime, 5)
        robot.turnWithGyroscope(90.0, runtime, 10)

        //Step 4: drive forward
        robot.driveForwardWithEncoders(1000, runtime, 10)

        //Step 5: second turn left (90 deg)
        //robot.turnWithEncoders(-20, runtime, 5)
        robot.turnWithGyroscope(-90.0, runtime, 10)

        //Step 6: drive forward
        robot.driveForwardWithEncoders(1000, runtime, 10)

        //Step 7: third turn right (90 deg)
        //robot.turnWithEncoders(20, runtime, 5)
        robot.turnWithGyroscope(90.0, runtime, 10)

        //Step 8: drive forward
        robot.driveForwardWithEncoders(1000, runtime, 10)

    }
}