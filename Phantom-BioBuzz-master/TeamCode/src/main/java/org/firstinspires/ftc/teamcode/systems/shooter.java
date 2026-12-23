package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class shooter
{
    private DcMotorEx motor;
    private Servo servo;
    public shooter(HardwareMap hw)
    {
        motor = hw.get(DcMotorEx.class, "shooter1");
        motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        servo = hw.get(Servo.class, "blocator");
    }

    public void shoot()
    {
        motor.setPower(1.0);
    }
    public void reint()
    {
        motor.setPower(-1.0);
    }
    public void stop()
    {
        motor.setPower(0.0);
    }
    public void open()
    {
        servo.setPosition(1.0);
    }
    public void close()
    {
        servo.setPosition(0.8);
    }
}
