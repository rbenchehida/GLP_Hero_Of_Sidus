package gui.menu;

import engine.mobile.entity.Hero;
import engine.process.manager.QuestManager;
import engine.process.manager.SaveManager;
import gui.MainGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameOverMenu extends JPanel {

    private MainGUI parentFrame;
    private JPanel buttonBox;
    private JLabel titleLabel;

    public GameOverMenu(MainGUI parentFrame) {
        this.parentFrame = parentFrame;
        init();
    }

    public void init() {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        titleLabel = new JLabel("GAME OVER", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 80));
        titleLabel.setForeground(Color.RED);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 0, 80, 0));
        add(titleLabel, BorderLayout.NORTH);

        buttonBox = new JPanel();
        buttonBox.setBackground(Color.BLACK);
        showGameOverButtons();

        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setBackground(Color.BLACK);
        centerContainer.add(buttonBox);

        add(centerContainer, BorderLayout.CENTER);
    }

    private void showGameOverButtons() {
        buttonBox.removeAll();
        titleLabel.setText("GAME OVER");

        JButton loadButton = new JButton("Charger au point de contrôle");
        JButton menuButton = new JButton("Menu Principal");
        JButton quitButton = new JButton("Quitter le jeu");

        styleButton(loadButton);
        styleButton(menuButton);
        styleButton(quitButton);

        loadButton.addActionListener(new ShowLoadMenuAction());
        menuButton.addActionListener(new MenuAction());
        quitButton.addActionListener(new QuitAction());

        buttonBox.setLayout(new GridLayout(3, 1, 0, 20));
        buttonBox.add(loadButton);
        buttonBox.add(menuButton);
        buttonBox.add(quitButton);

        buttonBox.revalidate();
        buttonBox.repaint();
    }

    private void showLoadSlots() {
        buttonBox.removeAll();
        titleLabel.setText("CHOISIR UNE SAUVEGARDE");

        for (int i = 1; i <= 3; i++) {
            String info = SaveManager.getSlotPreview(i);
            JButton slotButton = new JButton("Fichier " + i + " : " + info);
            styleButton(slotButton);
            slotButton.addActionListener(new LoadSlotAction(i));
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

    private void styleButton(JButton button) {
        button.setPreferredSize(new Dimension(500, 50));
        button.setBackground(Color.DARK_GRAY);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Monospaced", Font.BOLD, 22));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
    }

    // ========================================================================
    // CLASSES INTERNES (ACTIONS)
    // ========================================================================

    private class ShowLoadMenuAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) { showLoadSlots(); }
    }

    private class MenuAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) { parentFrame.showMainMenu(); }
    }

    private class QuitAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) { System.exit(0); }
    }

    private class BackAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) { showGameOverButtons(); }
    }

    private class LoadSlotAction implements ActionListener {
        private int slot;
        public LoadSlotAction(int slot) { this.slot = slot; }

        @Override
        public void actionPerformed(ActionEvent e) {
            Object[] data = SaveManager.loadGameAtCheckpoint(slot);

            if (data != null) {
                Hero loadedHero = (Hero) data[0];

                // On injecte les données dans le manager
                parentFrame.getManager().setHero(loadedHero);
                parentFrame.getManager().setQuestManager((QuestManager) data[1]);

                // On force le chargement de la bonne map de respawn
                parentFrame.getManager().loadSavedMap(loadedHero.getSavedWorldRow(), loadedHero.getSavedWorldCol());

                // On relance le jeu directement
                parentFrame.showGame();
            } else {
                JOptionPane.showMessageDialog(null, "Ce fichier de sauvegarde est vide !", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}