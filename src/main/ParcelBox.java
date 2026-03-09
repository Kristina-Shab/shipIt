package main;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private final List<T> parcels;
    private final int maxWeight;
    private int currentWeight;

    public ParcelBox(int maxWeight) {
        parcels = new ArrayList<>();
        currentWeight = 0;
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        int remainingCapacity = maxWeight - currentWeight;
        if (parcel.weight > remainingCapacity) {
            System.out.println("Посылка в коробку не добавлена. Максимальный вес коробки будет превышен!");
            return;
        }
        parcels.add(parcel);
        currentWeight += parcel.weight;
    }

    public List<T> getAllParcels() {
        return parcels;
    }
}
