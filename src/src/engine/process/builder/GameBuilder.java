package engine.process.builder;

import engine.map.Block;
import engine.map.Map;
import engine.map.Zone;
import engine.mobile.entity.Hero;
import engine.mobile.npc.NPC;
import engine.mobile.object.Chest;
import engine.process.factory.ItemFactory;
import engine.process.factory.NPCFactory;
import engine.process.loader.TmxMapLoader;
import engine.process.manager.MobileElementManager;

public class GameBuilder {

    public static MobileElementManager buildInitMobile() {
        Zone wishwood = buildSidus();

        MobileElementManager manager = new MobileElementManager(wishwood, 0, 0);
        Hero hero = initializeHero(wishwood.getMap(0, 0));
        manager.setHero(hero);

        return manager;
    }

    private static Hero initializeHero(Map startingMap){
        Block startBlock = startingMap.getBlock(5, 14);
        Hero hero = new Hero(startBlock, "Héros");
        hero.setDirection("RIGHT");
        return hero;
    }

    public static Zone buildSidus() {
        Zone zone = new Zone("Forêt de Wishwood", 5, 10);

        Map map1 = TmxMapLoader.loadMap("src/ressources/map/Spawn.tmx");
        map1.setBiomeType("PEACEFUL");

        Map chiefHouse = TmxMapLoader.loadMap("src/ressources/map/House.tmx");
        chiefHouse.setBiomeType("PEACEFUL");

        Map inkeeperHouse = TmxMapLoader.loadMap("src/ressources/map/House.tmx");
        inkeeperHouse.setBiomeType("PEACEFUL");

        Map merchantHouse = TmxMapLoader.loadMap("src/ressources/map/House.tmx");
        merchantHouse.setBiomeType("PEACEFUL");

        Map oldManHouse = TmxMapLoader.loadMap("src/ressources/map/House.tmx");
        oldManHouse.setBiomeType("PEACEFUL");

        Map casperHouse = TmxMapLoader.loadMap("src/ressources/map/House.tmx");
        casperHouse.setBiomeType("PEACEFUL");

        Map map2 = TmxMapLoader.loadMap("src/ressources/map/Map1_2.tmx");
        map2.setBiomeType("SLIME_ZONE");

        Map map3 = TmxMapLoader.loadMap("src/ressources/map/Map1_3.tmx");
        map3.setBiomeType("BEAST_ZONE");

        Map map4 = TmxMapLoader.loadMap("src/ressources/map/Map1_4.tmx");
        map4.setBiomeType("PEACEFUL");

        Map map5 = TmxMapLoader.loadMap("src/ressources/map/Map1_5.tmx");
        map5.setBiomeType("WISHWOOD_BOSS");

        //MONDE 2
        Map map6 = TmxMapLoader.loadMap("src/ressources/map/Map_2_spawn.tmx");
        map6.setBiomeType("PEACEFUL");

        Map map7 = TmxMapLoader.loadMap("src/ressources/map/Map_2_1.tmx");
        map7.setBiomeType("REPTILE_ZONE");

        Map map8 = TmxMapLoader.loadMap("src/ressources/map/Map_2_2.tmx");
        map8.setBiomeType("SKULL_ZONE");

        Map map9 = TmxMapLoader.loadMap("src/ressources/map/Map_2_3.tmx");
        map9.setBiomeType("HELIOS_BOSS");



        zone.setMap(0, 0, map1); // Spawn
        zone.setMap(1, 0, map2); // Sud du Spawn (Map1_2)
        zone.setMap(2, 0, map3); // Sud de Map1_2 (Map1_3)
        zone.setMap(1, 1, map4); // Est de Map1_2 (Map1_4)
        zone.setMap(1, 2, map5); // Est de Map1_4 (Map1_5)
        zone.setMap(1, 3, map6);
        zone.setMap(1, 4, map7);
        zone.setMap(1, 5, map8);
        zone.setMap(2, 5, map9);

        // ON CACHE TOUTES LES MAISONS DU SPAWN SUR LA LIGNE 4 (Isolée)
        zone.setMap(4, 1, chiefHouse);
        zone.setMap(4, 2, inkeeperHouse);
        zone.setMap(4, 3, merchantHouse);
        zone.setMap(4, 4, oldManHouse);
        zone.setMap(4, 5, casperHouse);

        NPC questGiver = NPCFactory.createVillageChief(map1.getBlock(5, 21));
        NPC monsterHunter = NPCFactory.createMonsterHunter(map2.getBlock(5, 22));
        NPC forestInformant = NPCFactory.createForestInformant(map2.getBlock(2, 21));
        NPC oldMan = NPCFactory.createOldMan(oldManHouse.getBlock(6, 19));
        NPC merchant = NPCFactory.createMerchant(merchantHouse.getBlock(6, 19));
        NPC inkeeper = NPCFactory.createInkeeper(inkeeperHouse.getBlock(6, 19));
        NPC nurse = NPCFactory.createNurse(map4.getBlock(7, 12));
        NPC nurseDesert = NPCFactory.createNurse(map6.getBlock(5, 9));
        NPC nurseDesert2 = NPCFactory.createNurse(map8.getBlock(6, 22));

        NPC ninjaYellow = NPCFactory.createNinjaYellow(map6.getBlock(6, 10));
        NPC laval = NPCFactory.createLaval(map6.getBlock(9, 23));
        NPC casper = NPCFactory.createCasper(map6.getBlock(11, 5));
        NPC monk = NPCFactory.createMonk(map7.getBlock(9, 21));
        NPC knight = NPCFactory.createKnight(map8.getBlock(14, 17));


        questGiver.setDirection("LEFT");
        forestInformant.setDirection("DOWN");
        monsterHunter.setDirection("LEFT");
        laval.setDirection("LEFT");
        casper.setDirection("UP");
        monk.setDirection("LEFT");
        knight.setDirection("Left");


        Chest chest = new Chest(chiefHouse.getBlock(6, 19), ItemFactory.createWeapon("Épée Rouillée"));
        Chest chest1 = new Chest(casperHouse.getBlock(6, 19), ItemFactory.createWeapon("Grimoire"));


        map1.addNpc(questGiver);
        map2.addNpc(monsterHunter);
        map2.addNpc(forestInformant);
        merchantHouse.addNpc(merchant);
        inkeeperHouse.addNpc(inkeeper);
        oldManHouse.addNpc(oldMan);
        map4.addNpc(nurse);
        map6.addNpc(nurseDesert);
        map6.addNpc(ninjaYellow);
        map6.addNpc(laval);
        map6.addNpc(casper);
        map7.addNpc(monk);
        map8.addNpc(nurseDesert2);
        map8.addNpc(knight);

        chiefHouse.addChest(chest);
        casperHouse.addChest(chest1);

        return zone;
    }
}