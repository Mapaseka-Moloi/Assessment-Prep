package za.co.wethinkcode.pedalpoint.fleet;

/**
 * A bike with a battery. Provided for you - do not modify.
 */
public interface Chargeable {

    /** A battery below this percentage counts as "low". */
    int LOW_BATTERY_THRESHOLD = 20;

    /**
     * Returns the current battery level, from 0 to 100.
     */
    int getBatteryPercent();

    /**
     * Charges (or sets) the battery to the given level.
     *
     * @param percent the new level, from 0 to 100
     */
    void chargeTo(int percent);

    /**
     * A bike needs charging when its battery is below {@link #LOW_BATTERY_THRESHOLD}.
     */
    default boolean needsCharge() {
        return getBatteryPercent() < LOW_BATTERY_THRESHOLD;
    }
}
