package za.co.wethinkcode.pedalpoint.fleet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChargeableTest {

    /** A hand-made implementation: proves the default method works for any implementer. */
    private static class StubBattery implements Chargeable {
        private int level;
        StubBattery(int level) { this.level = level; }
        public int getBatteryPercent() { return level; }
        public void chargeTo(int percent) { level = percent; }
    }

    @Test
    void needsChargeBelowThreshold() {
        assertTrue(new StubBattery(19).needsCharge());
        assertTrue(new StubBattery(0).needsCharge());
    }

    @Test
    void doesNotNeedChargeAtOrAboveThreshold() {
        assertFalse(new StubBattery(20).needsCharge());
        assertFalse(new StubBattery(100).needsCharge());
    }

    @Test
    void eBikeInheritsTheDefaultMethod() {
        Object ebike = new EBike("EB-9", "m", "s", 0.4);
        Chargeable c = (Chargeable) ebike;
        c.chargeTo(10);
        assertTrue(c.needsCharge());
        c.chargeTo(60);
        assertFalse(c.needsCharge());
    }
}
