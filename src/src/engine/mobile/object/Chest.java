package engine.mobile.object;

import engine.data.item.Item;
import engine.map.Block;
import engine.mobile.entity.Hero;
import engine.mobile.entity.MobileElement;
import log.LoggerUtility;
import org.apache.log4j.Logger;
import engine.process.manager.SoundManager;


public class Chest extends MobileElement {
    private Item content;
    private boolean isOpen;
    private String currentMessage;


    private static final Logger log = LoggerUtility.getLogger(Chest.class, "html");

    public Chest(Block position, Item content, boolean isOpen){
        super(position);
        this.content = content;
        this.isOpen = isOpen;
        this.currentMessage = "";
    }

    public Chest(Block position, Item content){
        super(position);
        this.content = content;
        this.isOpen = false;
        this.currentMessage = "";
    }

    public void interact(Hero hero){
        if(!isOpen){
            hero.getInventory().addItem(content);
            log.info("[SYSTÈME] Le Héros a récupéré l'item : " + content.getName());
            this.currentMessage = "Vous avez trouvé : " + content.getName() + " !";
            SoundManager.getInstance().playSFX(7);



            isOpen = true;
        } else {
            this.currentMessage = "Ce coffre est vide.";
        }
    }

    public Item getContent(){
        return content;
    }

    public boolean isOpen(){
        return isOpen;
    }

    public void setOpen(boolean open) {
        this.isOpen = open;
        if (open) {
            this.currentMessage = "Ce coffre est vide.";
        }
    }

    @Override
    public String toString() {
        if (currentMessage == null || currentMessage.isEmpty()) {
            return "Un coffre fermé...";
        }
        return currentMessage;
    }
}
