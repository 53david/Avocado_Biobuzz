package org.firstinspires.ftc.teamcode.Components.Shooter;



import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Wrappers.Hardware;

@Config
public class Flywheel {
    public DcMotorEx encoder,shoot1,shoot2;
    public static double Kp = 0.00041;
    public static double Ks = 0.07;
    public static double Kv = 0.000255;
    public static double shootPower = 1600,idlePower = 1200;
    public static double error = 0,currentVelocity = 0,targetVelocity =0,prevVelocity = 0;
    public enum State{
        IDLE(idlePower),
        SHOOT(shootPower);
        double power;
        State(double power){
            this.power = power;
        }

    }
    public static double errorThreshold = 20;
    public State state = State.SHOOT;
    public static double rpm = 0;
    public Flywheel(){

        encoder = Hardware.mch3;
        shoot1 = Hardware.mch1;
        shoot2 = Hardware.mch0;

        shoot2.setDirection(DcMotorEx.Direction.REVERSE);
        shoot1.setDirection(DcMotorEx.Direction.FORWARD);
    }
    public void update(){
        targetVelocity = state.power;
        currentVelocity = encoder.getVelocity();
        error = targetVelocity-currentVelocity;
        updateState();
        updatePower();
        updateHardware();
        prevVelocity = currentVelocity;

    }
    private void updateState(){
        switch (state){
            case IDLE:
            case SHOOT:
                break;
        }
    }
    private void updatePower(){
        State.SHOOT.power = shootPower;
        State.IDLE.power = idlePower;
    }
    private void updateHardware(){
        rpm = Kv * state.power + error * Kp + Ks;
        shoot1.setPower(rpm);
        shoot2.setPower(rpm);

    }
    public boolean isReady(){
        return Math.abs(currentVelocity-state.power) < errorThreshold;
    }
    public double getVelocity(){
        return currentVelocity;
    }
    public double getTargetVelocity(){
        return state.power;
    }
    public static double getAngularVelocity(){
        return currentVelocity * 2 * Math.PI / 60;
    }
    public void setState(State state){
        this.state = state;
    }
    public State getState(){
        return state;
    }
}