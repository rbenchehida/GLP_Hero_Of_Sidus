package controller;

import engine.process.manager.MobileElementManager;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyboardController implements KeyListener {
    private MobileElementManager manager;

    public KeyboardController(MobileElementManager manager){
        this.manager = manager;
    }

    @Override
    public void keyPressed(KeyEvent event) {
        char keyChar = Character.toLowerCase(event.getKeyChar());
        int keyCode = event.getKeyCode();

        if (manager.getCurrentState() == config.GameConfiguration.SHOP_STATE) {
            if (manager.isConfirmingTransaction()) {
                if (keyChar == 'o' || keyChar == ' ' || keyCode == KeyEvent.VK_ENTER) {
                    manager.processTransaction();
                } else if (keyChar == 'n' || keyCode == KeyEvent.VK_ESCAPE) {
                    manager.cancelTransaction();
                }
            } else {
                if (keyChar == 'e' || keyCode == KeyEvent.VK_ESCAPE) {
                    manager.exitShop();
                } else if (keyChar == 'z' || keyCode == KeyEvent.VK_UP) {
                    manager.moveShopCursorUp();
                } else if (keyChar == 's' || keyCode == KeyEvent.VK_DOWN) {
                    manager.moveShopCursorDown();
                } else if (keyChar == 'q' || keyChar == 'd' || keyCode == KeyEvent.VK_LEFT || keyCode == KeyEvent.VK_RIGHT) {
                    manager.switchShopMode();
                } else if (keyChar == 'a' || keyChar == ' ' || keyCode == KeyEvent.VK_ENTER) {
                    manager.confirmTransaction();
                }
            }
            return;
        }

        if (manager.getCurrentState() == config.GameConfiguration.INVENTORY_STATE) {
            if (keyChar == 'i' || keyCode == KeyEvent.VK_ESCAPE) {
                manager.toggleInventory();
            } else if (keyChar == 'z' || keyCode == KeyEvent.VK_UP) {
                manager.moveInventoryCursorUp();
            } else if (keyChar == 's' || keyCode == KeyEvent.VK_DOWN) {
                manager.moveInventoryCursorDown();
            } else if (keyChar == 'a' || keyChar == ' ' || keyCode == KeyEvent.VK_ENTER) {
                manager.useSelectedInventoryItem();
            }
            return;
        }

        if (manager.getCurrentInteractingNPC() != null) {
            if (keyChar == 'e' || keyCode == KeyEvent.VK_SPACE || keyCode == KeyEvent.VK_ENTER) {
                manager.advanceDialogue();
            }
            return;
        }

        if (manager.getCurrentInteractingChest() != null){
            if (keyChar == 'e' || keyCode == KeyEvent.VK_SPACE || keyCode == KeyEvent.VK_ENTER) {
                manager.advanceDialogueChest();
            }
            return;
        }

        if (keyChar == 'i') { manager.toggleInventory(); }
        else if (keyChar == 'q' || keyCode == KeyEvent.VK_LEFT) { manager.moveLeftHero(); }
        else if (keyChar == 'd' || keyCode == KeyEvent.VK_RIGHT) { manager.moveRightHero(); }
        else if (keyChar == 'z' || keyCode == KeyEvent.VK_UP) { manager.moveUpHero(); }
        else if (keyChar == 's' || keyCode == KeyEvent.VK_DOWN) { manager.moveDownHero(); }
        else if (keyChar == 'r' || keyCode == KeyEvent.VK_R) { manager.heroCastSpell(0); }
        else if (keyChar == 'a' || keyCode == KeyEvent.VK_A) { manager.heroCastSpell(2); }
        else if (keyChar == 'c' || keyCode == KeyEvent.VK_C) { manager.heroCastSpell(1); }
        else if (keyChar == 'e') {
            if (manager.getCurrentInteractingNPC() != null) manager.advanceDialogue();
            else if (manager.getCurrentInteractingChest() != null) manager.advanceDialogueChest();
            else manager.heroInteract();
        }
        else if (keyChar == 'f') { manager.heroMeleeAttack(); }
        else if (keyCode == KeyEvent.VK_ESCAPE) { manager.setCurrentState(config.GameConfiguration.PAUSED_STATE); }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}
}