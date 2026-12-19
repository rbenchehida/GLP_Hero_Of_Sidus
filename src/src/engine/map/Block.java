package engine.map;

import java.io.Serializable;
import java.util.Arrays;

public class Block implements Serializable {
    private static final long serialVersionUID = 1L;
    private int line;
    private int column;
    private boolean isCollision;
    private boolean isTeleport = false;
    private int[] layers;

    public Block(int line, int column){
        this(line, column, 0, false);
    }

    public Block(int line, int column, int type) {
        this(line, column, type, false);
    }

    public Block(int line, int column, int type, boolean isCollision) {
        this.line = line;
        this.column = column;
        this.isCollision = isCollision;
        this.layers = new int[5]; // Initialisation des 5 couches
    }

    public void setLayer(int layerIndex, int tileId) {
        if (layerIndex >= 0 && layerIndex < layers.length) {
            this.layers[layerIndex] = tileId;
        }
    }

    public int getLayer(int layerIndex) {
        if (layerIndex >= 0 && layerIndex < layers.length) {
            return this.layers[layerIndex];
        }
        return 0;
    }

    public int getLine() { return line; }
    public int getColumn() { return column; }
    public boolean getCollision() { return isCollision; }
    public void setCollision(boolean isCollision) { this.isCollision = isCollision; }
    public boolean isTeleport() {return isTeleport; }
    public void setTeleport(boolean teleport) {this.isTeleport = teleport;}

    @Override
    public String toString() {
        return "Block{" +
                "line=" + line +
                ", column=" + column +
                ", isCollision=" + isCollision +
                ", isTeleport=" + isTeleport +
                ", layers=" + Arrays.toString(layers) +
                '}';
    }
}