package za.co.wethinkcode.pedalpoint.fleet;

public class EBike {

    public static final double BASE_RATE = 120.00;
    public static final double RATE_PER_KWH = 40.00;
    public static final int DRAIN_PERCENT_PER_KM = 2;

    // TODO: declare private field(s)

    public EBike(String bikeId, String model, String station, double batteryKwh) {
        // TODO: implement constructor
        throw new UnsupportedOperationException("TODO");
    }

    public double getBatteryKwh() {
        throw new UnsupportedOperationException("TODO");
    }

    public int getBatteryPercent() {
        throw new UnsupportedOperationException("TODO");
    }

    public void chargeTo(int percent) {
        throw new UnsupportedOperationException("TODO");
    }

    public void checkOut() {
        throw new UnsupportedOperationException("TODO");
    }

    public void checkIn(double kmRidden) {
        throw new UnsupportedOperationException("TODO");
    }

    public double dailyRate() {
        throw new UnsupportedOperationException("TODO");
    }

    public String bikeType() {
        throw new UnsupportedOperationException("TODO");
    }
}
