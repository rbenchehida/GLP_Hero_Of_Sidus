package engine.process.factory;

import engine.data.item.Armor;
import engine.data.item.HealthPotion;
import engine.data.item.ManaPotion;
import engine.data.item.Weapon;

public class ItemFactory {
    public static HealthPotion createHealthPotion(String size) {
        switch (size) {
            case "SMALL":
                return new HealthPotion("Petite Potion de Vie", 10, 25);
            case "MEDIUM":
                return new HealthPotion("Potion de Vie Moyenne", 25, 50);
            case "LARGE":
                return new HealthPotion("Grande Potion de Vie", 50, 100);
            default:
                return null;
        }
    }

    public static ManaPotion createManaPotion(String size) {
        switch (size) {
            case "SMALL":
                return new ManaPotion("Petite Potion de Mana", 10, 25);
            case "MEDIUM":
                return new ManaPotion("Potion de Mana Moyenne", 25, 50);
            case "LARGE":
                return new ManaPotion("Grande Potion de Mana", 50, 100);
            default:
                return null;
        }
    }

    public static Weapon createWeapon(String name) {
        switch (name) {
            case "Épée Rouillée":
                return new Weapon("Épée Rouillée", 0, 2);
            case "Sidéra":
                return new Weapon("Sidéra", 1000, 35);
            case "Grimoire":
                return new Weapon("Grimoire",0,0);
            default:
                return null;
        }
    }

    public static Armor createArmor(String name) {
        switch (name) {
            case "Vêtements de voyage":
                return new Armor("Vêtements de voyage", 0, 1);
            case "Armure en Cuir":
                return new Armor("Armure en Cuir", 150, 5);
            case "Armure d'Or":
                return new Armor("Armure d'Or", 1000, 20);
            default:
                return null;
        }
    }
}
