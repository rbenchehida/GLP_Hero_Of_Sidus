package engine.process.manager;

import config.GameConfiguration;
import engine.map.Block;
import engine.map.Map;
import engine.map.Zone;
import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class MapManager implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerUtility.getLogger(MapManager.class, "html");

    private Zone currentZone;
    private Map map;
    private Block previousOutdoorPosition;
    private int currentWorldRow = 0;
    private int currentWorldCol = 0;

    private boolean isIndoor = false;
    private int savedOutdoorRow = 0;
    private int savedOutdoorCol = 0;

    public MapManager(Zone startingZone, int startRow, int startCol, MobileElementManager manager) {
        this.currentZone = startingZone;
        this.currentWorldRow = startRow;
        this.currentWorldCol = startCol;
        changeMap(currentZone.getMap(startRow, startCol), manager);
    }

    private void changeMap(Map newMap, MobileElementManager manager) {
        this.map = newMap;
        manager.setEnemies(newMap.getEnemies());
        manager.setProjectiles(newMap.getProjectiles());
        manager.setNpcs(newMap.getNpcs());
        manager.setChests(newMap.getChests());

        if (manager.getInteractionManager() != null) {
            manager.getInteractionManager().syncChests(manager);
        }
        if (manager.getHero() != null) {
            manager.getHero().setSavedWorldRow(currentWorldRow);
            manager.getHero().setSavedWorldCol(currentWorldCol);
        }
    }

    public void loadSavedMap(int row, int col, MobileElementManager manager) {
        this.currentWorldRow = row;
        this.currentWorldCol = col;
        changeMap(currentZone.getMap(row, col), manager);

        if (manager.getHero() != null) {
            int spawnLine = GameConfiguration.LINE_COUNT / 2;
            int spawnCol = GameConfiguration.COLUMN_COUNT / 2;
            manager.getHero().setPosition(map.getBlock(spawnLine, spawnCol));
        }
        if (row == 4) {
            this.isIndoor = true;
            if (col == 1) { this.savedOutdoorRow = 0; this.savedOutdoorCol = 0; this.previousOutdoorPosition = new Block(12, 21); }
            else if (col == 2) { this.savedOutdoorRow = 1; this.savedOutdoorCol = 1; this.previousOutdoorPosition = new Block(15, 21); }
            else if (col == 3) { this.savedOutdoorRow = 1; this.savedOutdoorCol = 1; this.previousOutdoorPosition = new Block(3, 19); }
            else if (col == 4) { this.savedOutdoorRow = 1; this.savedOutdoorCol = 1; this.previousOutdoorPosition = new Block(7, 11); }
            else if (col == 5) { this.savedOutdoorRow = 1; this.savedOutdoorCol = 3; this.previousOutdoorPosition = new Block(4, 8); }
        } else {
            this.isIndoor = false;
        }
    }

    public void checkTeleportation(MobileElementManager manager) {
        Hero hero = manager.getHero();
        Block pos = hero.getPosition();

        // Si le bloc n'est pas un téléporteur dans Tiled, on annule
        if (!pos.isTeleport()) return;

        int line = pos.getLine();
        int col = pos.getColumn();

        if (!isIndoor) {
            // Blocages de quêtes (Tuto, Forêt, Boss 1)
            if (line == GameConfiguration.LINE_COUNT - 1) {
                boolean isQuestDone = manager.getQuestManager().getCompletedQuests().stream().anyMatch(q -> q.getId().equals("Q_TUTO_01"));
                if (!isQuestDone) {
                    log.info("Le chef m'a interdit de quitter le village sans arme !");
                    hero.setPosition(map.getBlock(line == 0 ? 1 : line - 1, col));
                    return;
                }
            }

            // =======================================================
            // TRANSITIONS SPÉCIALES (BOSS HELIOS : 2_2 <-> 2_3)
            // =======================================================

            // 1. Entrer dans le Boss (On descend de la 2_2 vers la 2_3)
            if (currentWorldRow == 1 && currentWorldCol == 5 && line == GameConfiguration.LINE_COUNT - 1) {
                currentWorldRow = 2; // On passe à la map 2_3
                changeMap(currentZone.getMap(currentWorldRow, currentWorldCol), manager);
                // Apparition tout en bas de la salle du boss, face à lui
                hero.setPosition(map.getBlock(GameConfiguration.LINE_COUNT - 4, GameConfiguration.COLUMN_COUNT / 2));
                hero.setDirection("UP");
                return; // On arrête la méthode ici, transition réussie !
            }

            // 2. Sortir du Boss (On descend de la 2_3 pour retourner à la 2_2)
            if (currentWorldRow == 2 && currentWorldCol == 5 && line == GameConfiguration.LINE_COUNT - 1) {
                currentWorldRow = 1; // On remonte à la map 2_2
                changeMap(currentZone.getMap(currentWorldRow, currentWorldCol), manager);
                // Retour en bas de la map 2_2, face vers le haut
                hero.setPosition(map.getBlock(GameConfiguration.LINE_COUNT - 2, GameConfiguration.COLUMN_COUNT / 2));
                hero.setDirection("UP");
                return; // On arrête la méthode ici, transition réussie !
            }

            // =======================================================
            // GESTION NORMALE DES TRANSITIONS EXTÉRIEURES
            // =======================================================

            // --- ALLER VERS LE HAUT ---
            if (line == 0 && currentWorldRow > 0 && currentZone.getMap(currentWorldRow - 1, currentWorldCol) != null) {
                currentWorldRow--;
                changeMap(currentZone.getMap(currentWorldRow, currentWorldCol), manager);
                hero.setPosition(map.getBlock(GameConfiguration.LINE_COUNT - 2, col));
                hero.setDirection("UP");

                // --- ALLER VERS LE BAS (Comportement normal) ---
            } else if (line == GameConfiguration.LINE_COUNT - 1 && currentWorldRow < currentZone.getRowCount() - 1 && currentZone.getMap(currentWorldRow + 1, currentWorldCol) != null) {
                currentWorldRow++;
                changeMap(currentZone.getMap(currentWorldRow, currentWorldCol), manager);
                hero.setPosition(map.getBlock(1, col));
                hero.setDirection("DOWN");

                // --- ALLER VERS LA GAUCHE ---
            } else if (col == 0 && currentWorldCol > 0 && currentZone.getMap(currentWorldRow, currentWorldCol - 1) != null) {
                currentWorldCol--;
                changeMap(currentZone.getMap(currentWorldRow, currentWorldCol), manager);
                hero.setPosition(map.getBlock(line, GameConfiguration.COLUMN_COUNT - 2));
                hero.setDirection("LEFT");

                // --- ALLER VERS LA DROITE ---
            } else if (col == GameConfiguration.COLUMN_COUNT - 1 && currentWorldCol < currentZone.getColCount() - 1 && currentZone.getMap(currentWorldRow, currentWorldCol + 1) != null) {
                currentWorldCol++;
                changeMap(currentZone.getMap(currentWorldRow, currentWorldCol), manager);
                hero.setPosition(map.getBlock(line, 1));
                hero.setDirection("RIGHT");

                // --- ENTRER DANS UNE MAISON ---
            } else if (line > 0 && line < GameConfiguration.LINE_COUNT - 1 && col > 0 && col < GameConfiguration.COLUMN_COUNT - 1) {
                savedOutdoorRow = currentWorldRow;
                savedOutdoorCol = currentWorldCol;
                previousOutdoorPosition = map.getBlock(line + 1, col);
                isIndoor = true;

                int targetIndoorRow = 4;
                int targetIndoorCol = -1;

                if (currentWorldRow == 0 && currentWorldCol == 0 && line == 11 && col == 21) targetIndoorCol = 1;
                else if (currentWorldRow == 1 && currentWorldCol == 1) {
                    if (line == 6 && col == 11) targetIndoorCol = 4;
                    else if (line == 2 && col == 19) targetIndoorCol = 3;
                    else if (line == 14 && col == 21) targetIndoorCol = 2;
                }
                else if (currentWorldRow == 1 && currentWorldCol == 3 && line == 4 && col == 8) targetIndoorCol = 5;

                if (targetIndoorCol != -1) {
                    currentWorldRow = targetIndoorRow;
                    currentWorldCol = targetIndoorCol;
                    changeMap(currentZone.getMap(currentWorldRow, currentWorldCol), manager);
                    hero.setPosition(findInteriorSpawn());
                    hero.setDirection("UP");
                } else {
                    isIndoor = false;
                }
            }
        } else {
            // Sortie d'une maison
            isIndoor = false;
            currentWorldRow = savedOutdoorRow;
            currentWorldCol = savedOutdoorCol;
            changeMap(currentZone.getMap(currentWorldRow, currentWorldCol), manager);
            if (previousOutdoorPosition != null) hero.setPosition(previousOutdoorPosition);
            hero.setDirection("DOWN");
        }
    }

    private Block findInteriorSpawn() {
        for (int line = 0; line < GameConfiguration.LINE_COUNT; line++) {
            for (int col = 0; col < GameConfiguration.COLUMN_COUNT; col++) {
                Block b = map.getBlock(line, col);
                if (b.isTeleport() && line > 0) return map.getBlock(line - 1, col);
            }
        }
        return map.getBlock(GameConfiguration.LINE_COUNT / 2, GameConfiguration.COLUMN_COUNT / 2);
    }

    public Map getMap() { return map; }
    public int getCurrentWorldRow() { return currentWorldRow; }
    public int getCurrentWorldCol() { return currentWorldCol; }
}