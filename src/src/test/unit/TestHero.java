package test.unit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import engine.mobile.entity.Hero;
import engine.map.Block;

public class TestHero {

    private Hero hero;

    @Before
    public void setUp() {
        Block block = new Block(0, 0);
        hero = new Hero(block, "Rayan");
    }

    @Test
    public void testHeroCreation() {
        assertNotNull(hero);
        assertEquals("Rayan", hero.getName());
    }

    @Test
    public void testHeroStats() {
        assertEquals(105, hero.getStats().getHp());
    }

    @Test
    public void testHeroTakeDamage() {
        hero.getStats().setHp(100);
        hero.getStats().setHp(hero.getStats().getHp() - 30);
        assertEquals(70, hero.getStats().getHp());
    }

    @Test
    public void testHeroDeath() {
        hero.getStats().setHp(0);
        assertTrue(hero.isDead());
    }
}
