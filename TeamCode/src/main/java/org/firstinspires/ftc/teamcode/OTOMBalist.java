package org.firstinspires.ftc.teamcode;
//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import java.util.Locale;

@TeleOp(name="Omni Linear OpMode Balist", group="Linear OpMode")
public class OTOMBalist extends LinearOpMode {

    private final ElapsedTime timer = new ElapsedTime();
    private DcMotor frD = null;
    private DcMotor flD = null;
    private DcMotor brD = null;
    private DcMotor blD = null;
    private double globalX = 0;
    private double globalY = 0;
    private double globalTheta = 0;

    @Override
    public void runOpMode(){
        flD = hardwareMap.get(DcMotor.class, "front_left_drive");
        frD = hardwareMap.get(DcMotor.class, "front_right_drive");
        blD = hardwareMap.get(DcMotor.class, "back_left_drive");
        brD = hardwareMap.get(DcMotor.class, "back_right_drive");

        flD.setDirection(DcMotor.Direction.REVERSE);
        frD.setDirection(DcMotor.Direction.REVERSE);
        blD.setDirection(DcMotor.Direction.FORWARD);
        brD.setDirection(DcMotor.Direction.FORWARD);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        timer.reset();

        while(opModeIsActive()){
            double max;

            double axial = -gamepad1.left_stick_x;
            double lateral = gamepad1.left_stick_y;
            double yaw = gamepad1.right_stick_x;

            double flP = axial + lateral + yaw;
            double frP = axial - lateral - yaw;
            double blP = axial - lateral + yaw;
            double brP = axial + lateral - yaw;

            max = Math.max(Math.abs(flP), Math.abs(frP));
            max = Math.max(max, Math.abs(blP));
            max = Math.max(max, Math.abs(brP));

            if(max > 1.0){
                flP /= max;
                frP /= max;
                blP /= max;
                brP /= max;

            }

            flD.setPower(flP);
            frD.setPower(frP);
            blD.setPower(blP);
            brD.setPower(brP);

            double deltaTheta = (frD.getCurrentPosition() - flD.getCurrentPosition()) / 2*Consts.frontEncodersRemoteness;
            double deltaY = (flD.getCurrentPosition() + frD.getCurrentPosition()) /2;
            double deltaX = frD.getCurrentPosition() - Consts.backEncoderRemoteness * deltaTheta;

            globalX += deltaX;
            globalY += deltaY;
            globalTheta += deltaTheta;

            double sHB1 = CalcBalist.computeBalistDistance(globalX, globalY, Consts.hBot, Consts.xHive1, Consts.hHive, Consts.zHive1);
            double sHB2 = CalcBalist.computeBalistDistance(globalX, globalY, Consts.hBot, Consts.xHive2, Consts.hHive, Consts.zHive2);
            double sHB3 = CalcBalist.computeBalistDistance(globalX, globalY, Consts.hBot, Consts.xHive3, Consts.hHive, Consts.zHive3);
            double sHB4 = CalcBalist.computeBalistDistance(globalX, globalY, Consts.hBot, Consts.xHive4, Consts.hHive, Consts.zHive4);

            telemetry.addData("Status", "Runtime" + timer.toString());
            telemetry.addData("Front Left/Right", "4.2f, 4.2f", flP, frP);
            telemetry.addData("Back Left/Right", "4.2f, 4.2f", blP, brP);
            telemetry.addData("position per X, Y, Theta", String.format(Locale.US,"%.1f, %.1f, %.1f", globalX, globalY, globalTheta));
            telemetry.update();
        }
    }

}

