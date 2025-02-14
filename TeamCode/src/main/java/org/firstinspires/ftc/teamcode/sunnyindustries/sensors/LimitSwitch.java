package org.firstinspires.ftc.teamcode.sunnyindustries.sensors;

import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class LimitSwitch implements Updater {

    private final DigitalChannel limitSwitch;
    private volatile boolean isPressed;

    public LimitSwitch(HardwareMap hardwareMap, String name){
        limitSwitch = hardwareMap.get(DigitalChannel.class, name);
        limitSwitch.setMode(DigitalChannel.Mode.INPUT);
        isPressed = !limitSwitch.getState();
    }

    @Override
    public void poll() {
        isPressed = !limitSwitch.getState();
    }

    public boolean getState(){
        return isPressed;
    }

}
