package engine.map;

import engine.mobile.object.Chest;
import engine.mobile.object.Projectile;

import engine.mobile.entity.Enemy;
import engine.mobile.npc.NPC;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class Map {
    private Block[][] blocks;

    private String biomeType;
    private int lineCount;
    private int columnCount;

    private HashMap<Block, Projectile> spells = new HashMap<Block, Projectile>();

    private ArrayList<NPC> npcs = new ArrayList<>();
    private ArrayList<Enemy> enemies = new ArrayList<>();
    private ArrayList<Projectile> projectiles = new ArrayList<>();
    private ArrayList<Chest> chests = new ArrayList<>();

    public Map(int lineCount, int columnCount) {
        init(lineCount, columnCount);

        for (int lineIndex = 0; lineIndex < lineCount; lineIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                blocks[lineIndex][columnIndex] = new Block(lineIndex, columnIndex);
            }
        }
    }

    private void init(int lineCount, int columnCount) {
        this.lineCount = lineCount;
        this.columnCount = columnCount;

        blocks = new Block[lineCount][columnCount];
    }

    public Block[][] getBlocks() {
        return blocks;
    }

    public int getLineCount(){
        return lineCount;
    }

    public int getColumnCount() {
        return columnCount;
    }

    public Block getBlock(int line, int column) {
        return blocks[line][column];
    }

    public ArrayList<NPC> getNpcs() {
        return npcs;
    }
    public void addNpc(NPC npc) {
        npcs.add(npc);
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    public ArrayList<Chest> getChests() {
        return chests;
    }

    public void addChest(Chest chest){
        chests.add(chest);
    }

    public String getBiomeType() {
        return biomeType;
    }

    public void setBiomeType(String biomeType) {
        this.biomeType = biomeType;
    }
}
