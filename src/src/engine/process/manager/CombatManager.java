package engine.process.manager;

import config.GameConfiguration;
import engine.data.item.Item;
import engine.data.item.LootItem;
import engine.map.Block;
import engine.map.Map;
import engine.mobile.entity.Boss;
import engine.mobile.entity.Enemy;
import engine.mobile.entity.Hero;
import engine.mobile.npc.NPC;
import engine.mobile.object.Chest;
import engine.mobile.object.Projectile;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;

public class CombatManager implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerUtility.getLogger(CombatManager.class, "html");

    private boolean bossWasHitThisFrame = false;

    public void moveSpells(MobileElementManager manager) {
        ArrayList<Projectile> outOfBoundProjectiles = new ArrayList<>();
        Map map = manager.getMap();

        for (Projectile projectile : manager.getSpells()) {
            Block pos = projectile.getPosition();
            Block newPos = null;
            switch (projectile.getDirection()) {
                case "UP": if (pos.getLine() > 0) newPos = map.getBlock(pos.getLine() - 1, pos.getColumn()); break;
                case "DOWN": if (pos.getLine() < GameConfiguration.LINE_COUNT - 1) newPos = map.getBlock(pos.getLine() + 1, pos.getColumn()); break;
                case "LEFT": if (pos.getColumn() > 0) newPos = map.getBlock(pos.getLine(), pos.getColumn() - 1); break;
                case "RIGHT": if (pos.getColumn() < GameConfiguration.COLUMN_COUNT - 1) newPos = map.getBlock(pos.getLine(), pos.getColumn() + 1); break;
            }
            if (newPos != null && !newPos.getCollision()) {
                projectile.setPosition(newPos);
            } else {
                outOfBoundProjectiles.add(projectile);
            }
        }
        manager.getSpells().removeAll(outOfBoundProjectiles);
    }

    public void spellImpact(MobileElementManager manager) {
        ArrayList<Projectile> eliminatedProjectiles = new ArrayList<>();
        int collisionDistance = GameConfiguration.BLOCK_SIZE / 2;

        for (Projectile projectile : manager.getSpells()) {
            boolean hasHit = false;

            if (projectile.isEnemyProjectile()) {
                Hero hero = manager.getHero();
                float diffX = Math.abs(hero.getX() - projectile.getX());
                float diffY = Math.abs(hero.getY() - projectile.getY());

                if (diffX < collisionDistance && diffY < collisionDistance) {
                    hero.getStats().setHp(hero.getStats().getHp() - projectile.getDamage());
                    if (projectile.getEffect() != null) hero.addEffect(projectile.getEffect());
                    eliminatedProjectiles.add(projectile);
                    hasHit = true;
                }
            }
            else {
                for (Enemy enemy : manager.getEnemies()) {
                    if (enemy.isDead()) continue;
                    float diffX = Math.abs(enemy.getX() - projectile.getX());
                    float diffY = Math.abs(enemy.getY() - projectile.getY());
                    float effectiveRange = collisionDistance * enemy.getHitboxSize();

                    if (diffX < effectiveRange && diffY < effectiveRange) {
                        enemy.getStats().setHp(enemy.getStats().getHp() - projectile.getDamage());
                        if (enemy.getHitboxSize() > 1) bossWasHitThisFrame = true;
                        if (projectile.getEffect() != null) enemy.addEffect(projectile.getEffect());
                        eliminatedProjectiles.add(projectile);
                        hasHit = true;
                        break;
                    }
                }

                if (!hasHit) {
                    for (NPC npc : manager.getNpcs()) {
                        float diffX = Math.abs(npc.getX() - projectile.getX());
                        float diffY = Math.abs(npc.getY() - projectile.getY());
                        if (diffX < collisionDistance && diffY < collisionDistance) {
                            eliminatedProjectiles.add(projectile);
                            hasHit = true; break;
                        }
                    }
                    if (!hasHit) {
                        for (Chest chest : manager.getChests()) {
                            float diffX = Math.abs(chest.getX() - projectile.getX());
                            float diffY = Math.abs(chest.getY() - projectile.getY());
                            if (diffX < collisionDistance && diffY < collisionDistance) {
                                eliminatedProjectiles.add(projectile); break;
                            }
                        }
                    }
                }
            }
        }
        manager.getSpells().removeAll(eliminatedProjectiles);
    }

    public void updateEffects(MobileElementManager manager) {
        ArrayList<Enemy> deadEnemies = new ArrayList<>();
        Hero hero = manager.getHero();

        for (Enemy enemy : manager.getEnemies()) {
            enemy.updateEffects();
            if (enemy.isDead()) {
                if (enemy instanceof Boss) {
                    manager.getQuestManager().markBossDefeated(manager.getMap().getBiomeType());
                    manager.addMessage("BOSS VAINCU !", "LEVELUP");

                    if (enemy.getName().contains("Garmadon")) {
                        manager.getQuestManager().markBossDefeated("HELIOS_BOSS");
                    }
                }

                Item loot = dropLoot(enemy);
                if (loot != null) {
                    hero.getInventory().addItem(loot);
                    log.info("Loot obtenu : " + loot.getName());
                }

                int oldLevel = hero.getLevel().getCurrentLevel();
                hero.getLevel().addXp(enemy.getExpReward());
                manager.addMessage("+" + enemy.getExpReward() + " XP", "XP");
                if (hero.getLevel().getCurrentLevel() > oldLevel) {
                    manager.addMessage("LEVEL UP ! (Niv." + hero.getLevel().getCurrentLevel() + ")", "LEVELUP");
                }

                ArrayList<String> questNotes = manager.getQuestManager().notifyEnemyKilled(enemy.getName());
                for (String note : questNotes) manager.addMessage(note, "QUEST");

                deadEnemies.add(enemy);
            }
        }
        manager.getEnemies().removeAll(deadEnemies);
    }

    private Item dropLoot(Enemy enemy) {
        Random rand = new Random();
        int chance = rand.nextInt(100);

        if (enemy.getName().equals("Slime") && chance < 70) return new LootItem("Boule de slime", 4);
        else if (enemy.getName().equals("Bete") && chance < 50) return new LootItem("Fourrure", 10);
        else if (enemy.getName().equals("Garvon") && chance < 30) return new LootItem("Fragment d'écaille", 22);
        else if (enemy.getName().equals("Skullos") && chance < 10) return new LootItem("Eclat d'os", 35);
        return null;
    }

    public boolean wasBossHitThisFrame() { return bossWasHitThisFrame; }
    public void setBossWasHitThisFrame(boolean hit) { this.bossWasHitThisFrame = hit; }
}