package org.firstinspires.ftc.teamcode;

import androidx.core.app.AppLaunchChecker;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.systems.drive;
import org.firstinspires.ftc.teamcode.systems.PIDcontroller;

@Autonomous(name = "circle drive")
public class autohnohmus extends LinearOpMode
{
    drive drivetrain;
    DcMotorEx fl, fr, bl, br;
    IMU imu;

    PIDcontroller distancePID = new PIDcontroller(0.012, 0, 0.0002);
    PIDcontroller headingPID = new PIDcontroller(0.018, 0, 0.0003);
    PIDcontroller turnPID = new PIDcontroller(0.012, 0, 0.0002);

    private static final double RADIUS = 45.0;
    private static final int SEGMENTS = 12;

    private static final double WHEEL_DIAMETER = 10.4;
    private static final double TICKS_PER_REV = 103.8;

    private static final double TICKS_PER_CM = TICKS_PER_REV / (Math.PI * WHEEL_DIAMETER);
    private static final double SEGMENT_DISTANCE = 2 * RADIUS * Math.sin(Math.toRadians(180.0 / SEGMENTS));

    private double lastYaw;
    private double continousYaw;

    private double getYaw()
    {
        double raw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);

        double delta = raw - lastYaw;

        if(delta > 180)
            delta -= 360;
        if(delta < -180)
            delta += 360;

        continousYaw += delta;
        lastYaw = raw;

        return continousYaw;
    }

    private boolean moveSegment(double targetHeading)
    {
        double startFL = fl.getCurrentPosition();
        double startFR = fr.getCurrentPosition();
        double startBL = bl.getCurrentPosition();
        double startBR = br.getCurrentPosition();

        double targetTicks = SEGMENT_DISTANCE * TICKS_PER_CM;

        distancePID.reset();
        headingPID.reset();

        distancePID.setOutputLimit(0.35);
        headingPID.setOutputLimit(0.2);

        ElapsedTime timer = new ElapsedTime();

        while(opModeIsActive() && timer.seconds() < 5)
        {
            double dfl = fl.getCurrentPosition() - startFL;
            double dfr = fr.getCurrentPosition() - startFR;
            double dbl = bl.getCurrentPosition() - startBL;
            double dbr = br.getCurrentPosition() - startBR;

            double progress = (dfl + dfr + dbl + dbr) / 4.0;
            double error = targetTicks - progress;

            if(Math.abs(error) <= 3)
            {
                drivetrain.stop();
                return true;
            }

            double power = distancePID.calculate(targetTicks, progress);
            power = Math.max(-0.35, Math.min(0.35, power));

            if(Math.abs(power) < 0.08)
                power = Math.signum(error) * 0.08;

            double correction = headingPID.calculate(targetHeading, getYaw());

            drivetrain.drive(power, 0, correction);

            telemetry.addData("Movement", "Driving segment");
            telemetry.addData("Target distance", SEGMENT_DISTANCE);
            telemetry.addData("Progress", progress / TICKS_PER_CM);
            telemetry.addData("Active", getYaw());
            telemetry.update();

            idle();
        }
        drivetrain.stop();
        return false;
    }

    private boolean turnTo(double targetHeading)
    {
        turnPID.reset();
        turnPID.setOutputLimit(0.30);

        ElapsedTime timer = new ElapsedTime();

        while(opModeIsActive() && timer.seconds() < 4)
        {
            double current = getYaw();
            double error = targetHeading - current;

            if(Math.abs(error) <= 2)
            {
                drivetrain.stop();
                return true;
            }

            double power = turnPID.calculate(targetHeading, current);

            if(Math.abs(power) < 0.08)
                power = Math.signum(error) * 0.08;

            drivetrain.drive(0, 0, power);

            telemetry.addData("Movement", "Turning");
            telemetry.addData("Target heading", targetHeading);
            telemetry.addData("Current heading", current);
            telemetry.addData("error", error);
            telemetry.update();

            idle();
        }
        drivetrain.stop();
        return false;
    }

    @Override
    public void runOpMode()
    {
        drivetrain = new drive(hardwareMap);

        fl = hardwareMap.get(DcMotorEx.class, "sf");
        fr = hardwareMap.get(DcMotorEx.class, "df");
        bl = hardwareMap.get(DcMotorEx.class, "ss");
        br = hardwareMap.get(DcMotorEx.class, "ds");

        imu = hardwareMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot orientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP
        );

        imu.initialize(new IMU.Parameters(orientation));

        DcMotorEx[] motors = {fl, fr, bl, br};

        for(DcMotorEx motor : motors)
        {
            motor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

            motor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
            motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        }

        telemetry.addLine("PID drive ready");
        telemetry.addData("Segments: ", SEGMENTS);
        telemetry.addData("Radius: ", RADIUS);
        telemetry.addData("Segment Distance: ", SEGMENT_DISTANCE);
        telemetry.update();

        waitForStart();

        if(isStopRequested())
            return;

        imu.resetYaw();

        lastYaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);

        continousYaw = 0;

        boolean succesful = true;

        for(int i = 0; i <= SEGMENTS && opModeIsActive(); i ++) {
            double heading = i * 360.0 / SEGMENTS;
            telemetry.addData("Circle segment: ", i + 1);
            telemetry.update();

            if (!moveSegment(heading))
            {
                succesful = false;
                break;
            }

            if(!turnTo((i + 1) * 360.0 / SEGMENTS))
            {
                succesful = false;
                break;
            }
        }

        telemetry.addData("Circle completed:", succesful);
        telemetry.addData("Final heading:", getYaw());
        telemetry.update();

        sleep(3000);
    }
}