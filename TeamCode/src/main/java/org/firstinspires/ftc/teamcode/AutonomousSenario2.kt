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

@Autonomous(name = "TrevorMakersAutonomous", group = "Autonomous")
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
        //step 1 turn right
        robot.turnWithGyroscope(90.0, runtime, 2)
        //step 2 go forward
        robot.driveForwardWithEncoders(100, runtime, 5)
        //step 3 turn left
        robot.turnWithGyroscope(-90.0, runtime, 2)
        //step 4 go forward
        robot.driveForwardWithEncoders(100, runtime, 5)
        //step 5 turn left
        robot.turnWithGyroscope(-90.0, runtime, 2)
        //step 6 go forward
        robot.driveForwardWithEncoders(100, runtime, 5)
        //step 7 turn left
        robot.turnWithGyroscope(-90.0, runtime, 2)
        //step 8 go forward
        robot.driveForwardWithEncoders(100, runtime, 5)


        //step 9 shoot
        while(runtime.seconds() < 3) {
            robot.shooter.power = 1.0
            robot.transfer.power = 1.0
        }
        robot.shooter.power = 0.0

        //after shoot turn

        //step 10 turn right
        robot.turnWithGyroscope(90.0, runtime, 2)
        //step 11 go forward
        robot.driveForwardWithEncoders(100, runtime, 5)
        //step 12 turn left
        robot.turnWithGyroscope(-90.0, runtime, 2)
        //step 13 go forward
        robot.driveForwardWithEncoders(1000, runtime, 5)
        //step 14 turn right
        robot.turnWithGyroscope(90.0, runtime, 2)
        //step 15 go forward
        robot.driveForwardWithEncoders(100, runtime, 5)



    }

}