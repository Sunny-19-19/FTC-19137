package org.firstinspires.ftc.teamcode.vision;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.opencv.core.Point;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvPipeline;
import org.openftc.easyopencv.OpenCvWebcam;
import org.openftc.easyopencv.OpenCvCameraFactory;

@TeleOp(name = "ColorVision")
public class ColorVision extends LinearOpMode {

    VisionManager visionManager;
    ColorDetectionPipeline pipeline;

    @Override
    public void runOpMode() {

        pipeline = new ColorDetectionPipeline();
        visionManager = new VisionManager(hardwareMap, pipeline);

        // Wait until the play button is pressed
        while (!isStarted() && !isStopRequested()) {
            // Update telemetry while waiting for the play button
            telemetry.addData("Status", "Waiting for Play");
            telemetry.addData("X", pipeline.getLargestContourCenter().x);
            telemetry.addData("Y", pipeline.getLargestContourCenter().y);
            visionManager.addVisionTelemetry(telemetry);
            telemetry.update();
        }

        waitForStart();

        while (opModeIsActive()) {
            // Display FPS and other telemetry info
            visionManager.addVisionTelemetry(telemetry);
        }
    }
}