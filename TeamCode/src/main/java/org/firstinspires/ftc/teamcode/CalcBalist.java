package org.firstinspires.ftc.teamcode;

public class CalcBalist {
    public static double computeBalistAngle(double speed, double s){
        //угол alpha
        return Math.atan((Math.pow(speed, 2.0)/ (Consts.g * s)) * (1.0 + Math.sqrt(1.0 - (2.0 * (Consts.g * Consts.hHive) / Math.pow(speed, 2)) - (Math.pow(Consts.g, 2) * Math.pow(s, 2) / Math.pow(speed, 4)))));
    }
    public static double computeBalistDistance(double xBot, double yBot, double zBot, double xHive, double yHive, double zHive){
        //Расстояние по прямой от точки запуска до улья S
        return Math.sqrt((Math.pow((xHive - xBot), 2.0) + Math.pow((yHive - yBot), 2.0)) + Math.pow((zHive - Consts.hBot), 2.0));
    }
}
