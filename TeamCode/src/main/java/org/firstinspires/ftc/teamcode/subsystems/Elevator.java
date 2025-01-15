package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.teamcode.subsystems.Elevator.ElevatorPosition.*;
import static org.firstinspires.ftc.teamcode.subsystems.Elevator.TrayPosition.*;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.config.Config;

public class Elevator {

    //cheeseburger

    private final DcMotor elevatorLeft;
    private final DcMotor elevatorRight;
    private final Servo elevatorServo;
    private ElevatorPosition currentElevatorPosition = ELEVATOR_LOW;

    private TrayPosition currentTrayPosition = TRAY_INTAKE;

    public Elevator (HardwareMap hardwareMap) {
        elevatorLeft = hardwareMap.get(DcMotor.class, "elevatorLeft");
        elevatorRight = hardwareMap.get(DcMotor.class, "elevatorRight");
        elevatorServo = hardwareMap.get(Servo.class, "elevatorServo");

        elevatorLeft.setDirection(DcMotor.Direction.REVERSE);
        elevatorRight.setDirection(DcMotor.Direction.REVERSE);
        elevatorServo.setDirection(Servo.Direction.FORWARD);

        elevatorLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        elevatorRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        elevatorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        elevatorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        elevatorLeft.setTargetPosition(Config.ELEVATOR_LOW);
        elevatorRight.setTargetPosition(Config.ELEVATOR_LOW);

        elevatorLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        elevatorRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        elevatorLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        elevatorRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        elevatorLeft.setPower(0.8);
        elevatorRight.setPower(0.8);
    }

    public void setElevatorPosition(ElevatorPosition epos) {
        switch (epos) {
            case ELEVATOR_LOW: {
                elevatorLeft.setTargetPosition(Config.ELEVATOR_LOW);
                elevatorRight.setTargetPosition(Config.ELEVATOR_LOW);
                currentElevatorPosition = ELEVATOR_LOW;
                break;
            }
            case ELEVATOR_MID: {
                elevatorLeft.setTargetPosition(Config.ELEVATOR_MID);
                elevatorRight.setTargetPosition(Config.ELEVATOR_MID);
                currentElevatorPosition = ELEVATOR_MID;
                break;
            }
            case ELEVATOR_HIGH: {
                elevatorLeft.setTargetPosition(Config.ELEVATOR_HIGH);
                elevatorRight.setTargetPosition(Config.ELEVATOR_HIGH);
                currentElevatorPosition = ELEVATOR_HIGH;
                break;
            }
        }
    }

    public void setTrayPosition(TrayPosition tpos) {
        switch (tpos) {
            case TRAY_INTAKE: {
                elevatorServo.setPosition(0);
                currentTrayPosition = TRAY_INTAKE;
                break;
            }
            case TRAY_RELEASE: {
                elevatorServo.setPosition(1);
                currentTrayPosition = TRAY_RELEASE;
                break;
            }
        }
    }

    public void addElevatorTelemetry(Telemetry telemetry)
    {
        telemetry.addData("Elevator Position", currentElevatorPosition);
        telemetry.addData("Tray Position", currentTrayPosition);
    }

    public enum ElevatorPosition
    {
        ELEVATOR_HIGH,
        ELEVATOR_MID,
        ELEVATOR_LOW
    }
    public enum TrayPosition
    {
        TRAY_INTAKE,
        TRAY_RELEASE
    }

    // ⭐10/10
}
