package za.co.wethinkcode.pedalpoint.fleet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static za.co.wethinkcode.pedalpoint.fleet.Types.asBike;
import static za.co.wethinkcode.pedalpoint.fleet.Types.asChargeable;

class HireStationTest {

    private HireStation station;
    private Bike city;
    private Bike ebike;
    private Bike cargo;

    @BeforeEach
    void setUp() {
        station = new HireStation("Maboneng Hub");
        city = asBike(new CityBike("CB-1", "Trek Verve", "Maboneng Hub", 7));     // rate 80
        ebike = asBike(new EBike("EB-1", "Giant Explore", "Maboneng Hub", 0.5));  // rate 140
        cargo = asBike(new CargoBike("CG-1", "Urban Arrow", "Maboneng Hub", 100)); // rate 150
    }

    private void addAll() {
        station.addBike(city);
        station.addBike(ebike);
        station.addBike(cargo);
    }

    @Test
    void stationNameIsStored() {
        assertEquals("Maboneng Hub", station.getStationName());
    }

    @Test
    void newStationIsEmpty() {
        assertTrue(station.getBikes().isEmpty());
        assertEquals(0.0, station.averageOdometerKm(), 0.001);
        assertEquals(0.0, station.totalDailyRateOfAvailableBikes(), 0.001);
    }

    @Test
    void addAndFind() {
        addAll();
        assertSame(ebike, station.findBike("EB-1"));
        assertEquals(3, station.getBikes().size());
    }

    @Test
    void findReturnsNullWhenMissing() {
        assertNull(station.findBike("NOPE"));
    }

    @Test
    void duplicateIdIsRejected() {
        station.addBike(city);
        Bike clone = asBike(new CityBike("CB-1", "Other", "Maboneng Hub", 3));
        assertThrows(IllegalArgumentException.class, () -> station.addBike(clone));
        assertEquals(1, station.getBikes().size());
    }

    @Test
    void nullBikeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> station.addBike(null));
    }

    @Test
    void getBikesIsUnmodifiable() {
        addAll();
        assertThrows(UnsupportedOperationException.class, () -> station.getBikes().add(city));
    }

    @Test
    void availableBikesExcludesHiredBikes() {
        addAll();
        city.checkOut();
        List<Bike> available = station.availableBikes();
        assertEquals(2, available.size());
        assertFalse(available.contains(city));
    }

    @Test
    void availableBikesReturnsANewList() {
        addAll();
        List<Bike> first = station.availableBikes();
        first.clear();
        assertEquals(3, station.availableBikes().size());
    }

    @Test
    void chargeableBikesOnlyContainsBatteryBikes() {
        addAll();
        List<Chargeable> chargeable = station.chargeableBikes();
        assertEquals(2, chargeable.size());
        assertTrue(chargeable.contains(asChargeable(ebike)));
        assertTrue(chargeable.contains(asChargeable(cargo)));
    }

    @Test
    void chargeableBikesReturnsANewList() {
        addAll();
        station.chargeableBikes().clear();
        assertEquals(2, station.chargeableBikes().size());
    }

    @Test
    void bikesNeedingChargeFiltersOnTheDefaultMethod() {
        addAll();
        asChargeable(cargo).chargeTo(10);
        List<Chargeable> low = station.bikesNeedingCharge();
        assertEquals(1, low.size());
        assertSame(asChargeable(cargo), low.get(0));
    }

    @Test
    void totalDailyRateCountsOnlyAvailableBikes() {
        addAll();
        assertEquals(370.0, station.totalDailyRateOfAvailableBikes(), 0.001);
        ebike.checkOut();
        assertEquals(230.0, station.totalDailyRateOfAvailableBikes(), 0.001);
    }

    @Test
    void averageOdometerIsTheMeanAcrossAllBikes() {
        addAll();
        city.checkOut();
        city.checkIn(30);
        cargo.checkOut();
        cargo.checkIn(60);
        assertEquals(30.0, station.averageOdometerKm(), 0.001);
    }

    @Test
    void bikesByOdometerDescendingSortsAndBreaksTiesById() {
        addAll();
        ebike.checkOut();
        ebike.checkIn(50);
        city.checkOut();
        city.checkIn(10);
        cargo.checkOut();
        cargo.checkIn(10);
        List<Bike> sorted = station.bikesByOdometerDescending();
        assertEquals(List.of(ebike, city, cargo), sorted); // tie on 10 km: "CB-1" sorts before "CG-1"
    }

    @Test
    void sortingDoesNotReorderTheStationsOwnList() {
        addAll();
        ebike.checkOut();
        ebike.checkIn(50);
        station.bikesByOdometerDescending();
        assertEquals(List.of(city, ebike, cargo), station.getBikes());
    }

    @Test
    void bikesByTypeGroupsUsingBikeType() {
        addAll();
        Bike second = asBike(new CityBike("CB-2", "Trek Verve", "Maboneng Hub", 7));
        station.addBike(second);
        Map<String, List<Bike>> grouped = station.bikesByType();
        assertEquals(List.of("Cargo", "City", "E-Bike"), List.copyOf(grouped.keySet()));
        assertEquals(List.of(city, second), grouped.get("City"));
        assertEquals(List.of(cargo), grouped.get("Cargo"));
    }
}
