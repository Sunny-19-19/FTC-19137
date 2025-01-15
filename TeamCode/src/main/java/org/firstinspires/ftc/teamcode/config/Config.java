package org.firstinspires.ftc.teamcode.config;

public class Config {

    //-- DRIVETRAIN SETTINGS--//
    public final static double STRAFE_DEADZONE = 0.3;
    public final static double SLOMO_SPEED_MULTIPLIER = 0.3;
    public final static double GLOBAL_SPEED_MULTIPLIER = 0.8; // max 1 min 0

    public final static double DX_DRIVE  = 0.2;
    public final static double DX_STRAFE = 0.1;
    public final static double DX_TURN   = 0.2;

    public final static double DX_DRIVE_SCALE  = 1 - DX_DRIVE;
    public final static double DX_STRAFE_SCALE = 1 - DX_STRAFE;
    public final static double DX_TURN_SCALE   = 1 - DX_TURN;

    //-- SCOOPER SETTINGS --//
    public final static int ARM_INTAKE_POS = 800;
    public final static int ARM_RELEASE_POS = 0;
    public final static double ARM_MAX_POWER = 0.5;
    public final static double ARM_MIN_POWER = 0.2;

    //-- ELEVATOR SETTINGS --//
    public final static int ELEVATOR_HIGH = 500;
    public final static int ELEVATOR_MID = 250;
    public final static int ELEVATOR_LOW = 0;

    //-- AUTONOMOUS SETTINGS --//
    public final static double DRIVE_BY_ENCODER_MAX_POWER = 0.6;
    public final static double DRIVE_BY_ENCODER_MIN_POWER = 0.1;
    // Set heading settings
    public final static double MAX_TURN_POWER = 0.5;
    public final static double MIN_TURN_POWER = 0.08;
    public final static double ANGLE_TOLERANCE = 0.1;
    public final static double KP_CONSTANT = 0.01;



}
