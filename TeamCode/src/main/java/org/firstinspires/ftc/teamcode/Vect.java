package org.firstinspires.ftc.teamcode;

public class Vect {
    private double length, angle;
    public Vect(double length, double angle){
        this.length = length;
        this.angle = angle;
    }
    public double getLength(){
        return length;
    }
    public double getAngle(){
        return angle;
    }
    public double getXVect(){
        return length * Math.cos(angle);
    }
    public double getYVect(){
        return length * Math.sin(angle);
    }
}