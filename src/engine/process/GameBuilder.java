package engine.process;

import config.GameConfiguration;
import engine.map.Block;
import engine.map.Map;
import engine.mobile.Enemy;
import engine.mobile.Hero;

public class GameBuilder {

    public static Map buildMap() {
        return new Map(GameConfiguration.LINE_COUNT, GameConfiguration.COLUMN_COUNT);
    }

    public static MobileInterface buildInitMobile(Map map) {
        MobileInterface manager = new MobileElementManager(map);

        initializeHero(map, manager);
        initializeEnnemy(map, manager);

        return manager;
    }

    private static void initializeHero(Map map, MobileInterface manager){
        Block block = map.getBlock(GameConfiguration.LINE_COUNT - 1, (GameConfiguration.COLUMN_COUNT - 1) / 2);
        Hero hero = new Hero(block);
        manager.set(hero);
    }

    private static void initializeEnnemy(Map map, MobileInterface manager){
        Block block = map.getBlock(GameConfiguration.LINE_COUNT - 1, (GameConfiguration.COLUMN_COUNT - 1) / 2);
        Enemy enemy = new Enemy(block);
        manager.set(enemy);
    }
}
