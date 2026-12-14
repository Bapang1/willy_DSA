package com.progression;

public class ArithmeticProgression extends Progression {

    protected long increment;

    public ArithmeticProgression() {
        this(1, 0);
    }

    public ArithmeticProgression(long stepSize) {
        this(stepSize, 0);
    }

    public ArithmeticProgression(long start, long stepSize) {
        super(start);
        increment = stepSize;
    }

    @Override
    protected void advance() {
        current += increment;
    }
}