public abstract class AbstractProgression {
    protected long current;

    public AbstractProgression() {
        this(0);
    }

    public AbstractProgression(long current) {
        this.current = current;
    }
    public long nextValue(){
        long answerd = current;
        advance();
        return answerd;
    }
    public void printProgression(int n){
        System.out.print(nextValue());
        for(int j=1; j<n ; j++)
            System.out.print(" "+nextValue());

        System.out.println();
    }

    protected abstract void advance();
}
