package za.co.wethinkcode.pedalpoint.fleet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;
import static za.co.wethinkcode.pedalpoint.fleet.Types.asBike;

class BikeTest {

    private Bike bike;

    @BeforeEach
    void setUp() {
        bike = asBike(new CityBike("CB-1", "Trek Verve", "Maboneng", 7));
    }

    // --- design checks ---

    @Test
    void bikeIsAbstract() {
        assertTrue(Modifier.isAbstract(Bike.class.getModifiers()), "Bike must be declared abstract");
    }

    @Test
    void fieldsArePrivate() {
        for (Field field : Bike.class.getDeclaredFields()) {
            if (!field.isSynthetic()) {
                assertTrue(Modifier.isPrivate(field.getModifiers()), field.getName() + " must be private");
            }
        }
    }

    @Test
    void idAndModelAreImmutable() throws NoSuchFieldException {
        assertTrue(Modifier.isFinal(Bike.class.getDeclaredField("bikeId").getModifiers()), "bikeId must be final");
        assertTrue(Modifier.isFinal(Bike.class.getDeclaredField("model").getModifiers()), "model must be final");
    }

    @Test
    void bikeHasNoSetterForId() {
        for (var method : Bike.class.getDeclaredMethods()) {
            assertNotEquals("setBikeId", method.getName(), "there must be no setter for bikeId");
        }
    }

    // --- construction ---

    @Test
    void newBikeStartsAvailableWithZeroKm() {
        assertEquals("CB-1", bike.getBikeId());
        assertEquals("Trek Verve", bike.getModel());
        assertEquals("Maboneng", bike.getStation());
        assertFalse(bike.isHired());
        assertEquals(0.0, bike.getOdometerKm(), 0.001);
    }

    @Test
    void blankOrNullIdIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new CityBike(" ", "m", "s", 3));
        assertThrows(IllegalArgumentException.class, () -> new CityBike(null, "m", "s", 3));
    }

    // --- moveToStation ---

    @Test
    void bikeCanBeMovedWhenAvailable() {
        bike.moveToStation("Melville");
        assertEquals("Melville", bike.getStation());
    }

    @Test
    void movingToBlankStationIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> bike.moveToStation(""));
        assertEquals("Maboneng", bike.getStation());
    }

    @Test
    void hiredBikeCannotBeMoved() {
        bike.checkOut();
        assertThrows(IllegalStateException.class, () -> bike.moveToStation("Melville"));
        assertEquals("Maboneng", bike.getStation());
    }

    // --- checkOut / checkIn ---

    @Test
    void checkOutMarksBikeAsHired() {
        bike.checkOut();
        assertTrue(bike.isHired());
    }

    @Test
    void cannotCheckOutTwice() {
        bike.checkOut();
        assertThrows(IllegalStateException.class, () -> bike.checkOut());
    }

    @Test
    void checkInAddsDistanceAndReleasesBike() {
        bike.checkOut();
        bike.checkIn(12.5);
        assertFalse(bike.isHired());
        assertEquals(12.5, bike.getOdometerKm(), 0.001);
        bike.checkOut();
        bike.checkIn(7.5);
        assertEquals(20.0, bike.getOdometerKm(), 0.001);
    }

    @Test
    void cannotCheckInABikeThatIsNotHired() {
        assertThrows(IllegalStateException.class, () -> bike.checkIn(5));
        assertEquals(0.0, bike.getOdometerKm(), 0.001);
    }

    @Test
    void negativeDistanceIsRejectedAndBikeStaysHired() {
        bike.checkOut();
        assertThrows(IllegalArgumentException.class, () -> bike.checkIn(-1));
        assertTrue(bike.isHired());
        assertEquals(0.0, bike.getOdometerKm(), 0.001);
    }

    @Test
    void toStringShowsTypeIdModelAndStation() {
        String text = bike.toString();
        assertTrue(text.contains("City"), text);
        assertTrue(text.contains("CB-1"), text);
        assertTrue(text.contains("Trek Verve"), text);
        assertTrue(text.contains("Maboneng"), text);
    }
}
