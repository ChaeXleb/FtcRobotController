package org.firstinspires.ftc.teamcode;

public class CalcVectors {
    public static DoubleVect computeVectors(Vect a){
        Vect e = new Vect((a.getLength()*(Math.sin(a.getAngle()) + Math.cos(a.getAngle()))*Math.sqrt(2)/4), Math.PI/4);
        Vect f = new Vect((a.getLength()*(Math.sin(a.getAngle()) - Math.cos(a.getAngle()))*Math.sqrt(2)/4), Math.PI/4);
        return new DoubleVect(e, f);
    }
}
