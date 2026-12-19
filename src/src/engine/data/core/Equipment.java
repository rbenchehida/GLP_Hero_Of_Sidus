package engine.data.core;

import engine.data.item.Armor;
import engine.data.item.Weapon;
import engine.mobile.entity.Hero;
import engine.process.factory.ItemFactory;

import java.io.Serializable;

public class Equipment implements Serializable {
    private static final long serialVersionUID = 1L;
    private Weapon currentWeapon;
    private Armor currentArmor;

    public Equipment() {
        this.currentWeapon = ItemFactory.createWeapon("Épée Rouillée");
        this.currentArmor = null;
    }

    public void equipWeapon(Weapon newWeapon, Hero hero) {
        Stats stats = hero.getStats();

        if (currentWeapon != null) {
            stats.setAttack(stats.getAttack() - currentWeapon.getAttackBonus());
        }
        currentWeapon = newWeapon;
        stats.setAttack(stats.getAttack() + newWeapon.getAttackBonus());
    }

    public void equipArmor(Armor newArmor, Hero hero){
        Stats stats = hero.getStats();

        if(currentArmor != null){
            stats.setDefense(stats.getDefense() - currentArmor.getDefenseBonus());
        }
        currentArmor = newArmor;
        stats.setDefense(stats.getDefense() + newArmor.getDefenseBonus());
    }

    public Weapon getCurrentWeapon() {
        return currentWeapon;
    }

    public Armor getCurrentArmor() {
        return currentArmor;
    }
}
