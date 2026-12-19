package test.unit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Before;
import org.junit.Test;

import engine.mobile.entity.Enemy;
import engine.data.core.Stats;
import engine.map.Block;

public class TestEnemy {

    private Enemy enemy;

    @Before
    public void setUp() {
        Block position = new Block(0, 0);
        Stats stats = new Stats(80, 80, 40, 40, 15, 5);

        enemy = new Enemy(position, "Slime", stats, 50);
    }

    @Test
    public void testEnemyCreation() {
        assertNotNull(enemy);
        assertEquals("Slime", enemy.getName());
    }

    @Test
    public void testEnemyHp() {
        assertEquals(80, enemy.getStats().getHp());
    }

    @Test
    public void testEnemyDamage() {
        enemy.getStats().setHp(50);
        enemy.getStats().setHp(enemy.getStats().getHp() - 20);
        assertEquals(30, enemy.getStats().getHp());
    }

    @Test
    public void testEnemyDeath() {
        enemy.getStats().setHp(0);
        assertEquals(0, enemy.getStats().getHp());
    }
}