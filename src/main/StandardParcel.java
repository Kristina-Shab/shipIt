package main;

public class StandardParcel extends Parcel {
    private static final int PRICE = 2;

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public int getPrice() {
        return PRICE;
    }

    @Override
    public String toString() {
        return "StandardParcel{} " + super.toString();
    }
}
