package gui;

import config.GameConfiguration;
import engine.map.Map;
import engine.process.MobileInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;

public class MainGUI {
    private class KeyControls implements KeyListener(){

    }
import config.GameConfiguration;
import engine.process.MobileInterface;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class MainGUI extends JFrame implements Runnable{

    private Map map;

    private final static Dimension preferredSize = new Dimension(GameConfiguration.WINDOW_WIDTH, GameConfiguration.WINDOW_HEIGHT);

    private MobileInterface manager;

    private GameDisplay dashboard;

    public MainGUI(String title) {
        super(title);
        init();
    }

    private void init(){

    }



    @Override
    public void run() {
        while(true){
            try{
                Thread.sleep(GameConfiguration.GAME_SPEED);
            } catch (InterruptedException e) {
                System.err.println(e.getMessage());
            }

            manager.nextRound();
            dashboard.repaint();
        }
    }


}

