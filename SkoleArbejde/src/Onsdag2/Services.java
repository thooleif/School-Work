package Onsdag2;

public class Services {
    private String name;
    private int price;

    Services(String name, int price){
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + ": " + price + " kr.";
    }
}
