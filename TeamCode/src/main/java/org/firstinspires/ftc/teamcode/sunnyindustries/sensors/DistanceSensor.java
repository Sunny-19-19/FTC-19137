package org.firstinspires.ftc.teamcode.sunnyindustries.sensors;

import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class DistanceSensor implements Updater {

    private final Rev2mDistanceSensor distanceSensor;
    private volatile double distance;

    public DistanceSensor(HardwareMap hardwareMap, String name){

        distanceSensor = hardwareMap.get(Rev2mDistanceSensor.class, name);
        distance = distanceSensor.getDistance(DistanceUnit.MM);

    }

    @Override
    public void poll() {
        distance = distanceSensor.getDistance(DistanceUnit.MM);
    }

    public double getDistance(){
        return distance;
    }
}
