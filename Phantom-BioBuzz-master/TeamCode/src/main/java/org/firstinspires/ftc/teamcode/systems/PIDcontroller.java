package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.util.ElapsedTime;

public class PIDcontroller
{
    private static double kp;
    private static double ki;
    private static double kd;
    private static double integral;
    private static double lastError;

    private static double integralLimit = 1.0;
    private static double outputLimit = 1.0;

    private static ElapsedTime timer = new ElapsedTime();

    public PIDcontroller(double kp, double ki, double kd)
    {
        this.kp = kp;
        this.ki = ki;
        this.kd = kd;
        timer.reset();
    }

    public static double calculate(double target, double current)
    {
        double error = target - current;

        double dt = timer.seconds();
        timer.reset();

        if(dt <= 0.0001)
        {
            return 0;
        }

        integral += error * dt;
        integral = Math.max(-integralLimit, Math.min(integral, integralLimit));

        double derivative = (error - lastError) / dt;

        lastError = error;

        double output = kp * error + ki * integral + kd * derivative;

        return Math.max(-outputLimit, Math.min(output, outputLimit));
    }

    public void setOutputLimit(double limit)
    {
        outputLimit = Math.abs(limit);
    }

    public void setIntegralLimit(double limit)
    {
        integralLimit = Math.abs(limit);
    }

    public void reset()
    {
        integral = 0;
        lastError = 0;
        timer.reset();
    }
}