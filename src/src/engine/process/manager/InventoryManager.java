package engine.process.manager;

import engine.data.item.Armor;
import engine.data.item.HealthPotion;
import engine.data.item.Item;
import engine.data.item.ManaPotion;
import engine.data.item.Weapon;
import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

/**
 * Gère la logique de l'inventaire (navigation du curseur et utilisation des objets).
 */
public class InventoryManager implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerUtility.getLogger(InventoryManager.class, "html");

    private int inventoryCursorIndex = 0;

    public InventoryManager() {
    }

    public void moveCursorUp() {
        if (inventoryCursorIndex > 0) {
            inventoryCursorIndex--;
        }
    }

    public void moveCursorDown(Hero hero) {
        if (hero != null && inventoryCursorIndex < hero.getInventory().getItems().size() - 1) {
            inventoryCursorIndex++;
        }
    }

    public void useSelectedItem(Hero hero) {
        if (hero == null || hero.getInventory().getItems().isEmpty()) return;

        // Sécurité : ajuste le curseur s'il dépasse la taille de l'inventaire
        if (inventoryCursorIndex >= hero.getInventory().getItems().size()) {
            inventoryCursorIndex = hero.getInventory().getItems().size() - 1;
        }

        Item selectedItem = hero.getInventory().getItems().get(inventoryCursorIndex);

        if (selectedItem instanceof Weapon) {
            hero.getEquipment().equipWeapon((Weapon) selectedItem, hero);
            log.info("Arme équipée : " + selectedItem.getName());
        }
        else if (selectedItem instanceof Armor) {
            hero.getEquipment().equipArmor((Armor) selectedItem, hero);
            log.info("Armure équipée : " + selectedItem.getName());
        }
        else if (selectedItem instanceof HealthPotion || selectedItem instanceof ManaPotion) {
            selectedItem.use(hero); // Va rendre des PV/MP
            hero.getInventory().removeItem(selectedItem); // La potion disparaît
            log.info("Potion consommée : " + selectedItem.getName());

            // On réajuste le curseur pour ne pas planter si on a bu le dernier objet
            if (inventoryCursorIndex >= hero.getInventory().getItems().size() && inventoryCursorIndex > 0) {
                inventoryCursorIndex--;
            }
        }
    }

    public void resetCursor() {
        this.inventoryCursorIndex = 0;
    }

    public int getInventoryCursorIndex() {
        return inventoryCursorIndex;
    }
}
