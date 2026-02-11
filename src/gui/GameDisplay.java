package gui;

import engine.map.Map;
import engine.mobile.Enemy;
import engine.mobile.Hero;
import engine.process.MobileInterface;
import engine.mobile.Spell;

import javax.swing.*;
import java.awt.*;

public class GameDisplay extends JPanel {

    private static final long serialVersionUID = 1L;

    private Map map;
    private MobileInterface manager;
    private PaintStrategy paintStrategy = new PaintStrategy();

    public GameDisplay(Map map, MobileInterface manager) {
        this.map = map;
        this.manager = manager;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        paintStrategy.paint(map, g);

        Hero hero = manager.getHero();
        paintStrategy.paint(hero, g);

        Enemy enemy = manager.getEnemy();
        paintStrategy.paint(enemy, g);

        for(Spell spell : manager.getSpells()){
            paintStrategy.paint(spell, g);
        }
    }
}
