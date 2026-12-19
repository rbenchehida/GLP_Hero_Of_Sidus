package engine.mobile.object;

import engine.data.effect.StatusEffect;
import engine.map.Block;
import engine.mobile.entity.MobileElement;

public class Projectile extends MobileElement {
    private int damage;
    private String direction;
    private StatusEffect effect;
    private boolean isEnemyProjectile; // Ajout du flag

    public Projectile(Block position, String direction, int damage, StatusEffect effect, boolean isEnemyProjectile){
        super(position);
        this.direction = direction;
        this.damage = damage;
        this.effect = effect;
        this.isEnemyProjectile = isEnemyProjectile;
    }

    public StatusEffect getEffect(){ return effect; }
    public int getDamage() { return damage; }
    public String getDirection() { return direction; }
    public boolean isEnemyProjectile() { return isEnemyProjectile; }
}