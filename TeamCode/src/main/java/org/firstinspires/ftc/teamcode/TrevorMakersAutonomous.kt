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
class  TrevorMakersAutonomous : LinearOpMode() {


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

        //drive forward
        robot.driveForwardWithEncoders(1000, runtime, 5)

        //shoot
        runtime.reset()

        while(runtime.seconds() < 3) {
            robot.shooter.power = 1.0
            robot.transfer.power = 1.0
        }
        robot.shooter.power = 0.0

        //after shoot turn
        //first turn (90 deg)
        robot.turnWithEncoders(20, runtime, 5)
        //drive forward
        robot.driveForwardWithEncoders(100, runtime, 5)
        //second turn (90 deg)
        robot.turnWithEncoders(-20, runtime, 5)
        //drive forward
        robot.driveForwardWithEncoders(1000, runtime, 5)
        //third turn (90 deg)
        robot.turnWithEncoders(20, runtime, 5)
        //drive forward
        robot.driveForwardWithEncoders(100, runtime, 5)

        

    }

}