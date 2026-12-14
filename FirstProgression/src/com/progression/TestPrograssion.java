package com.progression;

public class TestPrograssion {
    public static void main(String [] args){
        Progression pro ;
        pro = new ArithmeticProgression(2);
        pro.printProgression(10);
        pro = new GeometricProgression(2);
        pro.printProgression(10);
    }
}
