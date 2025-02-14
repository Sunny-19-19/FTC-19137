package org.firstinspires.ftc.teamcode.util.testers;


import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;


@Disabled
@TeleOp(name = "Motor Tester")
public class MotorTester extends LinearOpMode {


    // Step 1: Enter the Name of your Motor
    String motorName = "motor";


    // Step 2: Set the Power of the Motor (in decimal percent)
    double power = 0.5;


    // Step 3: Set the Direction of the Motor (Doesn't matter is using encoder)
    boolean reverseDirection = false;


    // Step 4: Enable/Disable Encoder
    boolean useEncoder = false;


    // Step 5: Set the target positions (Doesn't matter if encoder disabled)
    int[] positions = {100, 200, 300};




    DcMotor motor;


    @Override
    public void runOpMode() throws InterruptedException {


        motor = hardwareMap.get(DcMotor.class, motorName);


        //motor.setMode(useEncoder ? DcMotor.RunMode.RUN_USING_ENCODER: );


        while(!isStarted() && isStopRequested()){


        }


        waitForStart();


    }
}



