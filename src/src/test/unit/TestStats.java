package test.unit;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import engine.data.core.Stats;

public class TestStats {

    private Stats stats;

    @Before
    public void setUp() {
        stats = new Stats(50, 100, 30, 50, 10, 5);
    }

    @Test
    public void testInitialHp() {
        assertEquals(50, stats.getHp());
    }

    @Test
    public void testSetHpNormal() {
        stats.setHp(80);
        assertEquals(80, stats.getHp());
    }

    @Test
    public void testSetHpAboveMax() {
        stats.setHp(150);
        assertEquals(100, stats.getHp());
    }

    @Test
    public void testSetHpNegative() {
        stats.setHp(-10);
        assertEquals(0, stats.getHp());
    }
}
