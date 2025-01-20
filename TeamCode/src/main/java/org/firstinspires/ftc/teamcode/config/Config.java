package org.firstinspires.ftc.teamcode.config;

import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;

/*
    The purpose of this class is to have
    all the relevant parameters in one place
 */

public class Config {

    //-- DRIVETRAIN SETTINGS--//

    /*
     * strafe dead zone: is the percentage the stick needs to move left
     * or right before the change takes effect. eg. 0.3, robot only moves
     * after the sticks is 30% to left or right.
     *
     * slow motion multiplier: is applied to the global speed multiplier
     * when the user hold the slow motion button
     *
     * global speed multiplier: is the maximum power the drivetrain can use
     * at all times
     */
    public final static double STRAFE_DEADZONE = 0.3;
    public final static double SLOMO_SPEED_MULTIPLIER = 0.3;
    public final static double GLOBAL_SPEED_MULTIPLIER = 0.8; // max 1 min 0
    /*
     * this controls the smoothness of the drivetrain.
     * The lower the number the longer it takes the system
     * to adapt (floaty movement)
     *
     * DX and SCALE must add up to 1; do not modify scales
     */
    public final static double DX_DRIVE  = 0.3;
    public final static double DX_STRAFE = 0.2;
    public final static double DX_TURN   = 0.3;

    public final static double DX_DRIVE_SCALE  = 1 - DX_DRIVE;
    public final static double DX_STRAFE_SCALE = 1 - DX_STRAFE;
    public final static double DX_TURN_SCALE   = 1 - DX_TURN;


    //-- SCOOPER SETTINGS --//

    /*
     * intake position: refers to the encoder ticks to get to the intake
     * position. If you want to go further increase else decrease
     *
     * release position: will always be zero but I kept it for consistency
     *
     * max and min power: The maximum and minimum power given to the motors
     * during movement.
     */
    public final static int ARM_INTAKE_POS = 1330;
    public final static int ARM_RELEASE_POS = 100;
    public final static int ARM_ELEVATOR_MOVING_POS = 400;
    public final static double ARM_MAX_POWER = 0.65;
    public final static double ARM_MIN_POWER = 0.2;


    /*
     * The position for the wrist for intake and release
     * Ranges from 0 (full left) to 1 (full right)
     */
    public final static double WRIST_INTAKE_POS = 0;
    public final static double WRIST_RELASE_POS = 0.35;


    //-- ELEVATOR SETTINGS --//

    /*
     * elevator high, mid, low refers to the tick encoders to reach the
     * high, mid baskets or intake. The higher the value the further the
     * motor travels
     */
    public final static int ELEVATOR_HIGH = 4350;
    public final static int ELEVATOR_MID = 2000;
    public final static int ELEVATOR_LOW = 60;
    // Elevator Low is a little more than zero because else due to the
    // belt tension the robot can never reach 0 making it overstress the motors

    /*
     * the power the elevator motors will use
     */
    public final static double ELEVATOR_POWER = 0.8;
    /*
     * the position of the tray servo, currently is has a 5-turn
     * goBilda. The servo input ranges from 0 to 1;
     */
    public final static double TRAY_INTAKE_POS = 0.215;
    public final static double TRAY_RELEASE_POS = 0.23;
    public final static double TRAY_INIT_POS = 0.16;

    // init: 0.16, release: 23

    //-- AUTONOMOUS SETTINGS --//
    /*
     * drive my encoder max/min power: the max and min power that will be used during
     * travel. The robot follow a sinusoidal power curve when moving with its peak at
     * max power and min at min power. Refer to Drivetrain for power curves.
     */
    public final static double DRIVE_BY_ENCODER_MAX_POWER = 0.7;
    public final static double DRIVE_BY_ENCODER_MIN_POWER = 0.1;

    // ---> setHeading() settings
    /*
     *  max and min power: follows the same idea as the max/min by by encoder power.
     *  angle tolerance (in degrees): the window where the robot is willing to stop
     *  from its target. If this were zero then the robot could enter an infinite loop
     *  of overshooting.
     *  kp_constant: I don't know how this works exactly but the important thing is that
     *  the higher the value the more assertive, if too assertive robot could enter infinite
     *  loop of overshooting.
     */
    public final static double MAX_TURN_POWER = 0.6;
    public final static double MIN_TURN_POWER = 0.15;
    public final static double ANGLE_TOLERANCE = 0.2;
    public final static double KP_CONSTANT = 0.01;

    //-- VISION SETTINGS --//
    //-- Refer to vision -> readme about HSV --//

    /* Blue HSV detection range */
    public final static Scalar BLUE_LOWER_HSV = new Scalar(90,100,50);
    public final static Scalar BLUE_UPPER_HSV = new Scalar(150,255,255);

    /* Red HSV detection range */
    // TODO: Change this values for Red
    public final static Scalar RED_LOWER_HSV = new Scalar(0,0,0);
    public final static Scalar RED_UPPER_HSV = new Scalar(0,0,0);

    /* Yellow HSV detection range */
    // TODO: Change this values for Yellow
    public final static Scalar YEL_LOWER_HSV = new Scalar(0,0,0);
    public final static Scalar YEL_UPPER_HSV = new Scalar(0,0,0);

    public final static Point TOP_LEFT_CORNER =	new Point(100, 100);
    public final static Point BOTTOM_RIGHT_CORNER = new Point(200,200);
    public final static Rect TARGET_AREA = new Rect(TOP_LEFT_CORNER, BOTTOM_RIGHT_CORNER);
}
