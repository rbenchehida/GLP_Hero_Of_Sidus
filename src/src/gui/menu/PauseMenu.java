package gui.menu;

import engine.process.manager.SaveManager;
import engine.process.manager.SoundManager;
import gui.MainGUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PauseMenu extends JPanel {
    private MainGUI parentFrame;
    private JPanel buttonBox;
    private JLabel titleLabel;

    public PauseMenu(MainGUI parentFrame) {
        this.parentFrame = parentFrame;
        init();
    }

    public void init() {
        setLayout(new BorderLayout());
        setBackground(new Color(30, 30, 30));

        titleLabel = new JLabel("PAUSE", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 80));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(80, 0, 50, 0));
        add(titleLabel, BorderLayout.NORTH);

        buttonBox = new JPanel();
        buttonBox.setBackground(new Color(30, 30, 30));
        showPauseButtons();

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(new Color(30, 30, 30));
        center.add(buttonBox);
        add(center, BorderLayout.CENTER);
    }

    private void showPauseButtons() {
        buttonBox.removeAll();
        titleLabel.setText("PAUSE");

        JButton resume = new JButton("Reprendre");
        JButton save = new JButton("Sauvegarder");
        JButton options = new JButton("Options");
        JButton menu = new JButton("Quitter");

        styleButton(resume);
        styleButton(save);
        styleButton(options);
        styleButton(menu);

        resume.addActionListener(new ResumeAction());
        save.addActionListener(new ShowSaveMenuAction());
        options.addActionListener(new ShowOptionsAction());
        menu.addActionListener(new QuitToMenuAction());

        buttonBox.setLayout(new GridLayout(4, 1, 0, 20));
        buttonBox.add(resume);
        buttonBox.add(save);
        buttonBox.add(options);
        buttonBox.add(menu);
        buttonBox.revalidate();
        buttonBox.repaint();
    }

    private void showSaveSlots() {
        buttonBox.removeAll();
        titleLabel.setText("CHOISIR UN SLOT");

        for (int i = 1; i <= 3; i++) {
            String info = SaveManager.getSlotPreview(i);
            JButton btn = new JButton("Fichier " + i + " : " + info);
            styleButton(btn);
            btn.addActionListener(new SaveSlotAction(i));
            buttonBox.add(btn);
        }

        JButton back = new JButton("Retour");
        styleButton(back);
        back.addActionListener(new BackToPauseAction());
        buttonBox.add(back);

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
        backBtn.addActionListener(new BackToPauseAction());

        buttonBox.setLayout(new GridLayout(3, 1, 0, 20));
        buttonBox.add(musicBtn);
        buttonBox.add(sfxBtn);
        buttonBox.add(backBtn);

        buttonBox.revalidate();
        buttonBox.repaint();
    }

    private void styleButton(JButton b) {
        b.setPreferredSize(new Dimension(550, 50));
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Monospaced", Font.BOLD, 20));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ========================================================================
    // CLASSES INTERNES (ACTIONS)
    // ========================================================================

    private class ResumeAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { parentFrame.resumeGame(); }
    }

    private class ShowSaveMenuAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { showSaveSlots(); }
    }

    private class ShowOptionsAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { showOptions(); }
    }

    private class QuitToMenuAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { parentFrame.showMainMenu(); }
    }

    private class BackToPauseAction implements ActionListener {
        public void actionPerformed(ActionEvent e) { showPauseButtons(); }
    }

    private class ToggleMusicAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            SoundManager sm = SoundManager.getInstance();
            boolean isEnabled = sm.isMusicEnabled();
            sm.setMusicEnabled(!isEnabled);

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

            JButton btn = (JButton) e.getSource();
            btn.setText("Bruitages : " + (!isEnabled ? "ON" : "OFF"));

            if (!isEnabled) {
                sm.playSFX(3);
            }
        }
    }

    private class SaveSlotAction implements ActionListener {
        private int slot;
        public SaveSlotAction(int slot) { this.slot = slot; }

        public void actionPerformed(ActionEvent e) {
            SaveManager.saveGame(parentFrame.getManager().getHero(), parentFrame.getManager().getQuestManager(), slot);
            JOptionPane.showMessageDialog(null, "Partie sauvegardée dans le slot " + slot, "Sauvegarde", JOptionPane.INFORMATION_MESSAGE);
            parentFrame.resumeGame();
        }
    }
}