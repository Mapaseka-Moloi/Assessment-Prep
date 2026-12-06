package za.co.wethinkcode.pedalpoint.fleet;

public class CargoBike {

    public static final double BASE_RATE = 100.00;
    public static final double RATE_PER_KG = 0.50;
    public static final int DRAIN_PERCENT_PER_KM = 3;

    // TODO: declare private field(s)

    public CargoBike(String bikeId, String model, String station, double maxLoadKg) {
        // TODO: implement constructor
        throw new UnsupportedOperationException("TODO");
    }

    public double getMaxLoadKg() {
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
