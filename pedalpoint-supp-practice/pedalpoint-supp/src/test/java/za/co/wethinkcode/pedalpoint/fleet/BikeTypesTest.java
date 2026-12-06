package za.co.wethinkcode.pedalpoint.fleet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static za.co.wethinkcode.pedalpoint.fleet.Types.asBike;
import static za.co.wethinkcode.pedalpoint.fleet.Types.asChargeable;

class BikeTypesTest {

    private CityBike city;
    private EBike ebike;
    private CargoBike cargo;

    @BeforeEach
    void setUp() {
        city = new CityBike("CB-1", "Trek Verve", "Maboneng", 7);
        ebike = new EBike("EB-1", "Giant Explore E+", "Melville", 0.5);
        cargo = new CargoBike("CG-1", "Urban Arrow", "Sandton", 100);
    }

    @Test
    void allTypesAreBikes() {
        assertInstanceOf(Bike.class, city);
        assertInstanceOf(Bike.class, ebike);
        assertInstanceOf(Bike.class, cargo);
    }

    // --- CityBike ---

    @Test
    void cityBikeRateAndType() {
        assertEquals(80.0, city.dailyRate(), 0.001);
        assertEquals("City", city.bikeType());
        assertEquals(7, city.getGears());
    }

    @Test
    void cityBikeRejectsNonPositiveGears() {
        assertThrows(IllegalArgumentException.class, () -> new CityBike("CB-2", "m", "s", 0));
        assertThrows(IllegalArgumentException.class, () -> new CityBike("CB-2", "m", "s", -3));
    }

    @Test
    void cityBikeIsNotChargeable() {
        assertFalse(Chargeable.class.isAssignableFrom(CityBike.class));
    }

    // --- EBike ---

    @Test
    void eBikeRateIsBasePlusPerKwh() {
        assertEquals(EBike.BASE_RATE + 0.5 * EBike.RATE_PER_KWH, ebike.dailyRate(), 0.001);
        assertEquals(140.0, ebike.dailyRate(), 0.001);
        assertEquals("E-Bike", ebike.bikeType());
        assertEquals(0.5, ebike.getBatteryKwh(), 0.001);
    }

    @Test
    void eBikeRejectsNonPositiveBatteryCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new EBike("EB-2", "m", "s", 0));
    }

    @Test
    void eBikeIsChargeableAndStartsFull() {
        assertTrue(Chargeable.class.isAssignableFrom(EBike.class));
        assertEquals(100, asChargeable(ebike).getBatteryPercent());
    }

    @Test
    void chargeToSetsBatteryAndValidatesRange() {
        Chargeable c = asChargeable(ebike);
        c.chargeTo(55);
        assertEquals(55, c.getBatteryPercent());
        assertThrows(IllegalArgumentException.class, () -> c.chargeTo(101));
        assertThrows(IllegalArgumentException.class, () -> c.chargeTo(-1));
        assertEquals(55, c.getBatteryPercent());
    }

    @Test
    void eBikeCannotBeHiredWithLowBattery() {
        asChargeable(ebike).chargeTo(19);
        assertThrows(IllegalStateException.class, () -> asBike(ebike).checkOut());
        assertFalse(asBike(ebike).isHired(), "a failed check-out must leave the bike available");
    }

    @Test
    void eBikeCanBeHiredAtExactlyTheThreshold() {
        asChargeable(ebike).chargeTo(20);
        asBike(ebike).checkOut();
        assertTrue(asBike(ebike).isHired());
    }

    @Test
    void eBikeDrainsTwoPercentPerKm() {
        asBike(ebike).checkOut();
        asBike(ebike).checkIn(10);
        assertEquals(80, asChargeable(ebike).getBatteryPercent());
        assertEquals(10.0, asBike(ebike).getOdometerKm(), 0.001);
    }

    @Test
    void batteryNeverDropsBelowZero() {
        asBike(ebike).checkOut();
        asBike(ebike).checkIn(80);
        assertEquals(0, asChargeable(ebike).getBatteryPercent());
    }

    @Test
    void failedCheckInDoesNotDrainBattery() {
        assertThrows(IllegalStateException.class, () -> asBike(ebike).checkIn(10));
        assertEquals(100, asChargeable(ebike).getBatteryPercent());
    }

    @Test
    void eBikeToStringIncludesType() {
        assertTrue(ebike.toString().contains("E-Bike"));
        assertTrue(ebike.toString().contains("EB-1"));
    }

    // --- CargoBike ---

    @Test
    void cargoRateIsBasePlusPerKgCapacity() {
        assertEquals(CargoBike.BASE_RATE + 100 * CargoBike.RATE_PER_KG, cargo.dailyRate(), 0.001);
        assertEquals(150.0, cargo.dailyRate(), 0.001);
        assertEquals("Cargo", cargo.bikeType());
        assertEquals(100.0, cargo.getMaxLoadKg(), 0.001);
    }

    @Test
    void cargoRejectsNonPositiveLoad() {
        assertThrows(IllegalArgumentException.class, () -> new CargoBike("CG-2", "m", "s", 0));
    }

    @Test
    void cargoIsChargeableAndDrainsThreePercentPerKm() {
        assertTrue(Chargeable.class.isAssignableFrom(CargoBike.class));
        asBike(cargo).checkOut();
        asBike(cargo).checkIn(10);
        assertEquals(70, asChargeable(cargo).getBatteryPercent());
    }

    @Test
    void cargoCannotBeHiredWithLowBattery() {
        asChargeable(cargo).chargeTo(5);
        assertThrows(IllegalStateException.class, () -> asBike(cargo).checkOut());
    }

    // --- polymorphism ---

    @Test
    void sameCallBehavesDifferentlyPerSubtype() {
        Bike[] bikes = {asBike(city), asBike(ebike), asBike(cargo)};
        double[] expected = {80.0, 140.0, 150.0};
        for (int i = 0; i < bikes.length; i++) {
            assertEquals(expected[i], bikes[i].dailyRate(), 0.001);
        }
    }
}
