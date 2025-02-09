package org.firstinspires.ftc.teamcode.subsystems;

import static com.qualcomm.robotcore.hardware.Servo.Direction.*;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.config.Config;

public class Intake {

    // Declare objects
    private final DcMotor intakeArm;
    private final Servo intakeWrist;
    private final Servo intakeClawLeft;
    private final Servo intakeClawRight;

    private ArmPosition armPosition = ArmPosition.ARM_RELEASE;
    private ClawPosition clawPosition = ClawPosition.CLAW_CLOSE;

    //-- CONSTRUCTOR --//
    public Intake(HardwareMap hardwareMap){

        // Initialize all objects
        intakeArm =	  hardwareMap.get(DcMotor.class, "intakeArm");
        intakeWrist =	hardwareMap.get(Servo.class, "intakeWrist");
        intakeClawLeft =  hardwareMap.get(Servo.class, "intakeClawLeft");
        intakeClawRight = hardwareMap.get(Servo.class, "intakeClawRight");

        // Setup the Servo's directions
        intakeWrist.setDirection(REVERSE);
        intakeClawLeft.setDirection(FORWARD);
        intakeClawRight.setDirection(FORWARD);

        // Setup the Arm motor
        intakeArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intakeArm.setTargetPosition(0);
        intakeArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        intakeArm.setPower(Config.Intake.ARM_MAX_POWER);

    }

    public void setArmPosition(ArmPosition pos){

        switch (pos){
            case ARM_INTAKE:
                intakeArm.setTargetPosition(Config.Intake.ARM_INTAKE_POS);
                intakeWrist.setPosition(Config.Intake.WRIST_INTAKE_POS);
                break;
            case ARM_RELEASE:
                intakeArm.setTargetPosition(Config.Intake.ARM_RELEASE_POS);
                intakeWrist.setPosition(Config.Intake.WRIST_RELEASE_POS);
                break;
            case ARM_HOVER:
                intakeArm.setTargetPosition(Config.Intake.ARM_HOVER_POS);
                intakeWrist.setPosition(Config.Intake.WRIST_INTAKE_POS);
                break;
            case ARM_ELEVATOR_MOVING:
                intakeArm.setTargetPosition(Config.Intake.ARM_ELEVATOR_MOVING_POS);
            case ARM_LOW_ASCENT:
                intakeArm.setTargetPosition(Config.Intake.ARM_LOW_ASCENT);

        }

        intakeArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        armPosition = pos;

    }

    public void setClawPosition(ClawPosition pos){

        switch (pos){
            case CLAW_OPEN:
                intakeClawRight.setPosition(Config.Intake.CLAW_RIGHT_OPEN_POS);
                intakeClawLeft.setPosition(Config.Intake.CLAW_LEFT_OPEN_POS);
                break;
            case CLAW_CLOSE:
                intakeClawRight.setPosition(Config.Intake.CLAW_RIGHT_CLOSE_POS);
                intakeClawLeft.setPosition(Config.Intake.CLAW_LEFT_CLOSE_POS);
                break;
        }
        clawPosition = pos;
    }

    public void addIntakeTelemetry(Telemetry telemetry){
        telemetry.addData("Arm Position", armPosition);
        telemetry.addData("Claw Position", clawPosition);
    }

    public ArmPosition getArmPosition(){
        return armPosition;
    }

    public ClawPosition getClawPosition(){
        return clawPosition;
    }

    public enum ClawPosition{
        CLAW_CLOSE,
        CLAW_OPEN
    }

    public enum ArmPosition{
        ARM_INTAKE,
        ARM_RELEASE,
        ARM_HOVER,
        ARM_ELEVATOR_MOVING,
        ARM_LOW_ASCENT
    }

}
