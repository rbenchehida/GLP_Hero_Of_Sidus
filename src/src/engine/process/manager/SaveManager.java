package engine.process.manager;

import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SaveManager {

    public static final int TOTAL_QUESTS = 7;
    private static final Logger log = LoggerUtility.getLogger(SaveManager.class,"html");

    private static File getSaveFile(int slotId) {
        File root = new File("src/ressources/saves");
        if (!root.exists()) root.mkdirs();
        return new File(root, "savegame" + slotId + ".dat");
    }

    public static void saveGame(Hero hero, QuestManager questManager, int slotId) {
        File targetFile = getSaveFile(slotId);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(targetFile))) {
            oos.writeObject(hero);
            oos.writeObject(questManager);
            log.info("Partie sauvegardée avec succès dans le slot " + slotId);
        } catch (IOException e) {
            log.error("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    public static Object[] loadGame(int slotId) {
        File targetFile = getSaveFile(slotId);
        if (!targetFile.exists()) return null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(targetFile))) {
            Hero hero = (Hero) ois.readObject();
            QuestManager qm = (QuestManager) ois.readObject();
            log.info("Partie chargée avec succès depuis le slot " + slotId);
            return new Object[]{hero, qm};
        } catch (IOException | ClassNotFoundException e) {
            log.error("Fichier de sauvegarde corrompu ou introuvable : " + e.getMessage());
            return null;
        }
    }

    /**
     * Charge une sauvegarde et remet le héros en vie au checkpoint de sa zone.
     * Le checkpoint est déterminé par la map sauvegardée (savedWorldRow/Col).
     * Retourne null si le slot est vide.
     */
    public static Object[] loadGameAtCheckpoint(int slotId) {
        Object[] data = loadGame(slotId);
        if (data == null) return null;

        Hero hero = (Hero) data[0];

        // Remettre le héros en vie avec ses PV/Mana max
        hero.getStats().setHp(hero.getStats().getMaxHp());
        hero.getStats().setMp(hero.getStats().getMaxMp());

        // Repositionner au checkpoint de la zone
        int savedRow = hero.getSavedWorldRow();
        int savedCol = hero.getSavedWorldCol();
        int[] checkpoint = getCheckpoint(savedRow, savedCol);
        hero.setSavedWorldRow(checkpoint[0]);
        hero.setSavedWorldCol(checkpoint[1]);

        return new Object[]{hero, data[1]};
    }

    /**
     * Retourne les coordonnées monde du checkpoint le plus proche selon la zone du héros.
     * Deux checkpoints par zone : début et milieu de zone.
     *
     * Zone 0 (Village/Spawn) -> row=0, col=0
     * Zone 1 debut (Map1_2) -> row=1, col=0
     * Zone 1 milieu (Map1_4) -> row=1, col=1
     * Zone boss (Map1_5) -> row=1, col=1 (on renvoie avant le boss)
     * Zone 2 debut (Map1_3) -> row=2, col=0
     */
    private static int[] getCheckpoint(int savedRow, int savedCol) {
        if (savedRow == 4) return new int[]{0, 0};
        if (savedRow == 0) return new int[]{0, 0};
        if (savedRow == 1 && savedCol == 0) return new int[]{1, 0};
        if (savedRow == 1 && (savedCol == 1 || savedCol == 2)) return new int[]{1, 1};
        if (savedRow == 1 && savedCol == 3) return new int[]{1, 3}; // Spawn Zone 2
        if (savedRow == 1 && (savedCol == 4 || savedCol == 5)) return new int[]{1, 4}; // Zone 2 avancée
        if (savedRow == 2) return new int[]{2, 0};
        return new int[]{0, 0};
    }

    public static String getSlotPreview(int slotId) {
        Object[] data = loadGame(slotId);
        if (data == null) return "--- VIDE ---";

        Hero hero = (Hero) data[0];
        QuestManager questManager = (QuestManager) data[1];

        int completed = questManager.getCompletedQuests().size();
        int percent = (int) (((double) completed / TOTAL_QUESTS) * 100);

        return percent + "% - Niv." + hero.getLevel().getCurrentLevel() + " - " + hero.getName();
    }
}