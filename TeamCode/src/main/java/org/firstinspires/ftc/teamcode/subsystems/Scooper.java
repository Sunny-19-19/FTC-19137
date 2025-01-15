package org.firstinspires.ftc.teamcode.subsystems;

import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.*;
import static com.qualcomm.robotcore.hardware.Servo.Direction.REVERSE;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.config.Config;

import static org.firstinspires.ftc.teamcode.subsystems.Scooper.ArmPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Scooper.SpinnerPosition.*;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Scooper {

    // Declare Objects
    private final DcMotor lift;
    private final Servo wrist;
    private final Servo spinner;

    // Setup the initial enums
    // Used to keep track of the assembly's position
    private ArmPosition armPosition = ARM_INTAKE;
    private SpinnerPosition spinnerPosition = SPINNER_STOP;


    //-- CONSTRUCTOR --//
    public Scooper(HardwareMap hardwareMap){

        // Initialize objects
        lift    = hardwareMap.get(DcMotor.class, "scooperLift");
        wrist   = hardwareMap.get(Servo.class, "scooperWrist");
        spinner = hardwareMap.get(Servo.class, "scooperSpinner");

        wrist.  setDirection(REVERSE);
        spinner.setDirection(REVERSE);

        // Setup the Lift motor to run with encoder
        lift.setMode(RUN_USING_ENCODER);
        lift.setMode(STOP_AND_RESET_ENCODER);
        lift.setTargetPosition(Config.ARM_RELEASE_POS);
        lift.setMode(RUN_TO_POSITION);
        lift.setPower(Config.ARM_MAX_POWER);

        setArmPosition(ARM_RELEASE);
        setSpinnerPosition(SPINNER_STOP);

    }

    public void setArmPosition(ArmPosition armPos){

        switch (armPos){
            case ARM_INTAKE:

                lift.setTargetPosition(Config.ARM_INTAKE_POS);
                lift.setMode(RUN_TO_POSITION);
                wrist.setPosition(0);

                armPosition = ARM_INTAKE;

                break;

            case ARM_RELEASE:

                lift.setTargetPosition(Config.ARM_RELEASE_POS);
                lift.setMode(RUN_TO_POSITION);
                wrist.setPosition(0.35);

                armPosition = ARM_RELEASE;

                break;
        }

        lift.setMode(RUN_TO_POSITION);
    }

    public void setSpinnerPosition(SpinnerPosition spinnerPos){

        switch (spinnerPos){
            case SPINNER_INTAKE:
                spinner.setPosition(0);
                spinnerPosition = SPINNER_INTAKE;

                break;

            case SPINNER_RELEASE:
                spinner.setPosition(1);
                spinnerPosition = SPINNER_RELEASE;

                break;

            case SPINNER_STOP:
                spinner.setPosition(0.5);
                spinnerPosition = SPINNER_STOP;

                break;
        }
    }

    public void addScooperTelemetry(Telemetry telemetry){
        telemetry.addData("Arm Position:    ", armPosition);
        telemetry.addData("Spinner Position:", spinnerPosition);
    }

    public ArmPosition getArmPosition(){
        return armPosition;
    }

    public SpinnerPosition getSpinnerPosition(){
        return spinnerPosition;
    }

    public enum SpinnerPosition{
        SPINNER_INTAKE,
        SPINNER_STOP,
        SPINNER_RELEASE
    }

    public enum ArmPosition{
        ARM_INTAKE,
        ARM_RELEASE
    }
}
