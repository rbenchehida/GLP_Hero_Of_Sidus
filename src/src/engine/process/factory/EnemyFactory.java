package engine.process.factory;

import engine.data.spell.FireSpell;
import engine.data.core.Stats;
import engine.map.Block;
import engine.mobile.entity.Enemy;
import engine.mobile.entity.Boss;
/**
 * Fabrique d'ennemis — implémente le pattern Simple Factory.
 * Centralise la création de tous les ennemis et boss du jeu.
 */
public class EnemyFactory {

    // --- LES MONSTRES NORMAUX ---
    public static Enemy createSlime(Block position) {
        Stats slimeStats = new Stats(50, 50, 5, 5, 5, 1);
        return new Enemy(position, "Slime", slimeStats, 20);
    }

    public static Enemy createBeast(Block position) {
        Stats beastStats = new Stats(100, 100, 12, 12, 10, 2);
        return new Enemy(position, "Bete", beastStats, 50);
    }

    public static Enemy createReptile(Block position) {
        Stats reptiletStats = new Stats(450, 450, 12, 12, 37, 20);
        return new Enemy(position, "Garvon", reptiletStats, 500);
    }

    public static Enemy createSkull(Block position) {
        Stats skullStats = new Stats(350, 350, 15, 15, 35, 15);
        Enemy skull = new Enemy(position, "Skullos", skullStats, 700);
        skull.getSpells().addSpell(new FireSpell());
        return skull;
    }

    // --- LES BOSS DU JEU ---

    // Boss 1 : Slime Géant (Zone 1 - Que du corps-à-corps)
    public static Boss createGiantSlimeBoss(Block position) {
        Stats stats = new Stats(800, 800, 15, 15, 18, 8);
        return new Boss(position, "Slime Geant", stats, 2500, 3);
    }

    public static Boss createGarmadonBoss(Block position) {
        Stats stats = new Stats(2500, 2500, 35, 35, 45, 25);
        Boss garmadon = new Boss(position, "Roi Demon Garmadon", stats, 25000, 4);

        garmadon.getSpells().addSpell(new FireSpell());
        return garmadon;
    }
}