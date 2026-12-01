package org.firstinspires.ftc.teamcode.Components.Intake;

import static org.firstinspires.ftc.teamcode.Wrappers.Hardware.gm1;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.util.ElapsedTime;
@Config
public class Intake {
    ElapsedTime timer, storageTimer;
    public ActiveIntake activeIntake;
    public Transfer transfer;
    public Pitch pitch;
    public enum State{
        IDLE,
        REVERSE,
        INTAKE,
        SHOOT(IDLE);
        State nextState;
        State(State nextState){
            this.nextState = nextState;
        }
        State(){
            this.nextState = this;
        }
    }
    public State state;
    public Intake(){
        state = State.IDLE;
        timer = new ElapsedTime();
        storageTimer = new ElapsedTime();
        activeIntake = new ActiveIntake();
        transfer = new Transfer();
        pitch = new Pitch();
    }
    public void update(){
        stateUpdate();
        activeIntake.update();
        transfer.update();
        pitch.update();
    }
    public void stateUpdate(){
        switch (state){
            case IDLE:
                timer.reset();
                activeIntake.setState(ActiveIntake.State.IDLE);
                transfer.setState(Transfer.State.IDLE);
                if (pitch.getState()!= Pitch.State.IDLE && pitch.getState() == Pitch.State.IDLE)pitch.setState(Pitch.State.GOING_IDLE);
                break;
            case REVERSE:
                timer.reset();
                activeIntake.setState(ActiveIntake.State.REVERSE);
                transfer.setState(Transfer.State.IDLE);
                if (pitch.getState()!= Pitch.State.IDLE && pitch.getState() == Pitch.State.IDLE)pitch.setState(Pitch.State.GOING_IDLE);
                break;
            case INTAKE:
                timer.reset();
                activeIntake.setState(ActiveIntake.State.INTAKE);
                if (pitch.getState()!= Pitch.State.IDLE && pitch.getState() == Pitch.State.IDLE){pitch.setState(Pitch.State.GOING_IDLE);transfer.setState(Transfer.State.IDLE);}
                else transfer.setState(Transfer.State.ACTIVE);
                break;
            case SHOOT:
                activeIntake.setState(ActiveIntake.State.INTAKE);
                if (pitch.getState() != Pitch.State.GOING_SHOOT && pitch.getState() != Pitch.State.SHOOT) pitch.setState(Pitch.State.GOING_SHOOT);
                if (pitch.getState()== Pitch.State.SHOOT){transfer.setState(Transfer.State.ACTIVE);}
                if (timer.seconds()>0.65) state = state.nextState;
                break;
        }

    }
    public void setState(State state){
        this.state = state;
    }
    public State getState(){
        return state;
    }
}
