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

    private final DcMotor elevator1;
    private final DcMotor elevator2;
    private final Servo elevatorServo;
    private ElevatorPosition currentElevatorPosition = ELEVATOR_LOW;

    private TrayPosition currentTrayPosition = TRAY_INTAKE;

    public Elevator (HardwareMap hardwareMap) {
        elevator1 = hardwareMap.get(DcMotor.class, "elevator1");
        elevator2 = hardwareMap.get(DcMotor.class, "elevator2");
        elevatorServo = hardwareMap.get(Servo.class, "elevatorServo");

        elevator1.setDirection(DcMotor.Direction.FORWARD);
        elevator2.setDirection(DcMotor.Direction.FORWARD);
        elevatorServo.setDirection(Servo.Direction.FORWARD);

        elevator1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        elevator2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        elevator1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        elevator2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        elevator1.setTargetPosition(Config.ELEVATOR_LOW);
        elevator2.setTargetPosition(Config.ELEVATOR_LOW);

        elevator1.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        elevator2.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void setElevatorPosition(ElevatorPosition epos) {
        switch (epos) {
            case ELEVATOR_LOW: {
                elevator1.setTargetPosition(Config.ELEVATOR_LOW);
                elevator2.setTargetPosition(Config.ELEVATOR_LOW);
                currentElevatorPosition = ELEVATOR_LOW;
            }
            case ELEVATOR_MID: {
                elevator1.setTargetPosition(Config.ELEVATOR_MID);
                elevator2.setTargetPosition(Config.ELEVATOR_MID);
                currentElevatorPosition = ELEVATOR_MID;
            }
            case ELEVATOR_HIGH: {
                elevator1.setTargetPosition(Config.ELEVATOR_HIGH);
                elevator2.setTargetPosition(Config.ELEVATOR_HIGH);
                currentElevatorPosition = ELEVATOR_HIGH;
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
