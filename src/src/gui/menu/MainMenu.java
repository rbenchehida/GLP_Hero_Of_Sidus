package gui.menu;

import engine.mobile.entity.Hero;
import engine.process.manager.QuestManager;
import engine.process.manager.SaveManager;
import engine.process.manager.SoundManager;
import gui.MainGUI;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu extends JPanel {
    private MainGUI parentFrame;
    private JPanel buttonBox;
    private JLabel titleLabel;

    private static final Logger log = LoggerUtility.getLogger(MainMenu.class,"html");

    public MainMenu(MainGUI parentFrame) {
        this.parentFrame = parentFrame;
        init();
    }

    public void init() {
        setLayout(new BorderLayout());
        setBackground(Color.DARK_GRAY);

        titleLabel = new JLabel("Hero Of Sidus", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 60));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 0, 80, 0));
        add(titleLabel, BorderLayout.NORTH);

        buttonBox = new JPanel();
        buttonBox.setBackground(Color.DARK_GRAY);
        showMainMenuButtons();

        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setBackground(Color.DARK_GRAY);
        centerContainer.add(buttonBox);
        add(centerContainer, BorderLayout.CENTER);
    }

    private void showMainMenuButtons() {
        buttonBox.removeAll();
        titleLabel.setText("Hero Of Sidus");

        JButton playButton = new JButton("Jouer");
        JButton optionsButton = new JButton("Options");
        JButton quitButton = new JButton("Quitter");

        styleButton(playButton);
        styleButton(optionsButton);
        styleButton(quitButton);

        playButton.addActionListener(new PlayAction());
        optionsButton.addActionListener(new OptionsAction());
        quitButton.addActionListener(new QuitAction());

        buttonBox.setLayout(new GridLayout(3, 1, 0, 20));
        buttonBox.add(playButton);
        buttonBox.add(optionsButton);
        buttonBox.add(quitButton);

        buttonBox.revalidate();
        buttonBox.repaint();
    }

    private void showSlotSelection() {
        buttonBox.removeAll();
        titleLabel.setText("CHOISIR UN FICHIER");

        for (int i = 1; i <= 3; i++) {
            String info = SaveManager.getSlotPreview(i);
            JButton slotButton = new JButton("Fichier " + i + " : " + info);
            styleButton(slotButton);
            slotButton.addActionListener(new SlotSelectAction(i));
            buttonBox.add(slotButton);
        }

        JButton backButton = new JButton("Retour");
        styleButton(backButton);
        backButton.addActionListener(new BackAction());
        buttonBox.add(backButton);

        buttonBox.setLayout(new GridLayout(4, 1, 0, 20));
        buttonBox.revalidate();
        buttonBox.repaint();
    }

    private void showOptions() {
        buttonBox.removeAll();
        titleLabel.setText("OPTIONS");

        SoundManager sm = SoundManager.getInstance();
        JButton musicBtn = new JButton("Musique : " + (sm.isMusicEnabled() ? "ON" : "OFF"));
        JButton sfxBtn = new JButton("Bruitages : " + (sm.isSfxEnabled() ? "ON" : "OFF"));
        JButton backBtn = new JButton("Retour");

        styleButton(musicBtn);
        styleButton(sfxBtn);
        styleButton(backBtn);

        musicBtn.addActionListener(new ToggleMusicAction());
        sfxBtn.addActionListener(new ToggleSfxAction());
        backBtn.addActionListener(new BackAction());

        buttonBox.setLayout(new GridLayout(3, 1, 0, 20));
        buttonBox.add(musicBtn);
        buttonBox.add(sfxBtn);
        buttonBox.add(backBtn);

        buttonBox.revalidate();
        buttonBox.repaint();
    }

    private void styleButton(JButton button) {
        button.setPreferredSize(new Dimension(500, 50));
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Monospaced", Font.BOLD, 20));
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
    }

    // --- CLASSES INTERNES ---
    private class PlayAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { showSlotSelection(); }
    }

    private class OptionsAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { showOptions(); }
    }

    private class QuitAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { System.exit(0); }
    }

    private class BackAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { showMainMenuButtons(); }
    }

    private class ToggleMusicAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            SoundManager sm = SoundManager.getInstance();
            boolean isEnabled = sm.isMusicEnabled();
            sm.setMusicEnabled(!isEnabled);

            // Récupère proprement le bouton cliqué pour changer son texte
            JButton btn = (JButton) e.getSource();
            btn.setText("Musique : " + (!isEnabled ? "ON" : "OFF"));

            if (!isEnabled && sm.isSfxEnabled()) {
                sm.playSFX(3);
            }
        }
    }

    private class ToggleSfxAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            SoundManager sm = SoundManager.getInstance();
            boolean isEnabled = sm.isSfxEnabled();
            sm.setSfxEnabled(!isEnabled);

            // Récupère proprement le bouton cliqué pour changer son texte
            JButton btn = (JButton) e.getSource();
            btn.setText("Bruitages : " + (!isEnabled ? "ON" : "OFF"));

            if (!isEnabled) {
                sm.playSFX(3);
            }
        }
    }

    private class SlotSelectAction implements ActionListener {
        private int slot;
        public SlotSelectAction(int slot) { this.slot = slot; }

        @Override
        public void actionPerformed(ActionEvent e) {
            Object[] data = SaveManager.loadGame(slot);

            if (data != null) {
                Hero loadedHero = (Hero) data[0];
                parentFrame.getManager().setHero(loadedHero);
                parentFrame.getManager().setQuestManager((QuestManager) data[1]);
                parentFrame.getManager().loadSavedMap(loadedHero.getSavedWorldRow(), loadedHero.getSavedWorldCol());
                log.info("Fichier " + slot + " chargé.");
            } else {
                parentFrame.prepareNewGame();
                log.info("Nouveau départ sur le Fichier " + slot);
            }

            parentFrame.showGame();
        }
    }
}