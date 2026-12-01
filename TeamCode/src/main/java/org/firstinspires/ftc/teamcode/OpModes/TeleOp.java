package org.firstinspires.ftc.teamcode.OpModes;

import static org.firstinspires.ftc.teamcode.Wrappers.Hardware.gm1;
import static org.firstinspires.ftc.teamcode.Wrappers.Hardware.gm2;
import static org.firstinspires.ftc.teamcode.Wrappers.Hardware.prevgm1;
import static org.firstinspires.ftc.teamcode.Wrappers.Hardware.prevgm2;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.Components.Chassis.Chassis;

import org.firstinspires.ftc.teamcode.Components.Intake.Intake;

import org.firstinspires.ftc.teamcode.Components.Shooter.Shooter;
import org.firstinspires.ftc.teamcode.Wrappers.Hardware;
import org.firstinspires.ftc.teamcode.Wrappers.Odo;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(group = "TeleOp")
public class TeleOp extends LinearOpMode {
    Chassis chassis;
    Intake intake;
    Odo odo;
    Shooter shooter;
    @Override
    public void runOpMode(){

        Hardware.init(hardwareMap);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        chassis = new Chassis(Chassis.State.DRIVE);
        odo = new Odo();
        shooter = new Shooter(Shooter.State.ACTIVE);
        intake = new Intake();
        waitForStart();
        while (opModeIsActive()){

            odo.update();

            double heading = -Odo.getHeading() + Math.PI / 2;
            double X = gm1.left_stick_x;
            double Y = -gm1.left_stick_y;
            double x = X * Math.cos(heading) - Y * Math.sin(heading);
            double y = X * Math.sin(heading) + Y * Math.cos(heading);
            double rx = (gm1.left_trigger - gm1.right_trigger);
            chassis.setTargetVector(x, y, rx);
            chassis.update();

            if (gamepad1.left_bumper && intake.getState() != Intake.State.SHOOT)
                intake.setState(Intake.State.REVERSE);

            else if (gamepad1.right_bumper && intake.getState() != Intake.State.SHOOT)
                intake.setState(Intake.State.INTAKE);

            else if (gamepad1.a) {
                intake.setState(Intake.State.SHOOT);
                shooter.setState(Shooter.State.SHOOT);
            }

            shooter.update();
            intake.update();

            prevgm1.copy(gm1);
            prevgm2.copy(gm2);

            telemetry.addData("X", Odo.getX());
            telemetry.addData("Y", Odo.getY());
            telemetry.addData("Heading", Odo.getHeading());
            telemetry.addData("Current Velocity", shooter.flyWheel.getVelocity());
            telemetry.addData("Target Velocity", shooter.flyWheel.getTargetVelocity());
            telemetry.update();

        }
    }
}
