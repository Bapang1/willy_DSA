public class Boxed2 implements Insurable {

    private String descript;
    private int price;
    private int weight;
    private boolean hazardous;

    public Boxed2(String descript, int price,
                  int weight, boolean hazardous) {
        this.descript = descript;
        this.price = price;
        this.weight = weight;
        this.hazardous = hazardous;
    }

    @Override
    public int insuredValue() {
        return price * 2;
    }

    @Override
    public String description() {
        return descript;
    }

    @Override
    public int listPrice() {
        return price;
    }

    @Override
    public int lowestPrice() {
        return price / 2;
    }

    @Override
    public int width() {
        return weight;
    }

    @Override
    public boolean isHazardous() {
        return hazardous;
    }
}