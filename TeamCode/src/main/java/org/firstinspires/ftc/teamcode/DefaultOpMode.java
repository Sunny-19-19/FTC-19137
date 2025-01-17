package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.subsystems.Elevator.ElevatorPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Elevator.TrayPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Scooper.ArmPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Scooper.SpinnerPosition.*;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.config.Config;
import org.firstinspires.ftc.teamcode.config.ControllerManager;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Elevator;
import org.firstinspires.ftc.teamcode.subsystems.Scooper;
import org.firstinspires.ftc.teamcode.vision.ColorDetectionPipeline;
import org.firstinspires.ftc.teamcode.vision.VisionManager;

@TeleOp(name = "Default - OpMode")
public class DefaultOpMode extends LinearOpMode {

    // Declare Objects and variables
    Drivetrain drivetrain;
    Scooper scooper;
    Elevator elevator;
    String test = "Jackson Demo";
    //TODO:
    //FIXME:

    // vision
    ColorDetectionPipeline pipeline;
    VisionManager visionManager;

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
        scooper = new Scooper(hardwareMap);

        // Initialize Controllers
        controllerManager = new ControllerManager(gamepad1, gamepad2);
        timer = new ElapsedTime();

        // Initialize Vision
        pipeline = new ColorDetectionPipeline(Config.BLUE_LOWER_HSV, Config.BLUE_UPPER_HSV);
        visionManager = new VisionManager(hardwareMap, pipeline);

        // Strafe Dead Zone
        double strafeDeadZone = Config.STRAFE_DEADZONE;

        // Drivetrain motion smoothing variables
        double dxd = Config.DX_DRIVE;
        double dxs = Config.DX_STRAFE;
        double dxt = Config.DX_TURN;
        double scaleDrive  = Config.DX_DRIVE_SCALE;
        double scaleStrafe = Config.DX_STRAFE_SCALE;
        double scaleTurn   = Config.DX_TURN_SCALE;

        double driveSmoothed, strafeSmoothed, turnSmoothed;
        double drivePrev = 0, strafePrev = 0, turnPrev = 0;

        // Speed Multipliers
        double sloMoSpd = Config.SLOMO_SPEED_MULTIPLIER;

        // End game warning
        boolean endGameWarning = false;

        // Make sure Tray is within 18x18x18 box
        elevator.setTrayPosition(TRAY_INIT);

        //-- TELEMETRY --//

        // Keep updating telemetry while waiting for start (To check if the camera is working)
        while(!isStarted() && !isStopRequested()){

            telemetry.addData("Hey Griffs, It's me, [ROBOT_NAME]", "");
            telemetry.addData("Status", "Initialized");
            telemetry.update();

            visionManager.addVisionTelemetry(telemetry);

        }

        // Wait for the User to press Play in the DriverHub
        waitForStart();

        // Start the Timer
        timer.startTime();

        // Rumble to indicate the controller is active
        controllerManager.opModeInitRumble();

        // Set the tray to intake position
        elevator.setTrayPosition(TRAY_INTAKE);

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
            else if(controllerManager.slowMode()){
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


            //-- SCOOPER ARM--//
            if(controllerManager.arm_intake()){
                scooper.setArmPosition(ARM_INTAKE);
            }
            if(controllerManager.arm_release()){
                scooper.setArmPosition(ARM_RELEASE);
                elevator.setTrayPosition(TRAY_INTAKE);
            }


            //-- SCOOPER SPINNER --//
            if(controllerManager.spinner_intake()){
                if(scooper.getArmPosition() == ARM_INTAKE){
                    scooper.setSpinnerPosition(SPINNER_INTAKE);
                }
                else{
                    scooper.setSpinnerPosition(SPINNER_RELEASE);
                }
            }
            else{
                scooper.setSpinnerPosition(SPINNER_STOP);
            }


            //-- ELEVATOR --//
            if (controllerManager.elevator_high())
            {
                elevator.setElevatorPosition(ELEVATOR_HIGH);
                scooper.setArmPosition(ARM_ELEVATOR_MOVING);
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

            visionManager.addVisionTelemetry(telemetry);
            drivetrain.addGyroTelemetry(telemetry);
            scooper.addScooperTelemetry(telemetry);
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
