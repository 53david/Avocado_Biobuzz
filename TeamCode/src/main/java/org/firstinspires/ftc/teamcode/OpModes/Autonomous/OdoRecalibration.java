package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Wrappers.Hardware;

@Autonomous
public class OdoRecalibration extends LinearOpMode {
    public void runOpMode(){
        Hardware.init(hardwareMap);
        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {
            Hardware.pp.recalibrateIMU();
            requestOpModeStop();
        }
    }
}
