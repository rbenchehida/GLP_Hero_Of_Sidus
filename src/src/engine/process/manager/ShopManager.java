package engine.process.manager;

import engine.data.item.Item;
import engine.data.item.Weapon;
import engine.mobile.entity.Hero;
import engine.mobile.npc.Merchant;

import java.io.Serializable;

/**
 * Gère la logique de la boutique (navigation, mode achat/vente, transactions).
 */
public class ShopManager implements Serializable {
    private static final long serialVersionUID = 1L;

    private int shopCursorIndex = 0;
    private int shopMode = 0; // 0 = ACHAT, 1 = VENTE
    private boolean confirmingTransaction = false;

    public ShopManager() {
    }

    public void switchShopMode() {
        if (confirmingTransaction) return; // Bloqué pendant la confirmation
        shopMode = (shopMode == 0) ? 1 : 0;
        shopCursorIndex = 0;
    }

    public void moveCursorUp() {
        if (!confirmingTransaction && shopCursorIndex > 0) shopCursorIndex--;
    }

    public void moveCursorDown(Merchant merchant, Hero hero) {
        if (confirmingTransaction) return;

        if (shopMode == 0 && merchant != null) {
            if (shopCursorIndex < merchant.getStocks().size() - 1) shopCursorIndex++;
        } else if (shopMode == 1 && hero != null) {
            if (shopCursorIndex < hero.getInventory().getItems().size() - 1) shopCursorIndex++;
        }
    }

    public void confirmTransaction(Merchant merchant, Hero hero) {
        if (shopMode == 0 && (merchant == null || merchant.getStocks().isEmpty())) return;

        if (shopMode == 1) {
            if (hero == null || hero.getInventory().getItems().isEmpty()) return;
            Item item = hero.getInventory().getItems().get(shopCursorIndex);
            if (item instanceof Weapon) {
                return;
            }
        }
        confirmingTransaction = true;
    }

    public void cancelTransaction() {
        confirmingTransaction = false;
    }

    public void processTransaction(Merchant merchant, Hero hero) {
        if (!confirmingTransaction || merchant == null || hero == null) return;

        if (shopMode == 0) { // ACHAT
            if (merchant.getStocks().isEmpty() || shopCursorIndex >= merchant.getStocks().size()) {
                confirmingTransaction = false;
                return;
            }
            Item item = merchant.getStocks().get(shopCursorIndex);

            // On utilise la méthode de la classe Merchant qui gère déjà le son et les logs !
            if (hero.getMoney() >= item.getPrice()) {
                merchant.buyItem(hero, item);
                if (shopCursorIndex >= merchant.getStocks().size() && shopCursorIndex > 0) shopCursorIndex--;
            }
        } else { // VENTE
            if (hero.getInventory().getItems().isEmpty() || shopCursorIndex >= hero.getInventory().getItems().size()) {
                confirmingTransaction = false;
                return;
            }
            Item item = hero.getInventory().getItems().get(shopCursorIndex);

            // Pareil pour la vente
            merchant.sellItem(hero, item);
            if (shopCursorIndex >= hero.getInventory().getItems().size() && shopCursorIndex > 0) shopCursorIndex--;
        }
        confirmingTransaction = false;
    }

    public void reset() {
        shopCursorIndex = 0;
        shopMode = 0;
        confirmingTransaction = false;
    }

    // Getters
    public int getShopCursorIndex() { return shopCursorIndex; }
    public int getShopMode() { return shopMode; }
    public boolean isConfirmingTransaction() { return confirmingTransaction; }
}
