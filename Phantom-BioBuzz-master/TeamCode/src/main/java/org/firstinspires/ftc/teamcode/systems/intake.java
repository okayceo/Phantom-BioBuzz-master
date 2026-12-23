package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intake
{
    private DcMotor motor;

    public intake(HardwareMap hardwareMap)
    {
        motor = hardwareMap.get(DcMotor.class, "intake");
    }

    public void in(double nr)
    {
        motor.setPower(nr);
    }

    public void out(double nr)
    {
        motor.setPower(nr);
    }

    public void stop()
    {
        motor.setPower(0);
    }
}
