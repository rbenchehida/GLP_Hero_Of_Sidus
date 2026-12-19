package engine.data.item;

import engine.data.core.Stats;
import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class ManaPotion extends Item implements Serializable {
    private static final long serialVersionUID = 1L;
    private int manaAmount;

    private static final Logger log = LoggerUtility.getLogger(ManaPotion.class,"html");

    public ManaPotion(String name, int price, int manaAmount) {
        super(name, price);
        this.manaAmount = manaAmount;
    }

    @Override
    public void use(Hero hero) {
        Stats stats = hero.getStats();
        int currentMp = stats.getMp();
        int maxMp = stats.getMaxMp();

        if (currentMp < maxMp) {
            int newMp = Math.min(maxMp, currentMp + manaAmount);
            stats.setMp(newMp);
            log.info("✨ Vous buvez [" + getName() + "] et récupérez " + manaAmount + " PM !");
        } else {
            log.warn("Votre Mana est déjà au maximum !");
        }
    }
}
