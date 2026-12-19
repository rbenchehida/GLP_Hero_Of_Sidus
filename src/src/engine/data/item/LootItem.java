package engine.data.item;

import engine.mobile.entity.Hero;

public class LootItem extends Item {

    public LootItem(String name, int price) {
        super(name, price);
    }

    @Override
    public void use(Hero hero) { // Loot = Pas Utilisable
    }
}
