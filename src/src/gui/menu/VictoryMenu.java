package gui.menu;

import gui.MainGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VictoryMenu extends JPanel {

    private MainGUI parentFrame;
    private JPanel buttonBox;
    private JLabel titleLabel;

    public VictoryMenu(MainGUI parentFrame) {
        this.parentFrame = parentFrame;
        init();
    }

    public void init() {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // Titre de victoire
        titleLabel = new JLabel("VICTOIRE !", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 80));
        titleLabel.setForeground(Color.YELLOW); // Jaune pour la victoire
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 0, 80, 0));
        add(titleLabel, BorderLayout.NORTH);

        buttonBox = new JPanel();
        buttonBox.setBackground(Color.BLACK);
        showVictoryButtons();

        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setBackground(Color.BLACK);
        centerContainer.add(buttonBox);

        add(centerContainer, BorderLayout.CENTER);
    }

    private void showVictoryButtons() {
        buttonBox.removeAll();

        JButton menuButton = new JButton("Menu Principal");
        JButton quitButton = new JButton("Quitter le jeu");

        styleButton(menuButton);
        styleButton(quitButton);

        menuButton.addActionListener(new MenuAction());
        quitButton.addActionListener(new QuitAction());

        buttonBox.setLayout(new GridLayout(2, 1, 0, 20));
        buttonBox.add(menuButton);
        buttonBox.add(quitButton);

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
        button.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 2));
    }

    private class MenuAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) { parentFrame.showMainMenu(); }
    }

    private class QuitAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) { System.exit(0); }
    }
}