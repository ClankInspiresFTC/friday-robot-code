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

@Autonomous(name = "TrevorMakersAutonomousFar", group = "Autonomous")
class  AutonomousSenario2 : LinearOpMode() {


    override fun runOpMode() {
        val opModeIsActiveFn = { opModeIsActive() }
        val robot = Robot(hardwareMap, opModeIsActiveFn, telemetry)
        val runtime = ElapsedTime()

        //first autonomous = go forward than shoot
        //second autonomous = go right, forward, right forward, right forward shoot
        //BHI260AP

        //print to the driver hub
        telemetry.addLine("Initialized - waiting for start")
        telemetry.update()

        waitForStart()

        //move toward hive on other side

        //step 1 go forward
        robot.driveForwardWithEncoders(5067, runtime, 5)
        //step 2 turn left
        robot.turnWithGyroscope(90.0, runtime, 2)
        //step 3 go forward
        robot.driveForwardWithEncoders(1000, runtime, 2)


        //step 9 shoot
        robot.shootForTime(runtime, timeSeconds = 3)

        //after shoot turn

        //step 4 turn right
        robot.turnWithGyroscope(-90.0, runtime, 2)
        //step 5 go forward
        robot.driveForwardWithEncoders(1000, runtime, 2)
        //step 6 turn left
        robot.turnWithGyroscope(90.0, runtime, 2)
        //step 7 go forward LONG
        robot.driveForwardWithEncoders(1000, runtime, 2)
        //step 8 turn right
        robot.turnWithGyroscope(-90.0, runtime, 2)
        //step 9 go forward
        robot.driveForwardWithEncoders(1000, runtime, 2)


    }

}