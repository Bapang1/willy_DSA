package com.progression;

public class GeometricProgression extends Progression{
    protected long base;

    public GeometricProgression() {
        this(2,1);
    }

    public GeometricProgression(long b) {
        this(b,1);
    }

    public GeometricProgression(long start, long b) {
        super(start);
        this.base = b;
    }

    protected void advaance(){
        current *= base;
    }
}
