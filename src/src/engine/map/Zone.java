package engine.map;

public class Zone {
    private String name;
    private Map[][] maps;

    public Zone(String name, int rows, int cols) {
        this.name = name;
        this.maps = new Map[rows][cols];
    }

    public void setMap(int row, int col, Map map) {
        this.maps[row][col] = map;
    }

    public Map getMap(int row, int col) {
        if (row >= 0 && row < maps.length && col >= 0 && col < maps[0].length) {
            return maps[row][col];
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public int getRowCount() {
        return maps.length;
    }

    public int getColCount() {
        return maps[0].length;
    }
}