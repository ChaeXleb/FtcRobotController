package org.firstinspires.ftc.teamcode;
public class DoubleVect {
    private Vect a, b;
    public DoubleVect(Vect a, Vect b){
        this.a = a;
        this.b = b;
    }
    public Vect vectA(){return a;}
    public Vect vectB(){return b;}
}