
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@TeleOp(name = "IMU nu vreau")
public class IMUbro extends LinearOpMode {

    @Override
    public void runOpMode() {

        IMU imu = hardwareMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot orientation =
                new RevHubOrientationOnRobot(
                        RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                        RevHubOrientationOnRobot.UsbFacingDirection.UP
                );

        imu.initialize(new IMU.Parameters(orientation));

        imu.resetYaw();

        waitForStart();

        while (opModeIsActive()) {

            double yaw = imu.getRobotYawPitchRollAngles()
                    .getYaw(AngleUnit.DEGREES);

            telemetry.addData("Yaw", yaw);
            telemetry.update();
        }
    }
}