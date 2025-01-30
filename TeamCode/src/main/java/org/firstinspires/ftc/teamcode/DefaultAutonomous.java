package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.subsystems.Intake.ArmPosition.ARM_INTAKE;
import com.qualcomm.robotcore.util.ElapsedTime;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Elevator;
import org.firstinspires.ftc.teamcode.subsystems.Intake;

@Autonomous(name = "Default - Autonomous")
public class DefaultAutonomous extends LinearOpMode {

    Drivetrain drivetrain;
    Elevator elevator;
    Intake intake;
    ElapsedTime timer;

    @Override
    public void runOpMode() throws InterruptedException {

        drivetrain = new Drivetrain(hardwareMap);
        elevator   = new Elevator(hardwareMap);
        intake     = new Intake(hardwareMap);

        timer = new ElapsedTime();

        telemetry.addData("Hey Griffs, It's me, [ROBOT_NAME]", "");
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        drivetrain.initAuton(this);

        waitForStart();

        // Auton Begins Here -->


        // Check how long auton is
        telemetry.addData("Elapsed Time", timer.time());
        telemetry.update();
        sleep(2000);

    }
}
