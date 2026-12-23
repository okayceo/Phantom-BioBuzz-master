package org.firstinspires.ftc.teamcode.systems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.hardware.DcMotorEx;

public class HiveAllignment
{
    private DcMotorEx sf, ss, df, ds;
    public HiveAllignment()
    {
        sf = hardwareMap.get(DcMotorEx.class, "sf");
        ss = hardwareMap.get(DcMotorEx.class, "ss");
        df = hardwareMap.get(DcMotorEx.class, "df");
        ds = hardwareMap.get(DcMotorEx.class, "ds");
    }

    public void stopAll()
    {
        sf.setPower(0);
        ss.setPower(0);
        df.setPower(0);
        ds.setPower(0);
    }

    public void hiveAllignmentStangaRed()
    {
        sf.setPower(PIDcontroller.calculate(0.6, sf.getCurrentPosition()));
        ss.setPower(PIDcontroller.calculate(-0.2, ss.getCurrentPosition()));
        df.setPower(PIDcontroller.calculate(-0.13, df.getCurrentPosition()));
        ds.setPower(PIDcontroller.calculate(0.23, ds.getCurrentPosition()));
        stopAll();
    }

    public void hiveAllignmentStangaBlue()
    {
        sf.setPower(PIDcontroller.calculate(-0.65, sf.getCurrentPosition()));
        ss.setPower(PIDcontroller.calculate(0.7, ss.getCurrentPosition()));
        df.setPower(PIDcontroller.calculate(0.03, df.getCurrentPosition()));
        ds.setPower(PIDcontroller.calculate(-0.23, ds.getCurrentPosition()));
        stopAll();
    }

    public void hiveAllignmentDreaptaRed()
    {
        sf.setPower(PIDcontroller.calculate(0.2, sf.getCurrentPosition()));
        ss.setPower(PIDcontroller.calculate(-0.17, ss.getCurrentPosition()));
        df.setPower(PIDcontroller.calculate(-0.49, df.getCurrentPosition()));
        ds.setPower(PIDcontroller.calculate(0.53, ds.getCurrentPosition()));
        stopAll();
    }

    public void hiveAllignmentDreaptaBlue()
    {
        sf.setPower(PIDcontroller.calculate(-0.75, sf.getCurrentPosition()));
        ss.setPower(PIDcontroller.calculate(0.1, ss.getCurrentPosition()));
        df.setPower(PIDcontroller.calculate(0.43, df.getCurrentPosition()));
        ds.setPower(PIDcontroller.calculate(-0.33, ds.getCurrentPosition()));
        stopAll();
    }
}
