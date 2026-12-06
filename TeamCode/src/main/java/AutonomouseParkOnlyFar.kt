package org.firstinspires.ftc.teamcode
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.util.ElapsedTime
import org.firstinspires.ftc.teamcode.Robot



class AutonomouseParkOnlyFar {



    @Autonomous(name = "AutonomousParkOnlyFar", group = "Autonomous")
    class AutonomousParkOnly : LinearOpMode()  {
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
            robot.driveForwardWithEncoders(8000, runtime, 15)


        }
    }

}