package za.co.wethinkcode.pedalpoint.fleet;

public class Bike {

    // TODO: declare the private fields (decide which ones are immutable)

    public Bike(String bikeId, String model, String station) {
        // TODO: implement constructor (a blank or null bikeId is rejected; a new bike is available with 0 km)
        throw new UnsupportedOperationException("TODO");
    }

    public String getBikeId() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getModel() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getStation() {
        throw new UnsupportedOperationException("TODO");
    }

    public void moveToStation(String newStation) {
        throw new UnsupportedOperationException("TODO");
    }

    public double getOdometerKm() {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isHired() {
        throw new UnsupportedOperationException("TODO");
    }

    public void checkOut() {
        throw new UnsupportedOperationException("TODO");
    }

    public void checkIn(double kmRidden) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: override toString()

    // TODO: dailyRate() and bikeType() must be abstract in the finished design
    public double dailyRate() {
        throw new UnsupportedOperationException("TODO");
    }

    public String bikeType() {
        throw new UnsupportedOperationException("TODO");
    }
}
