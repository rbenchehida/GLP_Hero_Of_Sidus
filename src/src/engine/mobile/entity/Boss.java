package engine.mobile.entity;

import engine.data.core.Stats;
import engine.map.Block;
/**
 * Boss — ennemi à grande hitbox.
 * Hérite d'Enemy et surcharge getHitboxSize() pour couvrir plusieurs cases.
 */
public class Boss extends Enemy {
    private static final long serialVersionUID = 1L;

    private int hitboxSize;

    public Boss(Block position, String name, Stats stats, int expReward, int hitboxSize) {
        super(position, name, stats, expReward);
        this.hitboxSize = hitboxSize;
    }

    /** Taille de la hitbox en cases. Ex: 4 = le boss occupe 4x4 cases. */
    public int getHitboxSize() {
        return hitboxSize;
    }
}