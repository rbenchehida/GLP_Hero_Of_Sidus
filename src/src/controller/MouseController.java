package controller;

import config.GameConfiguration;
import engine.mobile.npc.Merchant;
import engine.process.manager.MobileElementManager;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseController implements MouseListener {
    private MobileElementManager manager;

    public MouseController(MobileElementManager manager){
        this.manager = manager;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        int state = manager.getCurrentState();

        // 1. CLIC DANS L'INVENTAIRE
        if (state == GameConfiguration.INVENTORY_STATE) {
            if (x > GameConfiguration.WINDOW_WIDTH / 2) {
                int clickedIndex = (y - 170) / 30;

                if (clickedIndex >= 0 && clickedIndex < manager.getHero().getInventory().getItems().size()) {
                    while (manager.getInventoryCursorIndex() < clickedIndex) manager.moveInventoryCursorDown();
                    while (manager.getInventoryCursorIndex() > clickedIndex) manager.moveInventoryCursorUp();
                    manager.useSelectedInventoryItem();
                }
            }
        }

        // 2. CLIC DANS LA BOUTIQUE
        else if (state == GameConfiguration.SHOP_STATE) {
            // On passe par le ShopManager pour lire l'état de la transaction
            if (manager.getShopManager().isConfirmingTransaction()) return;

            int clickedIndex = (y - 170) / 40;

            engine.mobile.npc.NPC npc = manager.getCurrentInteractingNPC();
            if (npc instanceof Merchant) {
                Merchant merchant = (Merchant) npc;

                // Si on est dans l'onglet ACHAT (lecture via ShopManager)
                if (manager.getShopManager().getShopMode() == 0) {
                    if (clickedIndex >= 0 && clickedIndex < merchant.getStocks().size()) {
                        while (manager.getShopManager().getShopCursorIndex() < clickedIndex) manager.moveShopCursorDown();
                        while (manager.getShopManager().getShopCursorIndex() > clickedIndex) manager.moveShopCursorUp();
                        manager.confirmTransaction(); // Ouvre la pop-up de confirmation
                    }
                }
                // Si on est dans l'onglet VENTE (lecture via ShopManager)
                else {
                    if (clickedIndex >= 0 && clickedIndex < manager.getHero().getInventory().getItems().size()) {
                        while (manager.getShopManager().getShopCursorIndex() < clickedIndex) manager.moveShopCursorDown();
                        while (manager.getShopManager().getShopCursorIndex() > clickedIndex) manager.moveShopCursorUp();
                        manager.confirmTransaction(); // Ouvre la pop-up de confirmation
                    }
                }
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}
}