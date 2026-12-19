package engine.data.item;

import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class Weapon extends Item implements Serializable {
    private static final long serialVersionUID = 1L;
    private int attackBonus;

    private static final Logger log = LoggerUtility.getLogger(Weapon.class,"html");

    public Weapon(String name, int price, int attackBonus) {
        super(name, price);
        this.attackBonus = attackBonus;
    }

    public int getAttackBonus() {
        return attackBonus;
    }

    @Override
    public void use(Hero hero) {
        hero.getEquipment().equipWeapon(this, hero);
        log.info("Vous avez équipé l'arme : [" + getName() + "] (+ " + attackBonus + " Attaque)");
    }
}
