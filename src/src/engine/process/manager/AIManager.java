package engine.process.manager;

import config.GameConfiguration;
import engine.data.effect.StatusEffect;
import engine.data.spell.FireSpell;
import engine.data.spell.Spell;
import engine.map.Block;
import engine.mobile.entity.Boss;
import engine.mobile.entity.Enemy;
import engine.mobile.object.Projectile;
import engine.process.factory.EnemyFactory;
import java.util.Random;

public class AIManager {

    private MobileElementManager manager;
    private Random random;

    public AIManager(MobileElementManager manager) {
        this.manager = manager;
        this.random = new Random();
    }

    public void generateEnemies() {
        String currentBiome = manager.getMap().getBiomeType();

        if ("PEACEFUL".equals(currentBiome)) return;

        if (!isBossZone(currentBiome)) {
            if (manager.getEnemies().size() < 4 && random.nextInt(100) < 15) {
                Block position = pickSpawnPosition();
                if (position == null) return;

                Enemy newEnemy = null;
                switch (currentBiome) {
                    case "SLIME_ZONE": newEnemy = EnemyFactory.createSlime(position); break;
                    case "BEAST_ZONE": newEnemy = EnemyFactory.createBeast(position); break;
                    case "REPTILE_ZONE": newEnemy = EnemyFactory.createReptile(position); break;
                    case "SKULL_ZONE": newEnemy = EnemyFactory.createSkull(position); break;
                }
                if (newEnemy != null) manager.getEnemies().add(newEnemy);
            }
            return;
        }

        // SALLE DE BOSS
        if (!manager.getEnemies().isEmpty()) return;
        if (manager.getQuestManager().isBossDefeated(currentBiome)) return;

        int centerLine = GameConfiguration.LINE_COUNT / 2;
        int centerCol  = GameConfiguration.COLUMN_COUNT / 2;
        Block bossPos  = manager.getMap().getBlock(centerLine, centerCol);

        Boss boss = null;
        switch (currentBiome) {
            case "WISHWOOD_BOSS": boss = EnemyFactory.createGiantSlimeBoss(bossPos);    break;
            case "HELIOS_BOSS": boss = EnemyFactory.createGarmadonBoss(bossPos); break;
        }
        if (boss != null) manager.getEnemies().add(boss);
    }

    private Block pickSpawnPosition() {
        int maxTries = 50;

        int marginLine = 4;
        int marginCol = 6;

        Block hPos = manager.getHero().getPosition();

        for (int attempt = 0; attempt < maxTries; attempt++) {
            int line = marginLine + random.nextInt(GameConfiguration.LINE_COUNT - (marginLine * 2));
            int col = marginCol + random.nextInt(GameConfiguration.COLUMN_COUNT - (marginCol * 2));

            Block pos = manager.getMap().getBlock(line, col);
            int distHero = Math.abs(hPos.getLine() - line) + Math.abs(hPos.getColumn() - col);

            if (!pos.getCollision() && !manager.isOccupied(pos, null) && distHero > 5) {
                return pos;
            }
        }
        return null;
    }

    private boolean isBossZone(String biome) {
        return "WISHWOOD_BOSS".equals(biome)
                || "HELIOS_BOSS".equals(biome);
    }

    public void moveEnemies() {
        Random random = new Random();
        Block hPos = manager.getHero().getPosition();

        for (Enemy enemy : manager.getEnemies()) {

            // Si l'ennemi est gelé, il passe son tour
            if (enemy.isFrozen()) continue;

            Block ePos = enemy.getPosition();
            int lineDiff = Math.abs(hPos.getLine()   - ePos.getLine());
            int colDiff = Math.abs(hPos.getColumn() - ePos.getColumn());
            boolean hasAttacked = false;

            // CORPS-À-CORPS
            int meleeRange = (enemy instanceof Boss) ? ((Boss) enemy).getHitboxSize() : 1;
            boolean inMeleeRange = (lineDiff <= meleeRange && colDiff == 0 && lineDiff > 0)
                    || (colDiff <= meleeRange && lineDiff == 0 && colDiff > 0)
                    || (lineDiff <= meleeRange && colDiff <= meleeRange && lineDiff + colDiff <= meleeRange);
            if (inMeleeRange) {
                hasAttacked = true;
                if (manager.getHero().getInvincibilityTimer() == 0) {
                    int damage = Math.max(1, enemy.getStats().getAttack() - manager.getHero().getStats().getDefense());
                    manager.getHero().getStats().setHp(manager.getHero().getStats().getHp() - damage);
                    manager.addMessage("Dégâts subis: -" + damage + " PV", "DAMAGE");
                    SoundManager.getInstance().playSFX(6);

                    if (manager.getHero().isDead()) manager.setCurrentState(GameConfiguration.GAMEOVER_STATE);
                    manager.getHero().setInvincibilityTimer(30);
                }
            }
            // ATTAQUE MAGIQUE
            else if (!enemy.getSpells().getKnownSpells().isEmpty()) {
                if (random.nextInt(100) < 25) {
                    Spell spell = enemy.getSpells().getKnownSpells().get(0);
                    String dir = (lineDiff > colDiff)
                            ? ((hPos.getLine()   > ePos.getLine())   ? "DOWN" : "UP")
                            : ((hPos.getColumn() > ePos.getColumn()) ? "RIGHT" : "LEFT");
                    StatusEffect effect = (spell instanceof FireSpell) ? ((FireSpell) spell).createBurnEffect() : null;
                    // TRUE : C'est un ennemi qui tire
                    manager.addSpell(new Projectile(ePos, dir, spell.getDamage(), effect, true));
                    hasAttacked = true;
                }
            }
            // DÉPLACEMENT
            if (!hasAttacked) {
                if (lineDiff <= 5 && colDiff <= 5) {
                    if (lineDiff > colDiff) {
                        if (hPos.getLine()   > ePos.getLine()) moveDownEnemy(enemy);
                        else moveUpEnemy(enemy);
                    } else {
                        if (hPos.getColumn() > ePos.getColumn()) moveRightEnemy(enemy);
                        else moveLeftEnemy(enemy);
                    }
                } else {
                    if (random.nextInt(100) < 20) {
                        switch (random.nextInt(4)) {
                            case 0: moveDownEnemy(enemy);  break;
                            case 1: moveUpEnemy(enemy);    break;
                            case 2: moveRightEnemy(enemy); break;
                            case 3: moveLeftEnemy(enemy);  break;
                        }
                    }
                }
            }
        }
    }

    private void moveLeftEnemy(Enemy enemy) {
        if (enemy.getPosition().getColumn() > 0) {
            Block newPos = manager.getMap().getBlock(enemy.getPosition().getLine(), enemy.getPosition().getColumn() - 1);
            if (!manager.isOccupied(newPos, enemy)) enemy.setPosition(newPos);
        }
    }

    private void moveRightEnemy(Enemy enemy) {
        if (enemy.getPosition().getColumn() < GameConfiguration.COLUMN_COUNT - 1) {
            Block newPos = manager.getMap().getBlock(enemy.getPosition().getLine(), enemy.getPosition().getColumn() + 1);
            if (!manager.isOccupied(newPos, enemy)) enemy.setPosition(newPos);
        }
    }

    private void moveUpEnemy(Enemy enemy) {
        if (enemy.getPosition().getLine() > 0) {
            Block newPos = manager.getMap().getBlock(enemy.getPosition().getLine() - 1, enemy.getPosition().getColumn());
            if (!manager.isOccupied(newPos, enemy)) enemy.setPosition(newPos);
        }
    }

    private void moveDownEnemy(Enemy enemy) {
        if (enemy.getPosition().getLine() < GameConfiguration.LINE_COUNT - 1) {
            Block newPos = manager.getMap().getBlock(enemy.getPosition().getLine() + 1, enemy.getPosition().getColumn());
            if (!manager.isOccupied(newPos, enemy)) enemy.setPosition(newPos);
        }
    }
}