package engine.data.item;

import engine.data.core.Stats;
import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class HealthPotion extends Item implements Serializable {
    private static final long serialVersionUID = 1L;
    private int healAmount;

    private static final Logger log = LoggerUtility.getLogger(HealthPotion.class,"html");

    public HealthPotion(String name, int price, int healAmount) {
        super(name, price);
        this.healAmount = healAmount;
    }

    @Override
    public void use(Hero hero) {
        Stats stats = hero.getStats();
        int currentHp = stats.getHp();
        int maxHp = stats.getMaxHp();

        if (currentHp < maxHp) {
            int newHp = Math.min(maxHp, currentHp + healAmount);
            stats.setHp(newHp);
            log.info("Vous buvez [" + getName() + "] et récupérez " + healAmount + " PV !");
        } else {
            log.warn("Vos PV sont déjà au maximum !");
        }
    }
}
