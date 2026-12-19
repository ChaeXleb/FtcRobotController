package org.firstinspires.ftc.teamcode;
//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import android.util.Size;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import java.util.Locale;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import java.util.List;

@TeleOp(name="Omni Linear OpMode Balist", group="Linear OpMode")
public class OTOMBalist extends LinearOpMode {

    private final ElapsedTime timer = new ElapsedTime();
    private double globalX = 0;
    private double globalY = 0;
    private double globalTheta = 0;
    private double sHB;

    @Override
    public void runOpMode(){
        AprilTagProcessor aprilTag = new AprilTagProcessor.Builder()
                .build();

        VisionPortal visionPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
                .setCameraResolution(new Size(640, 480))
                .addProcessor(aprilTag)
                .build();

         DcMotor frD = hardwareMap.get(DcMotor.class, "front_right_drive");
         DcMotor flD = hardwareMap.get(DcMotor.class, "front_left_drive");
         DcMotor brD = hardwareMap.get(DcMotor.class, "back_right_drive");
         DcMotor blD = hardwareMap.get(DcMotor.class, "back_left_drive");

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

            double deltaTheta = (frD.getCurrentPosition() - flD.getCurrentPosition()) / 2.0 *Consts.frontEncodersRemoteness;
            double deltaY = (flD.getCurrentPosition() + frD.getCurrentPosition()) /2.0 ;
            double deltaX = frD.getCurrentPosition() - Consts.backEncoderRemoteness * deltaTheta;

            globalX += deltaX;
            globalY += deltaY;
            globalTheta += deltaTheta;

            List<AprilTagDetection> currentDetections = aprilTag.getDetections();
            telemetry.addData("# AprilTags Detected", currentDetections.size());

            for (AprilTagDetection detection : currentDetections) {

                if(detection.ftcPose != null){
                    telemetry.addLine(" --- Pose data ---");
                    telemetry.addLine(String.format(Locale.US, "XYZ %6.1f %6.1f %6.1f", detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
                    telemetry.addLine(String.format(Locale.US, "PRY %6.1f %6.1f %6.1f  (deg)", detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
                    telemetry.addLine(String.format(Locale.US, "RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
                }

                if(detection instanceof AprilTagClusterDetection){
                    AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;

                    if("RED SCORING".equals(cluster.metadata.name)){
                        sHB = CalcBalist.computeBalistDistance(globalX, globalY, Consts.hBot, Consts.xHive1, Consts.hHive, Consts.zHive1);
                        telemetry.addLine(String.format("Cluster Name: %s", cluster.metadata.name));
                    }
                    else if("RED AUDIENCE".equals(cluster.metadata.name)){
                        sHB = CalcBalist.computeBalistDistance(globalX, globalY, Consts.hBot, Consts.xHive2, Consts.hHive, Consts.zHive2);
                        telemetry.addLine(String.format("Cluster Name: %s", cluster.metadata.name));
                    }
                    else if("BLUE SCORING".equals(cluster.metadata.name)){
                        sHB = CalcBalist.computeBalistDistance(globalX, globalY, Consts.hBot, Consts.xHive3, Consts.hHive, Consts.zHive3);
                        telemetry.addLine(String.format("Cluster Name: %s", cluster.metadata.name));
                    }
                    else if("BLUE AUDIENCE".equals(cluster.metadata.name)){
                        sHB = CalcBalist.computeBalistDistance(globalX, globalY, Consts.hBot, Consts.xHive4, Consts.hHive, Consts.zHive4);
                        telemetry.addLine(String.format("Cluster Name: %s", cluster.metadata.name));
                    }
                }
            }

            double launchAngle = CalcBalist.computeBalistAngle(Consts.speed, sHB);

            telemetry.addData("Status", "Runtime" + timer.toString());
            telemetry.addData("Front Left/Right", "4.2f, 4.2f", flP, frP);
            telemetry.addData("Back Left/Right", "4.2f, 4.2f", blP, brP);
            telemetry.addData("position per X, Y, Theta", String.format(Locale.US,"%.1f, %.1f, %.1f", globalX, globalY, globalTheta));
            telemetry.addData("S", sHB);
            telemetry.update();
        }
    }

}

