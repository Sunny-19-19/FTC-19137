## Drivetrain ##

**1.1** HardwareMap: 
A hardwareMap is an object that contains information
about the devices connected to the control and expansion hub. To initialize and
object like a DcMotor or a Servo you use the method hardwareMap.get();
The first parameter is the class of the object. For a motor for example, use _DcMotor.class_
The second parameter is the name of the object. This must match the name you put in the
configuration in the DriverHub. For example, "frontLeft".
e.g. FrontLeft = hardwareMap.get(DcMotor.class, "frontLeft");

**1.2** Mecanum control system:
The standard control system for a mecanum wheel drivetrain. Is based on adding and subtracting
the power values provided.

frontLeft  = drive + strafe + turn;
frontRight = drive - strafe - turn;
backLeft   = drive + strafe - turn;
backRight  = drive - strafe + turn;

This is assuming that all the motors are setup properly, that all the motors move forward
when a positive value is provided.

This method is also surrounded by the Range function which constrains the value passed
within a certain limit. e.g. Range(2, 0, 1); will return 1 because 2 is greater than 1 
so that max it can return is 1.

**1.3** Encoders
An Encoder is essentially a way to keep track of how far has a motor travelled.

As you may know the motors we use have gearboxes. Well, at the output shaft of the
motor which goes into the gearbox, there is an encoder. The shaft has little magnets
around it. As the shaft spins, the gaps between the magnets get detected by a sensor. 
This sensor starts counting how many gaps it has sensed. For example, if the shaft has 6 magnets
around it. You know that when the encoder reads 6, it means that the shaft has travelled 360
degrees. This is useful to know the location of the motor for precise control. 

The encoder is usually very precise but if possible a Servo would be the better choice for 
very precise movement. To pick up a small object for example.


**1.4** DriveByEncoder turn input

DO NOT USE THE TURN INPUT.
Use setHeading(angle) method instead

The turn input is not fully reliable because I don't know how to calculate 
the encoder ticks to turn by a certain number of degrees.

The input does work, if you pass in 630 it will turn about 90degrees. However,
setHeading is the superior option.

Only use setHeading if the IMU is not working


**1.5** Motor Modes

RUN_USING_ENCODER: Enables the encoder and uses setTargetPosition to move (power still need to be set)
RUN_WITHOUT_ENCODER: Disables the encoder and uses power to move instead
STOP_AND_RESET_ENCODER: Stops and resets the encoder to Zero
RUN_TO_POSITION: If the motor targetPosition is not null, then got there (power still need to be set)

**1.6** Ticks to millis 

sunnyConstant = (1/((Math.PI*WHEEL_DIAMETER)/TICKS_PER_REVOLUTION))
Ticks = millis * sunnyConstant;

just plug in the values to get the new constant if you guys change 
the wheel size. 