package org.firstinspires.ftc.teamcode.util.testers;


import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;


@Disabled
@TeleOp(name = "Servo Tester")
public class ServoTester extends LinearOpMode {


    // Step 1: Enter the Name of your servo
    String servoName = "servo";


    // Step 2: Enter the Target Positions (0 to 1)
    double[] positions = {0.4, 0.5, 0.6};


    // Step 3: Enter the delay between position changes
    int delay = 3000;


    // Step 4: Compile and Run




    Servo servo;


    @Override
    public void runOpMode() throws InterruptedException {


        servo = hardwareMap.get(Servo.class, servoName);


        int i = 0;
        while(!isStarted() && isStopRequested()){


            servo.setPosition(positions[i]);
            telemetry.addData("Current Position",positions[i]);
            sleep(delay);
            i++;


            if(i > positions.length - 1){
                i = 0;
            }


        }


        waitForStart();


    }
}



