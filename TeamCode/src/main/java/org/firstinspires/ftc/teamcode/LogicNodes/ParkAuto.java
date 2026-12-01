package org.firstinspires.ftc.teamcode.LogicNodes;



import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Components.Chassis.Chassis;
import org.firstinspires.ftc.teamcode.Components.Intake.Intake;
import org.firstinspires.ftc.teamcode.Components.Shooter.Shooter;

import org.firstinspires.ftc.teamcode.Wrappers.Hardware;
import org.firstinspires.ftc.teamcode.Wrappers.Node;
import org.firstinspires.ftc.teamcode.Wrappers.Odo;
import org.firstinspires.ftc.teamcode.Wrappers.Pose2D;

public class ParkAuto {
    public static Pose2D parkPos = new Pose2D(2850,-200,Math.PI/2);
    public static Pose2D shootPos = new Pose2D(3050,-740,Math.PI);
    boolean hasShot = false;
    public ElapsedTime globalTimer; ElapsedTime timer;
    Chassis chassis;
    public Shooter shooter;
    Intake intake;
    public Odo odo;
    Node shoot,garden,flower1,flower2,goingFlower1,goingFlower2,park;
    public Node currentNode;
    public ParkAuto(HardwareMap hardwareMap){
        Hardware.init(hardwareMap);
        globalTimer = new ElapsedTime(); timer = new ElapsedTime();

        chassis = new Chassis(Chassis.State.PID);
        shooter = new Shooter(Shooter.State.ACTIVE);
        odo =new Odo();
        intake = new Intake();

        shoot = new Node("shoot");
        garden = new Node("garden");
        flower1 = new Node("flower1");
        flower2 = new Node("flower2");
        goingFlower1 = new Node("goingFlower1");
        goingFlower2 = new Node("goingFlower2");
        park = new Node("park");
        currentNode = shoot;
        shoot.addConditions(
                ()->{
                    chassis.setTargetPosition(shootPos);
                    if (shooter.getState()!= Shooter.State.SHOOT)shooter.setState(Shooter.State.ACTIVE);
                    if (!chassis.inPosition(120,120,0.1)) intake.setState(Intake.State.IDLE);
                    else if (chassis.inPosition(120,120,0.1) && !hasShot && globalTimer.seconds()>5) {
                        intake.setState(Intake.State.SHOOT);
                        shooter.setState(Shooter.State.SHOOT);
                        hasShot = true;
                    }
                },
                ()->{
                    return intake.getState()!= Intake.State.SHOOT && hasShot;
                },
                new Node[]{park}
        );
        park.addConditions(
                ()->{
                    chassis.setTargetPosition(parkPos);
                    intake.setState(Intake.State.IDLE);
                },
                ()->{
                    return true;
                },
                new Node[]{park}
        );
    }
    public void update(){

        currentNode.run();
        chassis.update();
        intake.update();
        shooter.update();
        odo.update();

        if (currentNode!=shoot) hasShot = false;
        if (globalTimer.seconds()>27.5 && currentNode!=park) currentNode = park;
        if (currentNode.transition()){
            currentNode = currentNode.next[Math.min(currentNode.index++,currentNode.next.length-1)];            }
    }
}

