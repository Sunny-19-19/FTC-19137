package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.subsystems.Elevator.ElevatorPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Elevator.TrayPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.ArmPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.ArmPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.ClawPosition.*;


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
        intake	= new Intake(hardwareMap);

        timer = new ElapsedTime();

        telemetry.addData("Hey Griffs, It's me, Sentinel", "");
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        drivetrain.initAuton(this);
        elevator.setTrayPosition(Elevator.TrayPosition.TRAY_INIT);
        intake.setArmPosition(ARM_RELEASE);
        intake.setClawPosition(Intake.ClawPosition.CLAW_CLOSE);

        waitForStart();

        // Auton Begins Here -->


        // Score Preloaded Sample
        elevator.setTrayPosition(TRAY_INTAKE);
        sleep(600);
        intake.setClawPosition(CLAW_OPEN);

        drivetrain.driveByEncoder(370,0,0);

        drivetrain.driveByEncoder(0,250,0);
        drivetrain.setHeading(45);

        intake.setArmPosition(ARM_ELEVATOR_MOVING);
        elevator.setElevatorPosition(ELEVATOR_HIGH);
        sleep(2500);

        drivetrain.driveByEncoder(150,0,0);
        sleep(300);
        elevator.setTrayPosition(TRAY_INIT);
        sleep(300);
        elevator.setTrayPosition(TRAY_INTAKE);
        sleep(300);

        drivetrain.driveByEncoder(-200,0,0);
        elevator.setElevatorPosition(ELEVATOR_ZERO);
        sleep(3000);
        elevator.resetEncoders();



        drivetrain.setHeading(90);

        intake.setClawPosition(CLAW_OPEN);

        // DO NOT MODIFY ABOVE

        intake.setArmPosition(ARM_HOVER);

        drivetrain.driveByEncoder(-200,0,0);

        drivetrain.driveByEncoder(0,-160,0);

        intake.setArmPosition(ARM_INTAKE);

        sleep(300);

        intake.setClawPosition(CLAW_CLOSE);

        sleep(700);

        intake.setArmPosition(ARM_RELEASE);

        drivetrain.driveByEncoder(300,200,0);

        intake.setClawPosition(CLAW_OPEN);
        sleep(200);

        elevator.setElevatorPosition(ELEVATOR_HIGH);

        intake.setArmPosition(ARM_ELEVATOR_MOVING);

        drivetrain.setHeading(45);

        drivetrain.driveByEncoder(100,0,0);

        elevator.setTrayPosition(TRAY_RELEASE);

        sleep(300);

        drivetrain.driveByEncoder(-100,0,0);

        elevator.setElevatorPosition(ELEVATOR_ZERO);

        sleep(3000);

        elevator.resetEncoders();

        intake.setClawPosition(CLAW_CLOSE);

        intake.setArmPosition(ARM_RELEASE);

        drivetrain.setHeading(-90);






        // Check how long auton is
        telemetry.addData("Elapsed Time", timer.time());
        telemetry.update();
        sleep(2000);

    }
}
