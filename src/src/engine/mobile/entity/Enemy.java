package engine.mobile.entity;

import engine.data.spell.Spells;
import engine.data.core.Stats;
import engine.data.effect.StatusEffect;
import engine.map.Block;

import java.util.ArrayList;

/**
 * Représente un ennemi du jeu (modèle de données).
 * Contient les statistiques, les effets de statut et les sorts.
 */
public class Enemy extends MobileElement {
    private String name;
    private Stats stats;
    private int expReward;
    private ArrayList<StatusEffect> activeEffects;

    private Spells spells;

    public Enemy(Block position, String name, Stats stats, int expReward) {
        super(position);
        this.name = name;
        this.stats = stats;
        this.expReward = expReward;
        this.activeEffects = new ArrayList<>();

        this.spells = new Spells();
    }

    public void addEffect(StatusEffect effect) {
        activeEffects.add(effect);
        effect.onApply(this.stats);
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
    }

    public boolean isFrozen() {
        for (StatusEffect effect : activeEffects) {
            if (effect instanceof engine.data.effect.FreezeEffect) {
                return true;
            }
        }
        return false;
    }

    public int getHitboxSize() {
        return 1;
    }

    public boolean isDead(){
        return (stats.getHp() <= 0);
    }

    public Spells getSpells() {
        return spells;
    }

    public Stats getStats() {
        return stats;
    }
    public String getName() {
        return name;
    }
    public int getExpReward() {
        return expReward;
    }
}