package parceltype;

public class PerishableParcel extends Parcel {

    protected int timeToLive;
    private static final double BASE_RATE = 3.0;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка " + getDescription() + " упакована");
    }

    @Override
    public double calculateDeliveryCost() {
        return weight * BASE_RATE;
    }

    @Override
    public int getWeight() {
        return weight;
    }

    public boolean isExpired(int currentDay) {
        return currentDay > (getSendDay() + timeToLive);
    }
}
