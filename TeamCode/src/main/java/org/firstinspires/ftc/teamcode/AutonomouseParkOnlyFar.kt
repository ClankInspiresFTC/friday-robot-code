package org.firstinspires.ftc.teamcode
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode


class AutonomouseParkOnlyFar {



    @Autonomous(name = "AutonomousParkOnlyFar", group = "Autonomous")
    class AutonomousParkOnly : LinearOpMode()  {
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

            //first forward
            robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 2300, 4.0)
            robot.turnWithGyroscope(0.0,0.25)
            //turn after flower
            robot.driveWithEncoders(Robot.CardinalDirection.LEFT, 850, 1.5)
            robot.turnWithGyroscope(0.0,0.25)
            //forward towards the parking zone
            robot.driveWithEncoders(Robot.CardinalDirection.FORWARD, 400, 4.0)
            robot.turnWithGyroscope(0.0,0.25)




        }
    }

}