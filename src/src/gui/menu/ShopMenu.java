package gui.menu;

import engine.data.item.Item;
import engine.mobile.npc.Merchant;
import engine.process.manager.MobileElementManager;
import engine.process.manager.ShopManager;

import java.awt.*;
import java.util.List;

public class ShopMenu {

    private static final Color OVERLAY = new Color(0, 0, 0, 150);

    private static final Font TITLE_FONT = new Font("Monospaced", Font.BOLD, 26);
    private static final Font TAB_FONT = new Font("Monospaced", Font.BOLD, 22);
    private static final Font ITEM_FONT = new Font("Monospaced", Font.BOLD, 20);

    private static final int ITEM_HEIGHT = 40;

    public void draw(Graphics g, MobileElementManager manager, int width, int height) {

        Merchant merchant = (Merchant) manager.getCurrentInteractingNPC();
        ShopManager shopManager = manager.getShopManager();

        int mode = shopManager.getShopMode();
        int cursor = shopManager.getShopCursorIndex();

        List<Item> stock = (mode == 0)
                ? merchant.getStocks()
                : manager.getHero().getInventory().getItems();

        int padX = 100, padY = 40;
        int boxW = width - padX * 2;
        int boxH = height - 220;

        drawBackground(g, width, height);
        drawWindow(g, padX, padY, boxW, boxH);

        drawHeader(g, merchant, manager, padX, padY, boxW);
        drawTabs(g, mode, padX, padY);

        // zone items protégée
        int itemsTop = padY + 140;
        int itemsBottom = padY + boxH - 60;

        drawItems(g, stock, mode, cursor, padX, boxW, itemsTop, itemsBottom);

        if (shopManager.isConfirmingTransaction()) {
            drawConfirmPopup(g, stock, cursor, mode, padX, padY, boxW, boxH);
        }

        drawControls(g, padX, padY, boxH, boxW);
    }

    // ================= BACKGROUND =================

    private void drawBackground(Graphics g, int width, int height) {
        g.setColor(OVERLAY);
        g.fillRect(0, 0, width, height);
    }

    private void drawWindow(Graphics g, int x, int y, int w, int h) {
        g.setColor(new Color(20, 20, 50, 240));
        g.fillRect(x, y, w, h);

        g.setColor(Color.WHITE);
        g.drawRect(x, y, w, h);
        g.drawRect(x + 2, y + 2, w - 4, h - 4);
    }

    // ================= HEADER =================

    private void drawHeader(Graphics g, Merchant merchant,
                            MobileElementManager manager,
                            int x, int y, int w) {

        g.setFont(TITLE_FONT);
        g.setColor(Color.CYAN);
        g.drawString("BOUTIQUE DE " + merchant.getName().toUpperCase(), x + 20, y + 40);

        String gold = "Votre Or : " + manager.getHero().getMoney();

        g.setColor(Color.YELLOW);
        g.drawString(gold,
                x + w - g.getFontMetrics().stringWidth(gold) - 20,
                y + 40);

        g.setColor(Color.WHITE);
        g.drawLine(x + 20, y + 55, x + w - 20, y + 55);
    }

    // ================= TABS =================

    private void drawTabs(Graphics g, int mode, int x, int y) {

        g.setFont(TAB_FONT);

        if (mode == 0) {
            g.setColor(Color.CYAN);
            g.drawString("[ ACHETER ]", x + 40, y + 90);

            g.setColor(Color.GRAY);
            g.drawString("  VENDRE   ", x + 240, y + 90);
        } else {
            g.setColor(Color.GRAY);
            g.drawString("  ACHETER  ", x + 40, y + 90);

            g.setColor(Color.CYAN);
            g.drawString("[ VENDRE ] ", x + 240, y + 90);
        }
    }

    // ================= ITEMS =================

    private void drawItems(Graphics g, List<Item> stock, int mode,
                           int cursor, int x, int w,
                           int itemsTop, int itemsBottom) {

        g.setFont(ITEM_FONT);

        if (stock.isEmpty()) {
            g.setColor(Color.GRAY);
            g.drawString("La liste est vide.", x + 40, itemsTop);
            return;
        }

        int itemsHeight = itemsBottom - itemsTop;
        int maxVisible = itemsHeight / ITEM_HEIGHT;

        cursor = Math.max(0, Math.min(cursor, stock.size() - 1));

        int start = Math.max(0, cursor - maxVisible + 1);
        int end = Math.min(stock.size(), start + maxVisible);

        for (int i = start; i < end; i++) {

            Item item = stock.get(i);
            int indexInView = i - start;

            int itemY = itemsTop + (indexInView * ITEM_HEIGHT);

            int price = (mode == 0)
                    ? item.getPrice()
                    : item.getPrice() / 2;

            if (i == cursor) {
                g.setColor(new Color(255, 255, 0, 50));
                g.fillRect(x + 10, itemY - 25, w - 20, 35);

                g.setColor(Color.YELLOW);
                g.drawString("> " + item.getName(), x + 20, itemY);
            } else {
                g.setColor(Color.WHITE);
                g.drawString("  " + item.getName(), x + 20, itemY);
            }

            g.drawString(price + " Or", x + w - 120, itemY);
        }
    }

    // ================= CONFIRM POPUP =================

    private void drawConfirmPopup(Graphics g, List<Item> stock, int cursor,
                                  int mode, int x, int y, int w, int h) {

        if (stock.isEmpty()) return;
        if (cursor < 0 || cursor >= stock.size()) return;

        Item item = stock.get(cursor);
        int price = (mode == 0) ? item.getPrice() : item.getPrice() / 2;

        String msg = (mode == 0)
                ? "Acheter " + item.getName() + " pour " + price + " Or ?"
                : "Vendre " + item.getName() + " pour " + price + " Or ?";

        int popW = 500, popH = 120;
        int popX = x + (w - popW) / 2;
        int popY = y + (h - popH) / 2;

        g.setColor(new Color(0, 0, 0, 240));
        g.fillRect(popX, popY, popW, popH);

        g.setColor(Color.YELLOW);
        g.drawRect(popX, popY, popW, popH);
        g.drawRect(popX + 2, popY + 2, popW - 4, popH - 4);

        g.setFont(new Font("Monospaced", Font.BOLD, 18));
        g.setColor(Color.WHITE);

        g.drawString(msg,
                popX + (popW - g.getFontMetrics().stringWidth(msg)) / 2,
                popY + 40);

        g.drawString("[OUI: Entrée / Espace]  [NON: Echap]",
                popX + 50, popY + 90);
    }

    // ================= CONTROLS =================

    private void drawControls(Graphics g, int x, int y, int h, int w) {

        String text =
                "[A/D ou Flèches] Onglets | [Z/S] Naviguer | [Espace] Valider | [Echap] Quitter";

        g.setFont(new Font("Monospaced", Font.ITALIC, 14));
        g.setColor(Color.LIGHT_GRAY);

        FontMetrics fm = g.getFontMetrics();

        if (fm.stringWidth(text) > w - 40) {
            text = "[A/D] Onglets | [Z/S] Naviguer | [Espace] OK | [Echap]";
        }

        g.drawString(text, x + 20, y + h - 20);
    }
}