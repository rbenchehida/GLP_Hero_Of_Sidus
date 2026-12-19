package gui;

import config.GameConfiguration;
import controller.KeyboardController;
import controller.MouseController;
import engine.process.builder.GameBuilder;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;

import engine.map.Map;
import engine.process.manager.MobileElementManager;
import engine.process.manager.SoundManager;
import gui.menu.GameOverMenu;
import gui.menu.MainMenu;
import gui.menu.PauseMenu;
import gui.menu.VictoryMenu;
import log.LoggerUtility;
import org.apache.log4j.Logger;

public class MainGUI extends JFrame implements Runnable{

    private int currentState = GameConfiguration.MENU_STATE;

    private static final long serialVersionUID = 1L;

    private Map map;
    private final static Dimension preferredSize = new Dimension(GameConfiguration.WINDOW_WIDTH, GameConfiguration.WINDOW_HEIGHT);
    private MobileElementManager manager;

    private GameDisplay dashboard;
    private MainMenu mainMenu;

    private static final Logger log = LoggerUtility.getLogger(MainMenu.class,"html");

    public MainGUI(String title) {
        super(title);
        init();
    }

    private void init(){
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());

        manager = GameBuilder.buildInitMobile();

        this.map = manager.getMap();

        dashboard = new GameDisplay(map, manager);
        dashboard.addKeyListener(new KeyboardController(manager));
        dashboard.addMouseListener(new MouseController(manager));

        Dimension dynamicSize = new Dimension(GameConfiguration.WINDOW_WIDTH, GameConfiguration.WINDOW_HEIGHT);
        dashboard.setPreferredSize(dynamicSize);
        dashboard.setFocusable(true);
        dashboard.requestFocusInWindow();

        mainMenu = new MainMenu(this);
        mainMenu.setPreferredSize(dynamicSize);

        contentPane.add(mainMenu, BorderLayout.CENTER);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
    }

    public void showGame() {
        Container contentPane = getContentPane();
        contentPane.removeAll();
        contentPane.add(dashboard, BorderLayout.CENTER);
        contentPane.revalidate();
        contentPane.repaint();
        dashboard.clearMessageLog();
        dashboard.requestFocusInWindow();
        currentState = GameConfiguration.PLAYING_STATE;
        manager.setCurrentState(GameConfiguration.PLAYING_STATE);

        SoundManager.getInstance().playMusic(0,0.5f);
    }

    public void showMainMenu() {
        Container contentPane = getContentPane();
        contentPane.removeAll();
        contentPane.add(mainMenu, BorderLayout.CENTER);
        contentPane.revalidate();
        contentPane.repaint();
        currentState = GameConfiguration.MENU_STATE;
    }

    public void showGameOver() {
        Container contentPane = getContentPane();
        contentPane.removeAll();
        contentPane.add(new GameOverMenu(this), BorderLayout.CENTER);
        contentPane.revalidate();
        contentPane.repaint();
        currentState = GameConfiguration.GAMEOVER_STATE;
    }

    public void showVictory() {
        Container contentPane = getContentPane();
        contentPane.removeAll();
        contentPane.add(new VictoryMenu(this), BorderLayout.CENTER);
        contentPane.revalidate();
        contentPane.repaint();
        currentState = GameConfiguration.VICTORY_STATE;
        SoundManager.getInstance().stopMusic();
    }

    public void showPauseMenu() {
        Container contentPane = getContentPane();
        contentPane.removeAll();
        contentPane.add(new PauseMenu(this), BorderLayout.CENTER);
        contentPane.revalidate();
        contentPane.repaint();
        currentState = GameConfiguration.PAUSED_STATE;
        SoundManager.getInstance().stopMusic();
    }

    public void resumeGame() {
        currentState = GameConfiguration.PLAYING_STATE;
        manager.setCurrentState(GameConfiguration.PLAYING_STATE);
        showGame();
    }

    @Override
    public void run() {
        int frameCount = 0;
        int framesPerTick = GameConfiguration.FPS / GameConfiguration.UPS;

        while (true) {
            try {
                Thread.sleep(GameConfiguration.GAME_SPEED);
            } catch (InterruptedException e) {
                log.error(e.getMessage());
            }

            // 1. GESTION DES CONDITIONS DE FIN (DÉFAITE OU VICTOIRE)
            if (currentState == GameConfiguration.PLAYING_STATE) {
                // Vérification de la mort du héros (Défaite)
                if (manager.getHero().isDead()) {
                    showGameOver();
                }

                // Vérification de la mort du boss final (Victoire)
                if (manager.isFinalBossDefeated()) {
                    showVictory();
                }
            }

            // 2. GESTION DES TRANSITIONS D'ÉTAT
            // Passage auto en menu de pause si le manager est en pause
            if (currentState == GameConfiguration.PLAYING_STATE && manager.getCurrentState() == GameConfiguration.PAUSED_STATE) {
                currentState = GameConfiguration.PAUSED_STATE;
                showPauseMenu();
            }

            // Gestion auto de l'état de dialogue
            if (currentState == GameConfiguration.PLAYING_STATE && manager.getCurrentInteractingNPC() != null) {
                currentState = GameConfiguration.DIALOGUE_STATE;
            }

            // Retour au jeu si le dialogue est terminé
            if (currentState == GameConfiguration.DIALOGUE_STATE && manager.getCurrentInteractingNPC() == null) {
                currentState = GameConfiguration.PLAYING_STATE;
            }

            // 3. MISE À JOUR ET RENDU (Seulement si on est dans un état "actif")
            if (currentState == GameConfiguration.PLAYING_STATE ||
                    currentState == GameConfiguration.DIALOGUE_STATE ||
                    currentState == GameConfiguration.SHOP_STATE) {

                dashboard.setMap(manager.getMap());
                dashboard.repaint();

                // Logique de mise à jour du moteur (Uniquement en mode JEU)
                if (currentState == GameConfiguration.PLAYING_STATE) {
                    manager.updateVisuals();
                    frameCount++;

                    // On déclenche un tour de jeu (IA, déplacements ennemis, etc.) selon les UPS configurés
                    if (frameCount >= framesPerTick) {
                        manager.nextRound();
                        frameCount = 0;
                    }
                }
            }
        }
    }

    public void prepareNewGame() {
        // On demande au Builder de recréer un moteur tout neuf
        this.manager = GameBuilder.buildInitMobile();

        // On met à jour l'affichage avec ce nouveau manager
        this.dashboard.setManager(this.manager);

        this.dashboard.clearMessageLog();
        for (KeyListener keyListener : this.dashboard.getKeyListeners()) {
            this.dashboard.removeKeyListener(keyListener);
        }
        for (MouseListener mouseListener : this.dashboard.getMouseListeners()) {
            this.dashboard.removeMouseListener(mouseListener);
        }

        this.dashboard.addKeyListener(new KeyboardController(this.manager));
        this.dashboard.addMouseListener(new MouseController(this.manager));
    }

    public MobileElementManager getManager() {
        return manager;
    }
}