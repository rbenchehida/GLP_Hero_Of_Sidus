package engine.mobile.npc;

import engine.map.Block;
import engine.mobile.entity.Hero;
import engine.mobile.entity.MobileElement;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.util.ArrayList;

public class NPC extends MobileElement {
    private String name;
    private ArrayList<String> dialogues;

    private static final Logger log = LoggerUtility.getLogger(NPC.class,"html");

    public NPC(Block position, String name, ArrayList<String> dialogues){
        super(position);
        this.name = name;
        this.dialogues = dialogues;
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getDialogues() {
        return dialogues;
    }

    public void speak() {
        if (dialogues != null && !dialogues.isEmpty()) {
            log.info(name + " : " + dialogues.get(0));
        }
    }

    public void interact(Hero hero){
        speak();
    }
}
