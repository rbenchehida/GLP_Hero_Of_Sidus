package gui.menu;

import engine.data.core.Stats;
import engine.data.item.Item;
import engine.mobile.entity.Hero;

import java.awt.*;
import java.util.List;

public class InventoryMenu {

    private static final Color OVERLAY = new Color(0, 0, 0, 200);

    private static final Font TITLE_FONT = new Font("Monospaced", Font.BOLD, 30);
    private static final Font SECTION_FONT = new Font("Monospaced", Font.BOLD, 22);
    private static final Font TEXT_FONT = new Font("Monospaced", Font.BOLD, 18);

    private static final int ITEM_HEIGHT = 30;

    public void draw(Graphics g, Hero hero, int cursorIndex, int width, int height) {

        g.setColor(OVERLAY);
        g.fillRect(0, 0, width, height);

        int padX = 100;
        int padY = 50;

        int boxW = width - padX * 2;
        int boxH = height - padY * 2;

        drawWindow(g, padX, padY, boxW, boxH);
        drawTitle(g, padX, padY);

        int startY = padY + 100;

        // zone gauche et droite
        int leftX = padX + 20;
        int rightX = padX + boxW / 2 + 20;

        drawStats(g, hero, leftX, startY);
        drawEquipment(g, hero, leftX, startY);
        drawInventory(g, hero, cursorIndex, rightX, startY, boxW, padX, padY, boxH);

        drawControls(g, padX, padY, boxH, boxW);
    }

    // ================= WINDOW =================

    private void drawWindow(Graphics g, int x, int y, int w, int h) {

        g.setColor(new Color(40, 30, 20));
        g.fillRect(x, y, w, h);

        g.setColor(Color.WHITE);
        g.drawRect(x, y, w, h);
        g.drawRect(x + 2, y + 2, w - 4, h - 4);
    }

    private void drawTitle(Graphics g, int x, int y) {
        g.setFont(TITLE_FONT);
        g.setColor(Color.ORANGE);
        g.drawString("INVENTAIRE & STATISTIQUES", x + 20, y + 40);
    }

    // ================= STATS =================

    private void drawStats(Graphics g, Hero hero, int x, int y) {

        Stats stats = hero.getStats();

        g.setFont(SECTION_FONT);
        g.setColor(Color.YELLOW);
        g.drawString("- STATISTIQUES -", x, y);

        g.setFont(TEXT_FONT);
        g.setColor(Color.WHITE);

        g.drawString("PV      : " + stats.getHp() + " / " + stats.getMaxHp(), x, y + 35);
        g.drawString("Mana    : " + stats.getMp() + " / " + stats.getMaxMp(), x, y + 65);
        g.drawString("Attaque : " + stats.getAttack(), x, y + 95);
        g.drawString("Défense : " + stats.getDefense(), x, y + 125);
    }

    // ================= EQUIPMENT =================

    private void drawEquipment(Graphics g, Hero hero, int x, int y) {

        g.setFont(SECTION_FONT);
        g.setColor(Color.YELLOW);
        g.drawString("- EQUIPEMENT -", x, y + 185);

        g.setFont(TEXT_FONT);
        g.setColor(Color.LIGHT_GRAY);

        String weapon = hero.getEquipment().getCurrentWeapon().getName();
        String armor = hero.getEquipment().getCurrentArmor() != null
                ? hero.getEquipment().getCurrentArmor().getName()
                : "Vêtements";

        g.drawString("Arme   : " + weapon, x, y + 220);
        g.drawString("Armure : " + armor, x, y + 250);
    }

    // ================= INVENTORY =================

    private void drawInventory(Graphics g, Hero hero, int cursor,
                               int x, int y, int boxW,
                               int padX, int padY, int boxH) {

        List<Item> items = hero.getInventory().getItems();

        g.setFont(SECTION_FONT);
        g.setColor(Color.YELLOW);
        g.drawString("- SAC A DOS -", x, y);

        int itemsTop = y + 40;
        int itemsBottom = padY + boxH - 60;

        int itemsHeight = itemsBottom - itemsTop;
        int maxVisible = itemsHeight / ITEM_HEIGHT;

        if (items.isEmpty()) {
            g.setColor(Color.GRAY);
            g.setFont(TEXT_FONT);
            g.drawString("Votre sac est vide.", x, itemsTop + 30);
            return;
        }

        cursor = Math.max(0, Math.min(cursor, items.size() - 1));

        int start = Math.max(0, cursor - maxVisible + 1);
        int end = Math.min(items.size(), start + maxVisible);

        for (int i = start; i < end; i++) {

            Item item = items.get(i);
            int indexInView = i - start;

            int itemY = itemsTop + (indexInView * ITEM_HEIGHT);

            if (i == cursor) {
                g.setColor(Color.ORANGE);
                g.drawString("> " + item.getName() + " (" + item.getPrice() + " Or)", x - 20, itemY);
            } else {
                g.setColor(Color.WHITE);
                g.drawString(item.getName() + " (" + item.getPrice() + " Or)", x, itemY);
            }
        }
    }

    // ================= CONTROLS =================

    private void drawControls(Graphics g, int x, int y, int h, int w) {

        String text =
                "[Haut/Bas] Naviguer | [Espace] Utiliser/Equiper | [I / Echap] Quitter";

        g.setFont(new Font("Monospaced", Font.ITALIC, 16));
        g.setColor(Color.LIGHT_GRAY);

        FontMetrics fm = g.getFontMetrics();

        if (fm.stringWidth(text) > w - 40) {
            text = "[Haut/Bas] Naviguer | [Espace] Utiliser | [Echap]";
        }

        g.drawString(text, x + 20, y + h - 20);
    }
}