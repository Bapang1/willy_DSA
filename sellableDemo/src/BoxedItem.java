import java.awt.*;

public class BoxedItem implements Sellable,Transporatable{
    private String descript;
    private int price;
    private int weight;
    private boolean hazardous;
    private int height=0;
    private int width=0;
    private int depth=0;

    public BoxedItem(String descript, int price, int weight, boolean hazardous) {
        this.descript = descript;
        this.price = price;
        this.weight = weight;
        this.hazardous = hazardous;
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
        return price/2;
    }

    @Override
    public int width() {
        return weight;
    }

    @Override
    public boolean isHazardous() {
        return hazardous;
    }

    public int insureValue(){
        return price * 2;
    }

    public void setBox(int h,int w,int d){
        height = h;
        width = w;
        depth = d;
    }
}
