package engine.process.manager;

import config.GameConfiguration;
import engine.data.effect.StatusEffect;
import engine.data.spell.FireSpell;
import engine.data.spell.Spell;
import engine.map.Block;
import engine.map.Map;
import engine.mobile.entity.Enemy;
import engine.mobile.entity.Hero;
import engine.mobile.object.Projectile;

import java.io.Serializable;

public class HeroController implements Serializable {
    private static final long serialVersionUID = 1L;

    private int moveDelay = 0;
    private int spellDelay = 0;
    private int attackDelay = 0;

    public void decrementDelays() {
        if (moveDelay > 0) moveDelay--;
        if (spellDelay > 0) spellDelay--;
        if (attackDelay > 0) attackDelay--;
    }

    public void moveLeftHero(MobileElementManager manager) {
        if (moveDelay > 0) return;
        moveDelay = GameConfiguration.HERO_MOVE_DELAY;
        Hero hero = manager.getHero();
        hero.setDirection("LEFT");
        if (hero.getPosition().getColumn() > 0) {
            Block newPosition = manager.getMap().getBlock(hero.getPosition().getLine(), hero.getPosition().getColumn() - 1);
            if (!manager.isOccupied(newPosition, hero)) hero.setPosition(newPosition);
        }
        manager.getMapManager().checkTeleportation(manager);
    }

    public void moveRightHero(MobileElementManager manager) {
        if (moveDelay > 0) return;
        moveDelay = GameConfiguration.HERO_MOVE_DELAY;
        Hero hero = manager.getHero();
        hero.setDirection("RIGHT");
        if (hero.getPosition().getColumn() < GameConfiguration.COLUMN_COUNT - 1) {
            Block newPosition = manager.getMap().getBlock(hero.getPosition().getLine(), hero.getPosition().getColumn() + 1);
            if (!manager.isOccupied(newPosition, hero)) hero.setPosition(newPosition);
        }
        manager.getMapManager().checkTeleportation(manager);
    }

    public void moveUpHero(MobileElementManager manager) {
        if (moveDelay > 0) return;
        moveDelay = GameConfiguration.HERO_MOVE_DELAY;
        Hero hero = manager.getHero();
        hero.setDirection("UP");
        if (hero.getPosition().getLine() > 0) {
            Block newPosition = manager.getMap().getBlock(hero.getPosition().getLine() - 1, hero.getPosition().getColumn());
            if (!manager.isOccupied(newPosition, hero)) hero.setPosition(newPosition);
        }
        manager.getMapManager().checkTeleportation(manager);
    }

    public void moveDownHero(MobileElementManager manager) {
        if (moveDelay > 0) return;
        moveDelay = GameConfiguration.HERO_MOVE_DELAY;
        Hero hero = manager.getHero();
        hero.setDirection("DOWN");
        if (hero.getPosition().getLine() < GameConfiguration.LINE_COUNT - 1) {
            Block newPosition = manager.getMap().getBlock(hero.getPosition().getLine() + 1, hero.getPosition().getColumn());
            if (!manager.isOccupied(newPosition, hero)) hero.setPosition(newPosition);
        }
        manager.getMapManager().checkTeleportation(manager);
    }

    public void heroMeleeAttack(MobileElementManager manager) {
        if (attackDelay > 0) return;
        attackDelay = GameConfiguration.HERO_ATTACK_DELAY;
        Hero hero = manager.getHero();
        hero.startAttack();
        Block targetPos = getTargetBlockInFrontOfHero(manager);

        if (targetPos != null) {
            Enemy targetEnemy = null;
            for (Enemy enemy : manager.getEnemies()) {
                int size = enemy.getHitboxSize();
                int eLine = enemy.getPosition().getLine();
                int eCol = enemy.getPosition().getColumn();

                if (targetPos.getLine() >= eLine && targetPos.getLine() < eLine + size &&
                        targetPos.getColumn() >= eCol && targetPos.getColumn() < eCol + size) {
                    targetEnemy = enemy;
                    break;
                }
            }

            if (targetEnemy != null) {
                int damage = Math.max(1, hero.getStats().getAttack() - targetEnemy.getStats().getDefense());
                targetEnemy.getStats().setHp(targetEnemy.getStats().getHp() - damage);
                manager.addMessage("-" + damage + " PV", "DAMAGE");
                manager.getSoundManager().playSFX(4); // Impact sound
                if (targetEnemy.getHitboxSize() > 1) manager.getCombatManager().setBossWasHitThisFrame(true);
            }
        }
    }

    public void heroCastSpell(MobileElementManager manager, int spellIndex) {
        Hero hero = manager.getHero();
        if (hero.getSpells().getKnownSpells().size() <= spellIndex || spellDelay > 0) return;

        Spell spellToCast = hero.getSpells().getKnownSpells().get(spellIndex);
        boolean isCastSuccessful = hero.getSpells().castSpell(hero, spellToCast);

        if (isCastSuccessful && spellToCast.isProjectile()) {
            spellDelay = GameConfiguration.HERO_SPELL_DELAY;
            StatusEffect effect = (spellToCast instanceof FireSpell) ? ((FireSpell) spellToCast).createBurnEffect() : null;
            Projectile projectile = new Projectile(hero.getPosition(), hero.getDirection(), spellToCast.getDamage(), effect, false);
            manager.addSpell(projectile);
        }
    }

    public Block getTargetBlockInFrontOfHero(MobileElementManager manager) {
        Hero hero = manager.getHero();
        Map map = manager.getMap();
        Block heroPos = hero.getPosition();
        String heroDirection = hero.getDirection();
        if (heroDirection == null) return null;

        switch (heroDirection) {
            case "UP": if (heroPos.getLine() > 0) return map.getBlock(heroPos.getLine() - 1, heroPos.getColumn()); break;
            case "DOWN": if (heroPos.getLine() < GameConfiguration.LINE_COUNT - 1) return map.getBlock(heroPos.getLine() + 1, heroPos.getColumn()); break;
            case "LEFT": if (heroPos.getColumn() > 0) return map.getBlock(heroPos.getLine(), heroPos.getColumn() - 1); break;
            case "RIGHT": if (heroPos.getColumn() < GameConfiguration.COLUMN_COUNT - 1) return map.getBlock(heroPos.getLine(), heroPos.getColumn() + 1); break;
        }
        return null;
    }
}