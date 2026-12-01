package org.firstinspires.ftc.teamcode.Wrappers;

import com.qualcomm.hardware.rev.RevSPARKMini;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.hardware.configuration.typecontainers.MotorConfigurationType;

public class Hardware {
    public static Gamepad gm1,gm2,prevgm1,prevgm2;
    public static DcMotorEx mch0, mch1, mch2, mch3, mch4, mch5, mch6, mch7;
    public static ServoImplEx ssh0, ssh1, ssh2, ssh3, ssh4, ssh5;
    public static GoBildaPinpointDriver pp;


    public static void unlock(DcMotorEx motor)
    {
        MotorConfigurationType mct = motor.getMotorType();
        mct.setAchieveableMaxRPMFraction(1);
        motor.setMotorType(mct);
    }



    public static void init(HardwareMap hardwareMap)
    {

        gm1 = new Gamepad();
        prevgm1 = new Gamepad();
        gm2 = new Gamepad();
        prevgm2 = new Gamepad();

        mch0=hardwareMap.get(DcMotorEx.class, "mch0");
        mch1=hardwareMap.get(DcMotorEx.class, "mch1");
        mch2=hardwareMap.get(DcMotorEx.class, "mch2");
        mch3=hardwareMap.get(DcMotorEx.class, "mch3");

        mch4=hardwareMap.get(DcMotorEx.class, "mch4");
        mch5=hardwareMap.get(DcMotorEx.class, "mch5");
        mch6=hardwareMap.get(DcMotorEx.class, "mch6");
        mch7=hardwareMap.get(DcMotorEx.class, "mch7");

        unlock(mch0);
        unlock(mch1);
        unlock(mch2);
        unlock(mch3);
        unlock(mch4);
        unlock(mch5);
        unlock(mch6);
        unlock(mch7);

        ssh0=hardwareMap.get(ServoImplEx.class, "ssh0");
        pp = hardwareMap.get(GoBildaPinpointDriver.class,"odo");


    }

}