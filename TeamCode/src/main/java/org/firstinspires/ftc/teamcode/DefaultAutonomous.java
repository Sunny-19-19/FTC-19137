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
    ElapsedTime timer;

    @Override
    public void runOpMode() throws InterruptedException {

        drivetrain = new Drivetrain(hardwareMap);

        timer = new ElapsedTime();

        telemetry.addData("Hey Griffs, It's me, [ROBOT_NAME]", "");
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        drivetrain.initAuton(this);

        waitForStart();

        //-- SCORE 1st SAMPLE (Preloaded) --//

        drivetrain.driveByEncoder(1300, 0,0);
        drivetrain.driveByEncoder(0,-200,0);
        drivetrain.driveByEncoder(-1350,0,0);
        drivetrain.setHeading(0);


        // Check how long auton is
        telemetry.addData("Elapsed Time", timer.time());
        telemetry.update();
        sleep(2000);

    }
}
