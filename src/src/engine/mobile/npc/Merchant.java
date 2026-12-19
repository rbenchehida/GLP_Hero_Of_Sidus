package engine.mobile.npc;

import engine.data.item.Item;
import engine.map.Block;
import engine.mobile.entity.Hero;
import engine.process.manager.SoundManager;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.util.ArrayList;

public class Merchant extends NPC{

    private ArrayList<Item> stocks;

    private static final Logger log = LoggerUtility.getLogger(Merchant.class,"html");

    public Merchant(Block position, String name, ArrayList<String> dialogues) {
        super(position, name, dialogues);
        this.stocks = new ArrayList<Item>();
    }

    public void addItemToStock(Item item) {
        stocks.add(item);
    }

    public void buyItem(Hero hero, Item item) {
        speak();

        if (hero.getMoney() >= item.getPrice()) {
            hero.removeGold(item.getPrice());
            hero.getInventory().addItem(item);
            stocks.remove(item);
            log.info("Vous avez acheté : " + item.getName());
            SoundManager.getInstance().playSFX(2);


        }else{
            log.warn("Pas assez d'argent !");
        }
    }

    public void sellItem(Hero hero, Item item) {
        speak();

        hero.addGold(item.getPrice()/2);
        hero.getInventory().removeItem(item);
        stocks.add(item);

        log.info("Le marchand vous achète : " + item.getName());
        SoundManager.getInstance().playSFX(2);
    }

    public ArrayList<Item> getStocks() {
        return stocks;
    }
}
