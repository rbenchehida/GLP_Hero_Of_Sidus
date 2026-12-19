package engine.data.core;

import engine.data.item.HealthPotion;
import engine.data.item.Item;
import engine.data.item.ManaPotion;
import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;
import java.util.ArrayList;

public class Inventory implements Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Item> items;

    private static final Logger log = LoggerUtility.getLogger(Inventory.class,"html");

    public Inventory(){
        this.items = new ArrayList<>();
    }

    public void addItem(Item item){
        items.add(item);
        log.info("Objet ajouté à l'inventaire : " + item.getName());
    }

    public boolean removeItem(Item item){
        if(items.contains(item)){
            items.remove(item);
            return true;
        }
        return false;
    }

    public ArrayList<Item> getItems() {
        return items;
    }
}
