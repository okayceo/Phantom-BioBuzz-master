package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "MecanusCuMancatoare")
public class mecanus extends LinearOpMode
{
    double maxim(double nr, double nr1, double nr2, double nr3, double nr4)
    {
        double[] v = {nr, nr1, nr2, nr3, nr4};
        double valmax = 0;
        for(int i = 0; i <= 4; i ++)
        {
            if(v[i] > valmax)
                valmax = v[i];
        }
        return valmax;
    }

    double modul(double nr)
    {
        if(nr < 0)
            return -nr;
        else
            return nr;
    }

    DcMotorEx stFata, drFata, stSpate, drSpate;
    DcMotorEx intake, outtake;

    @Override
    public void runOpMode() throws InterruptedException
    {
        stFata = hardwareMap.get(DcMotorEx.class, "sf");
        drFata = hardwareMap.get(DcMotorEx.class, "df");
        stSpate = hardwareMap.get(DcMotorEx.class, "ss");
        drSpate = hardwareMap.get(DcMotorEx.class, "ds");

        intake = hardwareMap.get(DcMotorEx.class, "intake");
        outtake = hardwareMap.get(DcMotorEx.class, "shooter");

        stFata.setDirection(DcMotorEx.Direction.REVERSE);
        stSpate.setDirection(DcMotorEx.Direction.REVERSE);
        drFata.setDirection(DcMotorEx.Direction.FORWARD);
        drSpate.setDirection(DcMotorEx.Direction.FORWARD);

        waitForStart();

        while(opModeIsActive())
        {
            double forward = -gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double turn =  gamepad1.right_stick_x;

            double sfpower = forward + strafe + turn;
            double dfpower = forward - strafe - turn;
            double sspower = forward - strafe + turn;
            double dspower = forward + strafe - turn;

            double maxPower = maxim(1.0, modul(sfpower), modul(dfpower), modul(sspower), modul(dspower));

            sfpower /= maxPower;
            dfpower /= maxPower;
            sspower /= maxPower;
            dspower /= maxPower;

            stFata.setPower(sfpower);
            drFata.setPower(dfpower);
            stSpate.setPower(sspower);
            drSpate.setPower(dspower);

            if(gamepad1.right_trigger > 0)
            {
                intake.setPower(gamepad1.right_trigger); //trage
            }
            else if(gamepad1.left_trigger > 0)
            {
                intake.setPower(-gamepad1.left_trigger); //scuipa
            }
            else
            {
                intake.setPower(0.0); //opreste
            }

            if(gamepad1.right_bumper)
            {
                outtake.setPower(1.0);
            }
            else if(gamepad1.left_bumper)
            {
                outtake.setPower(-1.0);
            }
            else
            {
                outtake.setPower(0.0);
            }
        }
    }
}
