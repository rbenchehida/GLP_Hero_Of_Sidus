package gui;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import config.GameConfiguration;
import engine.process.GameBuilder;
import engine.process.MobileInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import engine.map.Map;

public class MainGUI extends JFrame implements Runnable{

    private static final long serialVersionUID = 1L;

    private Map map;

    private final static Dimension preferredSize = new Dimension(GameConfiguration.WINDOW_WIDTH, GameConfiguration.WINDOW_HEIGHT);

    private MobileInterface manager;

    private GameDisplay dashboard;

    public MainGUI(String title) {
        super(title);
        init();
    }

    private void init(){

        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());

        KeyControls keyControls = new KeyControls();
        JTextField textField = new JTextField();
        textField.addKeyListener(keyControls);
        contentPane.add(textField, BorderLayout.SOUTH);

        map = GameBuilder.buildMap();
        manager = GameBuilder.buildInitMobile(map);
        dashboard = new GameDisplay(map, manager);

        MouseControls mouseControls = new MouseControls();
        dashboard.addMouseListener(mouseControls);

        dashboard.setPreferredSize(preferredSize);
        contentPane.add(dashboard, BorderLayout.CENTER);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setVisible(true);
        setPreferredSize(preferredSize);
        setResizable(false);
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

    private class KeyControls implements KeyListener {

        @Override
        public void keyPressed(KeyEvent event) {
            char keyChar = event.getKeyChar();
            switch (keyChar) {

                case 'q':
                    manager.moveLeftHero();
                    break;
                case 'd':
                    manager.moveRightHero();
                    break;
                case 'z':
                    manager.moveUpHero();
                    break;
                case 's':
                    manager.moveDownHero();
                    break;
                default:
                    break;
            }
        }

        @Override
        public void keyTyped(KeyEvent e) {

        }

        @Override
        public void keyReleased(KeyEvent e) {

        }
    }

    private class MouseControls implements MouseListener {

        @Override
        public void mouseClicked(MouseEvent e) {
            manager.generateSpells();
        }

        @Override
        public void mousePressed(MouseEvent e) {

        }

        @Override
        public void mouseReleased(MouseEvent e) {

        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }

        @Override
        public void mouseExited(MouseEvent e) {

        }
    }
}

