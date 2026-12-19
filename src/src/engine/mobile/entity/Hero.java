package engine.mobile.entity;

import engine.data.core.Equipment;
import engine.data.core.Inventory;
import engine.data.core.Level;
import engine.data.core.Stats;
import engine.data.effect.StatusEffect;
import engine.data.spell.Spells;
import engine.map.*;

import java.util.ArrayList;

public class Hero extends MobileElement {
    private static final long serialVersionUID = 1L;
    private String name;
    private int money;
    private Stats stats;
    private Level level;
    private Inventory inventory;
    private Equipment equipment;
    private Spells spells;
    private ArrayList<StatusEffect> activeEffects;
    private int savedWorldRow = 0;
    private int savedWorldCol = 0;
    private boolean isAttacking = false;
    private int attackFrame = 0;
    private int healAnimTimer = 0;


    public Hero(Block position, String name){
        super(position);

        this.name = name;
        this.money = 0;

        this.stats = new Stats(105, 105, 0, 0, 10, 2);
        this.level = new Level(this.stats);
        this.inventory = new Inventory();
        this.equipment = new Equipment();
        this.spells = new Spells();
        this.activeEffects = new ArrayList<>();
    }

    public void addGold(int amount) {
        if (amount > 0) {
            this.money += amount;
        }
    }

    public boolean removeGold(int amount) {
        if (this.money >= amount) {
            this.money -= amount;
            return true;
        }
        return false;
    }

    public void addEffect(StatusEffect effect) {
        activeEffects.add(effect);
        effect.onApply(stats);
    }

    public void updateEffects() {
        ArrayList<StatusEffect> finishedEffects = new ArrayList<>();
        for (StatusEffect effect : activeEffects) {
            effect.tick(stats);
            if (effect.isFinished()) {
                finishedEffects.add(effect);
            }
        }
        activeEffects.removeAll(finishedEffects);

        // Décrémentation du timer d'animation de soin
        if (healAnimTimer > 0) {
            healAnimTimer--;
        }
    }

    public void triggerHealAnim() {
        this.healAnimTimer = 30; // Durée de l'animation en ticks
    }

    public int getHealAnimTimer() {
        return healAnimTimer;
    }

    public boolean hasShieldEffect() {
        for (StatusEffect effect : activeEffects) {
            if (effect instanceof engine.data.effect.ShieldEffect) {
                return true;
            }
        }
        return false;
    }

    public void startAttack() {
        this.isAttacking = true;
        this.attackFrame = 0;
    }

    public boolean isAttacking() {
        return isAttacking;
    }

    public void stopAttack() {
        this.isAttacking = false;
    }

    public int getAttackFrame() {
        return attackFrame;
    }

    public void incrementAttackFrame() {
        this.attackFrame++;
    }

    public String getName() {
        return name;
    }

    public boolean isDead(){
        return (stats.getHp() <= 0);
    }

    public int getMoney() {
        return money;
    }

    public Stats getStats() {
        return stats;
    }

    public Level getLevel() {
        return level;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public Spells getSpells() {
        return spells;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStats(Stats stats) {
        this.stats = stats;
    }

    public int getSavedWorldRow() { return savedWorldRow; }
    public void setSavedWorldRow(int savedWorldRow) { this.savedWorldRow = savedWorldRow; }
    public int getSavedWorldCol() { return savedWorldCol; }
    public void setSavedWorldCol(int savedWorldCol) { this.savedWorldCol = savedWorldCol; }
}