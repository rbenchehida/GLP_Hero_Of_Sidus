package gui;

import config.GameConfiguration;
import engine.data.core.GameEvent;
import engine.map.Map;
import engine.mobile.entity.Enemy;
import engine.mobile.entity.Hero;
import engine.mobile.npc.NPC;
import engine.mobile.object.Chest;
import engine.mobile.object.Projectile;
import engine.process.manager.MobileElementManager;
import gui.menu.InventoryMenu;
import gui.menu.ShopMenu;
import gui.render.PaintStrategy;
import gui.render.UIMessage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GameDisplay extends JPanel {

    private static final long serialVersionUID = 1L;

    private Map map;
    private MobileElementManager manager;
    private PaintStrategy paintStrategy = new PaintStrategy();
    private ShopMenu shopMenu = new ShopMenu();
    private InventoryMenu inventoryMenu = new InventoryMenu();
    private ArrayList<UIMessage> messageLog = new java.util.ArrayList<>();


    public GameDisplay(Map map, MobileElementManager manager) {
        this.map = map;
        this.manager = manager;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (GameEvent event : manager.getGameEvents()) {
            messageLog.add(0, new gui.render.UIMessage(event.getMessage(), event.getType()));
            if (messageLog.size() > 6) messageLog.remove(messageLog.size() - 1);
        }
        manager.clearGameEvents();

        paintStrategy.paint(map, g);

        Hero hero = manager.getHero();
        paintStrategy.paint(hero, g);

        paintStrategy.advanceEnemyAnim();
        for(Enemy enemy : manager.getEnemies()) {
            paintStrategy.paint(enemy, g);
        }

        for(Projectile projectile : manager.getSpells()){
            paintStrategy.paint(projectile, g);
        }
        for(NPC npc : manager.getNpcs()){
            paintStrategy.paint(npc, g);
        }
        for(Chest chest : manager.getChests()){
            paintStrategy.paint(chest, g);
        }

        // Signal Hit pour l'animation boss
        if (manager.wasBossHitThisFrame()) {
            paintStrategy.triggerBossHit();
            manager.clearBossHitFlag();
        }

        // ========================================================
        // DESSIN DU MENUS
        // ========================================================
        if (manager.getCurrentState() == GameConfiguration.PLAYING_STATE) {
            paintStrategy.paintHUD(hero, g);
            paintStrategy.paintLog(messageLog, g);
            paintStrategy.paintCurrentQuest(manager.getQuestManager(), g);
        }
        else if (manager.getCurrentState() == GameConfiguration.INVENTORY_STATE) {
            inventoryMenu.draw(g, hero, manager.getInventoryCursorIndex(), config.GameConfiguration.WINDOW_WIDTH, config.GameConfiguration.WINDOW_HEIGHT);
        }
        else if (manager.getCurrentState() == GameConfiguration.SHOP_STATE) {
            shopMenu.draw(g, manager, config.GameConfiguration.WINDOW_WIDTH, config.GameConfiguration.WINDOW_HEIGHT);
        }

        // ========================================================
        //  DESSIN DES DIALOGUES PAR-DESSUS LE RESTE
        // ========================================================
        NPC currentNPC = manager.getCurrentInteractingNPC();
        if(currentNPC != null){
            paintStrategy.paintDialogue(currentNPC, manager.getCurrentDialogueIndex(), g);
        }

        Chest currentChest = manager.getCurrentInteractingChest();
        if(currentChest != null){
            paintStrategy.paintDialogue(currentChest, g);
        }
    }

    public void setMap(Map map){
        this.map = map;
    }

    public void setManager(MobileElementManager manager){
        this.manager = manager;
    }

    public void clearMessageLog() {
        this.messageLog.clear();
    }
}