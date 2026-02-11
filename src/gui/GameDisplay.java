package gui;

import engine.map.Map;
import engine.process.MobileInterface;

public class GameDisplay {

    private static final long serialVersionUID = 1L;

    private Map map;
    private MobileInterface manager;
    private PaintStrategy paintStrategy = new PaintStrategy();

    public GameDisplay(Map map, MobileInterface manager) {
        this.map = map;
        this.manager = manager;
    }


}
