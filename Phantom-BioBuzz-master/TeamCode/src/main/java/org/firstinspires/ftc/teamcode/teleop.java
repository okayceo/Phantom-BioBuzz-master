package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

@TeleOp(name = "teleop, nu gluma")
public class teleop extends LinearOpMode {

    @Override
    public void runOpMode() {

        FtcDashboard dashboard = FtcDashboard.getInstance();

        telemetry = new MultipleTelemetry(
                telemetry,
                dashboard.getTelemetry()
        );

        robot robotel = new robot(hardwareMap);

        PinpointDrive driver = new PinpointDrive(
                hardwareMap,
                new Pose2d(0.0, 0.0, 0),
                true
        );

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        robotel.outtake.close();
        robotel.rampa.retract();

        waitForStart();

        while (opModeIsActive()) {

            // DRIVE
            driver.setDrivePowers(new PoseVelocity2d(new Vector2d(
                                    -gamepad1.left_stick_y,
                                    -gamepad1.left_stick_x),
                            -gamepad1.right_stick_x
                    )
            );
            driver.updatePoseEstimate();

            // INTAKE
            if (gamepad1.right_trigger > 0)
                robotel.intake.in(gamepad1.right_trigger);
            else if (gamepad1.left_trigger > 0)
                robotel.intake.out(-gamepad1.left_trigger);
            else
                robotel.intake.stop();

            // OUTTAKE
            if (gamepad1.right_bumper)
                robotel.outtake.shoot();
            else if (gamepad1.left_bumper)
                robotel.outtake.reint();
            else
                robotel.outtake.stop();

            if (gamepad1.dpad_up)
                robotel.outtake.open();
            else if (gamepad1.dpad_down)
                robotel.outtake.close();

            // TRANSFER
            if (gamepad1.right_trigger > 0)
                robotel.transfer.forward();
            else if (gamepad1.left_trigger > 0)
                robotel.transfer.reverse();
            else
                robotel.transfer.stop();

            // RAMPA
            if (gamepad1.b)
                robotel.rampa.release();
            else if (gamepad1.a)
                robotel.rampa.retract();

            // ALINIERE
//            if (gamepad1.dpad_left)
             //   driver.hiveAllignmentDreaptaBlue();
//            else if (gamepad1.dpad_right)
//                driver.hiveAllignmentStangaBlue();
//            else if (gamepad1.dpad_up)
//                driver.hiveAllignmentDreaptaRed();
//            else if(gamepad1.dpad_down)
//                driver.hiveAllignmentStangaRed();

            telemetry.addData("LB: ",            driver.leftBack.getPower());
            telemetry.addData("LF: ",            driver.leftFront.getPower());
            telemetry.addData("RF: ",            driver.rightFront.getPower());
            telemetry.addData("RB: ",            driver.rightBack.getPower());
            telemetry.update();
        }
    }
}
