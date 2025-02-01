package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.subsystems.Elevator.ElevatorPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Elevator.TrayPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.ArmPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.ArmPosition.*;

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
        elevator.setTrayPosition(Elevator.TrayPosition.TRAY_INIT);
        intake.setArmPosition(ARM_RELEASE);
        intake.setClawPosition(Intake.ClawPosition.CLAW_CLOSE);

        waitForStart();

        // Auton Begins Here -->

        elevator.setTrayPosition(TRAY_INTAKE);

        drivetrain.driveByEncoder(370,0,0);

        drivetrain.driveByEncoder(0,230,0);
        drivetrain.setHeading(45);

        intake.setArmPosition(ARM_ELEVATOR_MOVING);
        elevator.setElevatorPosition(ELEVATOR_HIGH);
        sleep(2500);

        drivetrain.driveByEncoder(100,0,0);
        elevator.setTrayPosition(TRAY_RELEASE);




        // Check how long auton is
        telemetry.addData("Elapsed Time", timer.time());
        telemetry.update();
        sleep(2000);

    }
}
