package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class transfer
{
    private DcMotorEx motor;
    public transfer(HardwareMap hw) {
        motor = hw.get(DcMotorEx.class, "transfer");
    }

    public void forward()
    {
        motor.setPower(1.0);
    }
    public void reverse()
    {
        motor.setPower(-1.0);
    }
    public void stop()
    {
        motor.setPower(0.0);
    }
}
