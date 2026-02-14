package parceltype;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox <T extends Parcel> {

    private List<T> parcels;
    private int maxWeight;
    private int currentWeight;

    public ParcelBox(int maxWeight) {
        this.parcels = new ArrayList<>();
        this.maxWeight = maxWeight;
        this.currentWeight= 0;
    }

    public void addParcel(T parcel) {
        int parcelWeight = parcel.getWeight();
        if (currentWeight + parcelWeight <= maxWeight) {
            parcels.add(parcel);
            currentWeight += parcelWeight;
        } else {
            System.out.println("Нельзя добавить посылку: превышение максимального веса коробки.");
        }
    }

    public List<T> getAllParcels() {
        return parcels;
    }
}
