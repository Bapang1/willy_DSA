package com.progression;

public class FibonacciProgression extends Progression{
    protected long prev;

    public FibonacciProgression() {
        this(0,1);
    }

    public FibonacciProgression(long start, long second) {
        super(start);
        this.prev = second - start;
    }

    protected void advance(){
        long temp = prev;
        prev = current;
        current += temp;
    }
}
