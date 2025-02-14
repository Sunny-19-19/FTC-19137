package org.firstinspires.ftc.teamcode.util.testers;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.config.Config;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.vision.AprilTagManager;

@Disabled
@Autonomous(name="AprilTag")
public class AprilTagTest extends LinearOpMode {

    AprilTagManager aprilTagManager;
    Drivetrain drivetrain;

    @Override
    public void runOpMode() throws InterruptedException {

        drivetrain = new Drivetrain(hardwareMap);
        drivetrain.initAuton(this);

        aprilTagManager = new AprilTagManager(hardwareMap);

        while(!isStarted() && !isStopRequested()){
            telemetry.addData("X", aprilTagManager.getX());
            telemetry.addData("Y", aprilTagManager.getY());
            telemetry.addData("Z", aprilTagManager.getZ());
            telemetry.addData("Yaw", aprilTagManager.getYaw());
            telemetry.addData("Heading", drivetrain.getHeading());
            telemetry.update();
        }

        waitForStart();


        int distanceFromWall = 300;

        while (opModeIsActive()){

            if(drivetrain.getHeading() > Config.Autonomous.ANGLE_TOLERANCE) {
                drivetrain.setHeading(0);
            }

            double driveOffset = aprilTagManager.getX();
            double strafeOffset = aprilTagManager.getY();

            if(driveOffset + strafeOffset > 15){
                drivetrain.driveByEncoder(driveOffset, strafeOffset - distanceFromWall,0);
            }

            // Update telemetry with the position data
            telemetry.addData("X", aprilTagManager.getX());
            telemetry.addData("Y", aprilTagManager.getY());
            telemetry.addData("Z", aprilTagManager.getZ());
            telemetry.addData("Yaw", aprilTagManager.getYaw());
            telemetry.addData("Heading", drivetrain.getHeading());
            telemetry.update();

        }

    }
}
