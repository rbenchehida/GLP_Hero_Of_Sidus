package engine.mobile.npc;

import engine.map.Block;
import engine.mobile.entity.Hero;
import engine.process.manager.SoundManager;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.util.ArrayList;

public class Nurse extends NPC {

    private static final Logger log = LoggerUtility.getLogger(Nurse.class,"html");

    public Nurse(Block position, String name, ArrayList<String> dialogues) {
        super(position, name, dialogues);
    }

    public void interact(Hero hero) {
        speak();
        hero.getStats().setHp(hero.getStats().getMaxHp());
        hero.getStats().setMp(hero.getStats().getMaxMp());
        SoundManager.getInstance().playSFX(1);

        log.info("L'infirmière a restauré tous tes points de vie et de mana !");

    }
}