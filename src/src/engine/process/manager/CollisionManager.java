package engine.process.manager;

import config.GameConfiguration;
import engine.map.Map;
import engine.mobile.entity.Enemy;
import engine.mobile.entity.MobileElement;
import engine.mobile.npc.NPC;
import engine.mobile.object.Chest;

import java.util.List;

public class CollisionManager {

    private CollisionManager(){}

    /**
     * Vérifie si un Block spécifique est un obstacle (Mur, Eau, etc.)
     */
    public static boolean isBlockSolid(Map map, int line, int col) {
        if (line < 0 || line >= GameConfiguration.LINE_COUNT || col < 0 || col >= GameConfiguration.COLUMN_COUNT) {
            return true;
        }
        return map.getBlock(line, col).getCollision();
    }

    /**
     * Vérifie si la position visée contient un PNJ avec lequel on va interagir
     */
    public static NPC checkNPCCollision(int targetLine, int targetCol, List<NPC> npcs) {
        for (NPC npc : npcs) {
            if (npc.getPosition().getLine() == targetLine && npc.getPosition().getColumn() == targetCol) {
                return npc;
            }
        }
        return null;
    }

    /**
     * Vérifie si la position visée contient un Coffre
     */
    public static Chest checkChestCollision(int targetLine, int targetCol, List<Chest> chests) {
        for (Chest chest : chests) {
            if (chest.getPosition().getLine() == targetLine && chest.getPosition().getColumn() == targetCol) {
                return chest;
            }
        }
        return null;
    }

    /**
     * Empêche deux entités de se superposer (ex: le héros rentre dans un monstre)
     */
    public static boolean hasEntityCollision(int targetLine, int targetCol, List<Enemy> enemies, MobileElement elementToIgnore) {
        for (Enemy enemy : enemies) {
            if (enemy == elementToIgnore) continue;

            int size  = enemy.getHitboxSize();
            int eLine = enemy.getPosition().getLine();
            int eCol  = enemy.getPosition().getColumn();

            if (targetLine >= eLine && targetLine < eLine + size &&
                    targetCol  >= eCol  && targetCol  < eCol  + size) {
                return true;
            }
        }
        return false;
    }
}