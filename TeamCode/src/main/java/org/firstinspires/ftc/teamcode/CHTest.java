package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="CHTestEncoder", group="Robot")

public class CHTest extends LinearOpMode {
    @Override
    public void runOpMode(){

        DcMotor Drive = hardwareMap.get(DcMotor.class, "drive");
        waitForStart();
        while(opModeIsActive()){
            double EncRotations = Drive.getCurrentPosition()/1435.0;
            double EncAngle = Drive.getCurrentPosition()/1435.0*360;
            telemetry.addData("Rotations", EncRotations);
            telemetry.addData("Count", Drive.getCurrentPosition());
            telemetry.addData("Angle", EncAngle);
            telemetry.update();
        }
    }

}
