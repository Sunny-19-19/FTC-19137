package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.subsystems.Elevator.ElevatorPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Elevator.TrayPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.ArmPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.ClawPosition.*;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.config.Config;
import org.firstinspires.ftc.teamcode.config.ControllerManager;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Elevator;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.vision.ColorDetectionPipeline;
import org.firstinspires.ftc.teamcode.vision.VisionManager;

@TeleOp(name = "Default - OpMode")
public class DefaultOpMode extends LinearOpMode {

    // Declare Objects and variables
    Drivetrain drivetrain;
    Intake intake;
    Elevator elevator;

    // vision
    ColorDetectionPipeline pipeline;
    // VisionManager visionManager;

    ControllerManager controllerManager;
    ElapsedTime timer; // The timer has no real significance other than showing the time

    @Override
    public void runOpMode() throws InterruptedException {

        // Initialize Drivetrain
        drivetrain = new Drivetrain(hardwareMap);
        drivetrain.initOpMode();

        // Initialize Elevator
        elevator = new Elevator(hardwareMap);

        // Initialize Scooper
        intake = new Intake(hardwareMap);

        // Initialize Controllers
        controllerManager = new ControllerManager(gamepad1, gamepad2);
        timer = new ElapsedTime();

        // Initialize Vision
        // pipeline = new ColorDetectionPipeline(Config.Vision.BLUE_LOWER_HSV, Config.Vision.BLUE_UPPER_HSV);
        //visionManager = new VisionManager(hardwareMap, pipeline);

        // Strafe Dead Zone
        double strafeDeadZone = Config.Drivetrain.STRAFE_DEADZONE;

        // Drivetrain motion smoothing variables
        double dxd = Config.Drivetrain.DX_DRIVE;
        double dxs = Config.Drivetrain.DX_STRAFE;
        double dxt = Config.Drivetrain.DX_TURN;
        double scaleDrive  = Config.Drivetrain.DX_DRIVE_SCALE;
        double scaleStrafe = Config.Drivetrain.DX_STRAFE_SCALE;
        double scaleTurn   = Config.Drivetrain.DX_TURN_SCALE;

        double driveSmoothed, strafeSmoothed, turnSmoothed;
        double drivePrev = 0, strafePrev = 0, turnPrev = 0;

        // Speed Multipliers
        double sloMoSpd = Config.Drivetrain.SLOW_SPEED_MULTIPLIER;

        // End game warning
        boolean endGameWarning = false;

        // Initial Setup
        elevator.setTrayPosition(TRAY_INIT);
        intake.setClawPosition(CLAW_CLOSE);
        intake.setArmPosition(ARM_RELEASE);


        //-- TELEMETRY --//

        // Keep updating telemetry while waiting for start (To check if the camera is working)
        while(!isStarted() && !isStopRequested()){

            telemetry.addData("Hey Griffs, It's me, [ROBOT_NAME]", "");
            telemetry.addData("Status", "Initialized");
            telemetry.update();

            // visionManager.addVisionTelemetry(telemetry);

        }

        // Wait for the User to press Play in the DriverHub
        waitForStart();

        elevator.setTrayPosition(TRAY_INTAKE);

        // Start the Timer
        timer.startTime();

        // Rumble to indicate the controller is active
        controllerManager.opModeInitRumble();

        // Begin the control loop
        while(opModeIsActive()){

            //-- DRIVETRAIN --//

            // Get motion inputs from the sticks
            double drive  =-controllerManager.drive(); // Drive is negative because a stick's Y-axis ranges from -1 (up stick) to 1 (down stick)
            double strafe = controllerManager.strafe();
            double turn   = controllerManager.turn();

            // Strafe Dead Zone
            if (strafe > -strafeDeadZone && strafe < strafeDeadZone){
                strafe = 0;  // If Strafe is between DeadZone nothing happens
            }
            else{
                // Compact Version of: if strafe > 0 subtract deadZone else add deadZone
                strafe = strafe > 0 ? strafe - strafeDeadZone : strafe + strafeDeadZone;
            }

            // Motion Smoothing
            // What this is doing is getting a certain percent from the new value (dx)
            // and adding it to the a certain percent of the of the previous value (scale)
            // So instead of jumping to the new value it slowly gets there
            driveSmoothed  = (drive  * dxd) + (drivePrev  * scaleDrive);
            strafeSmoothed = (strafe * dxs) + (strafePrev * scaleStrafe);
            turnSmoothed   = (turn   * dxt) + (turnPrev   * scaleTurn);

            drivePrev  = driveSmoothed;
            strafePrev = strafeSmoothed;
            turnPrev   = turnSmoothed;


            // E-Brake (Stop if no input is received)
            driveSmoothed  = drive  == 0 ? 0 : driveSmoothed;
            strafeSmoothed = strafe == 0 ? 0 : strafeSmoothed;
            turnSmoothed   = turn   == 0 ? 0 : turnSmoothed;


            // If Slow Mode is active then use raw slow values
            // Else use the smoothed motion values
            if(controllerManager.slowMode() && controllerManager.rawInput()){
                drive  = drive  * sloMoSpd;
                strafe = strafe * sloMoSpd;
                drivetrain.drive(drive, strafe, turn);
            }
            else if(controllerManager.slowMode() || elevator.getCurrentElevatorPosition() != ELEVATOR_LOW){
                drive  = drive  * sloMoSpd;
                strafe = strafe * sloMoSpd;
                turn   = turn   * sloMoSpd;
                drivetrain.driveOriented(drive, strafe, turn);
            }
            else if(controllerManager.rawInput()){
                drivetrain.drive(drive, strafe, turn);
            }
            else{
                drivetrain.driveOriented(driveSmoothed, strafeSmoothed, turnSmoothed);
            }


            //-- INTAKE ARM--//
            if(controllerManager.arm_intake()){
                intake.setArmPosition(ARM_HOVER);
                intake.setClawPosition(CLAW_OPEN);
            }
            if(controllerManager.arm_release()){
                intake.setClawPosition(CLAW_CLOSE);
                intake.setArmPosition(ARM_RELEASE);
            }
            if(gamepad2.left_stick_button){
                intake.setArmPosition(ARM_LOW_ASCENT);
            }


            //-- INTAKE CLAW --//
            if(controllerManager.intake_close()){
                if(intake.getArmPosition() == ARM_HOVER){
                    intake.setArmPosition(ARM_INTAKE);
                }
                intake.setClawPosition(CLAW_CLOSE);
            }
            if(controllerManager.intake_release()){
                intake.setClawPosition(CLAW_OPEN);

                if(intake.getArmPosition() == ARM_INTAKE){
                    intake.setArmPosition(ARM_HOVER);
                }
            }


            //-- ELEVATOR --//
            if (controllerManager.elevator_high())
            {
                elevator.setElevatorPosition(ELEVATOR_HIGH);
                intake.setArmPosition(ARM_ELEVATOR_MOVING);
            }
            else if (controllerManager.elevator_low())
            {
                elevator.setElevatorPosition(ELEVATOR_LOW);
                elevator.setTrayPosition(TRAY_INTAKE);
            }

            //-- TRAY --//
            if(controllerManager.tray_intake()){
                elevator.setTrayPosition(TRAY_INTAKE);
            }
            else if(controllerManager.tray_release()){
                elevator.setTrayPosition(TRAY_RELEASE);
            }


            //-- TELEMETRY --//
            telemetry.addData("Elapsed Time", timer.time());
            telemetry.addData("Drive  ", drive);
            telemetry.addData("Strafe ", strafe);
            telemetry.addData("Turn   ", turn);
            telemetry.addData("DriveSmoothed  ", driveSmoothed);
            telemetry.addData("StrafeSmoothed ", strafeSmoothed);
            telemetry.addData("TurnSmoothed   ", turnSmoothed);

            drivetrain.addGyroTelemetry(telemetry);
            intake.addIntakeTelemetry(telemetry);
            elevator.addElevatorTelemetry(telemetry);

            telemetry.update();

            // End Game Warning Rumble
            if(timer.time() > 90 && !endGameWarning){
                controllerManager.endGameRumble();
                endGameWarning = true;
            }
        }
    }
}
