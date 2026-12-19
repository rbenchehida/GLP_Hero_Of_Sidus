package engine.mobile.npc;

import engine.map.Block;
import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.util.ArrayList;

public class Inkeeper extends NPC {

    private int cost;

    private static final Logger log = LoggerUtility.getLogger(Inkeeper.class,"html");

    public Inkeeper(Block position, String name, ArrayList<String> dialogues, int cost) {
        super(position, name, dialogues);
        this.cost = cost;
    }


    public void interact(Hero hero) {
        speak();

        if (hero.getMoney() >= cost) {
            hero.removeGold(cost);
            hero.getStats().setHp(hero.getStats().getMaxHp());

            int manaToRestore = (int) (hero.getStats().getMaxMp() * 0.25);
            int currentMp = hero.getStats().getMp();
            int newMp = Math.min(hero.getStats().getMaxMp(), currentMp + manaToRestore);
            hero.getStats().setMp(newMp);

            log.info("Tu t'es bien reposé ! HP max, mais tes MP n'ont récupéré que de 25%.");
        } else {
            log.warn("Tu n'as pas assez d'or pour payer la chambre ! (Prix: " + cost + ")");
        }
    }
}