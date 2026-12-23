package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class drive {
    private DcMotor fl, fr, bl, br;

    public drive(HardwareMap hardwareMap) {
        fl = hardwareMap.get(DcMotor.class, "sf");
        fr = hardwareMap.get(DcMotor.class, "df");
        bl = hardwareMap.get(DcMotor.class, "ss");
        br = hardwareMap.get(DcMotor.class, "ds");

        fl.setDirection(DcMotor.Direction.REVERSE);
        fr.setDirection(DcMotor.Direction.FORWARD);
        bl.setDirection(DcMotor.Direction.REVERSE);
        br.setDirection(DcMotor.Direction.FORWARD);
    }

    public void drive(double y, double x, double rx) {
        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);

        double flPower = (y + x + rx) / denominator;
        double blPower = (y - x + rx) / denominator;
        double frPower = (y - x - rx) / denominator;
        double brPower = (y + x - rx) / denominator;

        fl.setPower(flPower);
        bl.setPower(blPower);
        fr.setPower(frPower);
        br.setPower(brPower);
    }

    public void stop() {
        drive(0, 0, 0);
    }
}
