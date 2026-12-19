package engine.data.spell;

import engine.mobile.entity.Hero;

import java.io.Serializable;

public abstract class Spell implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int manaCost;
    private int damage;
    private boolean isProjectile;

    public Spell(String name, int manaCost, int damage, boolean isProjectile){
        this.name = name;
        this.manaCost = manaCost;
        this.damage = damage;
        this.isProjectile = isProjectile;
    }

    public abstract void cast(Hero caster);

    public boolean isProjectile(){
        return isProjectile;
    }

    public int getManaCost() {
        return manaCost;
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }
}
