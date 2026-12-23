package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.systems.drive;
import org.firstinspires.ftc.teamcode.systems.intake;
import org.firstinspires.ftc.teamcode.systems.shooter;
import org.firstinspires.ftc.teamcode.systems.transfer;
import org.firstinspires.ftc.teamcode.systems.rampa;

public class robot
{
    //public drive drive;
    public intake intake;
    public shooter outtake;
    public transfer transfer;
    public rampa rampa;

    public robot(HardwareMap hardwareMap)
    {
        //drive = new drive(hardwareMap);
        intake = new intake(hardwareMap);
        outtake = new shooter(hardwareMap);
        transfer = new transfer(hardwareMap);
        rampa = new rampa(hardwareMap);
    }
}
