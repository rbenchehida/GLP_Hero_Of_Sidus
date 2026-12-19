package engine.data.item;

import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class Armor extends Item implements Serializable {
    private static final long serialVersionUID = 1L;
    private int defenseBonus;

    private static final Logger log = LoggerUtility.getLogger(Armor.class,"html");

    public Armor(String name, int price, int defenseBonus) {
        super(name, price);
        this.defenseBonus = defenseBonus;
    }

    public int getDefenseBonus() {
        return defenseBonus;
    }

    @Override
    public void use(Hero hero) {
        hero.getEquipment().equipArmor(this, hero);
        log.info("Vous avez équipé l'armure : [" + getName() + "] (+ " + defenseBonus + " Défense)");
    }
}
