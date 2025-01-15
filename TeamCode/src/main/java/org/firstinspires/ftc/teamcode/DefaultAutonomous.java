package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.subsystems.Scooper.ArmPosition.*;
import com.qualcomm.robotcore.util.ElapsedTime;
import static org.firstinspires.ftc.teamcode.subsystems.Scooper.SpinnerPosition.*;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Scooper;

@Autonomous(name = "Default - Autonomous")
public class DefaultAutonomous extends LinearOpMode {

    Drivetrain drivetrain;
    Scooper scooper;
    ElapsedTime timer;

    @Override
    public void runOpMode() throws InterruptedException {

        drivetrain = new Drivetrain(hardwareMap);
        scooper    = new Scooper(hardwareMap);

        timer = new ElapsedTime();

        telemetry.addData("Hey Griffs, It's me, [ROBOT_NAME]", "");
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        drivetrain.initAuton(this);

        waitForStart();

        //-- SCORE 1st SAMPLE (Preloaded) --//

        // Move backward before turning to avoid hitting wall
        drivetrain.driveByEncoder(-90, 0,0);
        // Turn 90 clockwise to line up with the basket
        drivetrain.setHeading(-90);

        // TODO: While moving, raise elevator

        // Move under the basket
        drivetrain.driveByEncoder(450,0,0);
        drivetrain.driveByEncoder(0,-125,0);

        // Make sure the robot is in the right orientation
        // In case it turned involuntarily during movement
        drivetrain.setHeading(-90);

        // TODO: set Tray to RELEASE position
        sleep(1000);


        //-- SCORE 2nd SAMPLE --//

        // TODO: simultaneously, deploy scooper, lower elevator
        // Deploy the scooper
        scooper.setArmPosition(ARM_INTAKE);

        // Back out before turning to avoid hitting wall
        drivetrain.driveByEncoder(0,100,0);

        // Line up with the sample line
        drivetrain.setHeading(0);

        // Back into the sample line
        drivetrain.driveByEncoder(-167,0,0);
        scooper.setSpinnerPosition(SPINNER_INTAKE);

        // Hit the sample with the Spinner to align it with the Sample
        drivetrain.setHeading(-15);
        drivetrain.driveByEncoder(-100,0,0);

        // Give time to the Spinner to grab the sample
        sleep(1000);
        scooper.setSpinnerPosition(SPINNER_STOP);

        // Align with the Basket
        scooper.setArmPosition(ARM_RELEASE);
        drivetrain.setHeading(0);
        drivetrain.driveByEncoder(0,255,0);
        drivetrain.driveByEncoder(240,0,0);

        // Check how long auton is
        telemetry.addData("Elapsed Time", timer.time());
        telemetry.update();
        sleep(2000);

    }
}
