package parceltype;

public class FragileParcel extends Parcel implements Trackable {

    private static final double BASE_RATE = 4.0;

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка " + getDescription() + " обернута в защитную пленку");
        System.out.println("Посылка " + getDescription() + " упакована");
    }

    @Override
    public double calculateDeliveryCost() {
        return weight * BASE_RATE;
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка " + getDescription() + " изменила местоположение на " + newLocation);
    }

    @Override
    public int getWeight() {
        return weight;
    }
}
