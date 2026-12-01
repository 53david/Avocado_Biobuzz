package org.firstinspires.ftc.teamcode.Components.Shooter;

import static org.firstinspires.ftc.teamcode.Wrappers.Hardware.gm1;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Components.Intake.Pitch;

public class Shooter {
    public Flywheel flyWheel;
    ElapsedTime timer;
    public enum State {
        IDLE,
        SHOOT,
        ACTIVE,
    }

    public State state;

    public Shooter(State state) {
        timer = new ElapsedTime();
        timer.startTime();
        this.state = state;
        flyWheel = new Flywheel();
    }

    public void updateState() {
        switch (state) {
            case IDLE:
                flyWheel.setState(Flywheel.State.IDLE);
                timer.reset();
                break;
            case ACTIVE:
                flyWheel.setState(Flywheel.State.SHOOT);
                timer.reset();
                break;
            case SHOOT:
                flyWheel.setState(Flywheel.State.SHOOT);
                if (Pitch.state != Pitch.State.SHOOT) timer.reset();
                if (timer.seconds() > 0.65) state = State.ACTIVE;
                break;
        }

    }
    public void update() {
        updateState();
        flyWheel.update();

    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;

    }
}