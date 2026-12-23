package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class rampa
{
    private Servo servo;
    public rampa(HardwareMap hw)
    {
        servo = hw.get(Servo.class, "floare");
    }

    public void release()
    {
        servo.setPosition(0.9);
    }
    public void retract()
    {
        servo.setPosition(0.64);
    }
}
