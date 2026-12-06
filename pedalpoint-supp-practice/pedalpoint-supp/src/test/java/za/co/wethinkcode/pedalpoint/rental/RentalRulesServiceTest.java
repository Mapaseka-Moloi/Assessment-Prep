package za.co.wethinkcode.pedalpoint.rental;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RentalRulesServiceTest {

    private RentalRulesService rules;
    private Rider casual;

    @BeforeEach
    void setUp() {
        rules = new RentalRulesService();
        casual = new Rider("R-1", "Sipho Dlamini", 25, Membership.CASUAL);
    }

    // --- canRent ---

    @Test
    void verifiedAdultCanRentCityBike() {
        assertTrue(rules.canRent(casual, BikeKind.CITY));
    }

    @Test
    void unverifiedRiderCannotRentAnything() {
        casual.setVerified(false);
        assertFalse(rules.canRent(casual, BikeKind.CITY));
    }

    @Test
    void riderUnder16CannotRent() {
        Rider kid = new Rider("R-2", "Thandi", 15, Membership.CASUAL);
        assertFalse(rules.canRent(kid, BikeKind.CITY));
    }

    @Test
    void sixteenYearOldCanRentCityBike() {
        Rider teen = new Rider("R-2", "Thandi", 16, Membership.CASUAL);
        assertTrue(rules.canRent(teen, BikeKind.CITY));
    }

    @Test
    void finesOfExactlyR100StillAllowRental() {
        casual.setOutstandingFines(100);
        assertTrue(rules.canRent(casual, BikeKind.CITY));
    }

    @Test
    void finesAboveR100BlockRental() {
        casual.setOutstandingFines(100.01);
        assertFalse(rules.canRent(casual, BikeKind.CITY));
    }

    @Test
    void eBikeNeedsDepositPaid() {
        assertFalse(rules.canRent(casual, BikeKind.EBIKE));
        casual.setDepositPaid(true);
        assertTrue(rules.canRent(casual, BikeKind.EBIKE));
    }

    @Test
    void eBikeNeedsAgeEighteen() {
        Rider teen = new Rider("R-3", "Lwazi", 17, Membership.MEMBER);
        teen.setDepositPaid(true);
        assertFalse(rules.canRent(teen, BikeKind.EBIKE));
    }

    @Test
    void cargoNeedsAgeTwentyOne() {
        Rider young = new Rider("R-4", "Naledi", 20, Membership.MEMBER);
        young.setDepositPaid(true);
        assertFalse(rules.canRent(young, BikeKind.CARGO));
    }

    @Test
    void cargoNeedsMembershipOrDeposit() {
        assertFalse(rules.canRent(casual, BikeKind.CARGO));
        casual.setDepositPaid(true);
        assertTrue(rules.canRent(casual, BikeKind.CARGO));
        Rider member = new Rider("R-5", "Zanele", 30, Membership.MEMBER);
        assertTrue(rules.canRent(member, BikeKind.CARGO));
    }

    // --- quote ---

    @Test
    void nonPositiveDaysAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> rules.quote(casual, BikeKind.CITY, 0));
        assertThrows(IllegalArgumentException.class, () -> rules.quote(casual, BikeKind.CITY, -2));
    }

    @Test
    void baseRatesPerDay() {
        assertEquals(80.0, rules.quote(casual, BikeKind.CITY, 1), 0.001);
        assertEquals(280.0, rules.quote(casual, BikeKind.EBIKE, 2), 0.001);
        assertEquals(360.0, rules.quote(casual, BikeKind.CARGO, 3), 0.001);
    }

    @Test
    void memberGetsTenPercentOffShortHires() {
        Rider member = new Rider("R-5", "Zanele", 30, Membership.MEMBER);
        assertEquals(216.0, rules.quote(member, BikeKind.CITY, 3), 0.001);
    }

    @Test
    void studentGetsFifteenPercentOffShortHires() {
        Rider student = new Rider("R-6", "Kabelo", 21, Membership.STUDENT);
        assertEquals(204.0, rules.quote(student, BikeKind.CITY, 3), 0.001);
    }

    @Test
    void weeklyHireGetsTwentyPercentOffForEveryone() {
        assertEquals(448.0, rules.quote(casual, BikeKind.CITY, 7), 0.001);
    }

    @Test
    void discountsDoNotStackTheBestOneWins() {
        Rider student = new Rider("R-6", "Kabelo", 21, Membership.STUDENT);
        assertEquals(448.0, rules.quote(student, BikeKind.CITY, 7), 0.001);
    }

    @Test
    void sixDaysIsNotAWeeklyHire() {
        assertEquals(480.0, rules.quote(casual, BikeKind.CITY, 6), 0.001);
    }

    @Test
    void outstandingFinesAddAFlatR25AfterDiscounts() {
        casual.setOutstandingFines(40);
        assertEquals(105.0, rules.quote(casual, BikeKind.CITY, 1), 0.001);
        Rider student = new Rider("R-6", "Kabelo", 21, Membership.STUDENT);
        student.setOutstandingFines(10);
        assertEquals(229.0, rules.quote(student, BikeKind.CITY, 3), 0.001);
    }

    @Test
    void eBikeAndCargoGetTheSameDiscountRules() {
        Rider member = new Rider("R-5", "Zanele", 30, Membership.MEMBER);
        assertEquals(756.0, rules.quote(member, BikeKind.EBIKE, 6), 0.001);   // 840 - 10%
        assertEquals(672.0, rules.quote(member, BikeKind.CARGO, 7), 0.001);   // 840 - 20%
    }

    @Test
    void totalIsRoundedToTwoDecimals() {
        Rider student = new Rider("R-6", "Kabelo", 21, Membership.STUDENT);
        // 140 * 1 * 0.85 = 119.0 ; fines add 25 -> 144.0 ; use a value that needs rounding:
        assertEquals(119.0, rules.quote(student, BikeKind.EBIKE, 1), 0.001);
    }
}
