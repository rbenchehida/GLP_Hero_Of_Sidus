package gui.render;

import config.GameConfiguration;
import engine.map.Map;
import engine.mobile.entity.Boss;
import engine.mobile.entity.Enemy;
import engine.mobile.entity.Hero;
import engine.mobile.npc.NPC;
import engine.mobile.object.Chest;
import engine.mobile.object.Projectile;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class PaintStrategy {

    private MapRenderer mapRenderer;
    private EntityRenderer entityRenderer;

    // --- UI (L'interface) ---
    private Image imageDialogBox, imageDialogBox2, imageHealthBar, imageHudFrame;
    private Image imageSarahFace, imageBilalFace, imageColtFace, imageJakeFace, imageLeoFace, imageJeanFace, imageBobFace, imageNinjaYellowFace, imageLionFace, imageCasperFace,imageMonkFace,imageKnightFace, imageBookFire,imageKeyR, imageBookFireDisabled,imageBookShield, imageBookShieldDisabled,imageBookHeal,imageBookHealDisabled;
    private Image imageManaFlask, imageManaProgress;
    private Image imageCoin;
    private Image imageKeyZ, imageKeyQ, imageKeyS, imageKeyD, imageKeyF, imageKeyI, imageKeyC,imageKeyA,imageKeyE;

    private static final Logger log = LoggerUtility.getLogger(PaintStrategy.class,"html");

    public PaintStrategy() {
        mapRenderer = new MapRenderer();
        entityRenderer = new EntityRenderer();

        imageDialogBox = loadImage("src/ressources/ui/DialogBoxFaceset.png");
        imageDialogBox2 = loadImage("src/ressources/ui/DialogBox.png");
        imageHudFrame = loadImage("src/ressources/ui/BackgroundWood.png");
        imageHealthBar = loadImage("src/ressources/ui/ProgressHealth.png");

        // Touches
        imageKeyZ = loadImage("src/ressources/ui/KeyZ.png");
        imageKeyQ = loadImage("src/ressources/ui/KeyQ.png");
        imageKeyS = loadImage("src/ressources/ui/KeyS.png");
        imageKeyD = loadImage("src/ressources/ui/KeyD.png");
        imageKeyF = loadImage("src/ressources/ui/KeyF.png");
        imageKeyI = loadImage("src/ressources/ui/KeyI.png");
        imageKeyR = loadImage("src/ressources/ui/KeyR.png");
        imageKeyC = loadImage("src/ressources/ui/KeyC.png");
        imageKeyA = loadImage("src/ressources/ui/KeyA.png");
        imageKeyE = loadImage("src/ressources/ui/KeyE.png");


        // Sorts
        imageBookFire = loadImage("src/ressources/ui/BookFire.png");
        imageBookFireDisabled = loadImage("src/ressources/ui/BookFireDisabled.png");
        imageBookShield = loadImage("src/ressources/ui/BookShield.png");
        imageBookShieldDisabled = loadImage("src/ressources/ui/BookShieldDisabled.png");
        imageBookHeal = loadImage("src/ressources/ui/BookHeal.png");
        imageBookHealDisabled = loadImage("src/ressources/ui/BookHealDisabled.png");

        // Visages
        imageSarahFace = loadImage("src/ressources/entity/Sarah_Face.png");
        imageBilalFace = loadImage("src/ressources/entity/Bilal_Face.png");
        imageColtFace = loadImage("src/ressources/entity/Colt_Face.png");
        imageJakeFace = loadImage("src/ressources/entity/Jake_Face.png");
        imageLeoFace = loadImage("src/ressources/entity/Leo_Face.png");
        imageJeanFace = loadImage("src/ressources/entity/Jean_Face.png");
        imageBobFace = loadImage("src/ressources/entity/Bob_Face.png");
        imageNinjaYellowFace = loadImage("src/ressources/entity/NinjaYellow_Face.png");
        imageLionFace = loadImage("src/ressources/entity/Lion_Face.png");
        imageCasperFace = loadImage("src/ressources/entity/Spirit_Face.png");
        imageMonkFace = loadImage("src/ressources/entity/Monk_Face.png");
        imageKnightFace = loadImage("src/ressources/entity/Knight_Face.png");


        // UI
        imageManaFlask = loadImage("src/ressources/ui/BackgroundFlask.png");
        imageManaProgress = loadImage("src/ressources/ui/ProgressMana.png");
        imageCoin = loadImage("src/ressources/ui/GoldCoin.png");
    }

    // =========================================================================
    // DÉLÉGATION DES TÂCHES
    // =========================================================================

    private Image loadImage(String path) {
        try {
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            log.error("Erreur : Impossible de charger l'image -> " + path);
            return null; // Retourne null si l'image manque, sans planter le reste
        }
    }

    public void paint(Map map, Graphics graphics) {
        mapRenderer.render(map, graphics);
    }

    public void paint(Hero hero, Graphics graphics) {
        entityRenderer.render(hero, graphics);
    }

    public void paint(NPC npc, Graphics graphics) {
        entityRenderer.render(npc, graphics);
    }

    public void paint(Enemy enemy, Graphics graphics) {
        if (enemy instanceof Boss) {
            entityRenderer.render((Boss) enemy, graphics);
            paintBossHealthBar((Boss) enemy, graphics);
        } else {
            entityRenderer.render(enemy, graphics);
        }
    }

    public void advanceEnemyAnim(){
        entityRenderer.advanceEnemyAnim();
    }

    public void triggerBossHit() {
        entityRenderer.triggerBossHit();
    }

    public void paint(Chest chest, Graphics graphics) {
        entityRenderer.render(chest, graphics);
    }

    public void paint(Projectile projectile, Graphics graphics) {
        entityRenderer.render(projectile, graphics);
    }

    // =========================================================================
    // GESTION DE L'UI
    // =========================================================================

    public void paintDialogue(NPC npc, int dialogueIndex, Graphics graphics) {
        if (npc == null || npc.getDialogues().isEmpty()) return;

        int boxWidth = GameConfiguration.WINDOW_WIDTH - 100;
        int boxHeight = 150;
        int x = 50, y = GameConfiguration.WINDOW_HEIGHT - boxHeight - 20;

        if (imageDialogBox != null) graphics.drawImage(imageDialogBox, x, y, boxWidth, boxHeight, null);

        if (npc.getName().equals("Bilal") && imageBilalFace != null) graphics.drawImage(imageBilalFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Sarah") && imageSarahFace != null) graphics.drawImage(imageSarahFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Colt") && imageColtFace != null) graphics.drawImage(imageColtFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Jake") && imageJakeFace != null) graphics.drawImage(imageJakeFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Leo") && imageLeoFace != null) graphics.drawImage(imageLeoFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Jean") && imageJeanFace != null) graphics.drawImage(imageJeanFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Bob") && imageBobFace != null) graphics.drawImage(imageBobFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("NinjaYellow") && imageNinjaYellowFace != null) graphics.drawImage(imageNinjaYellowFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Laval") && imageLionFace != null) graphics.drawImage(imageLionFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Casper") && imageCasperFace != null) graphics.drawImage(imageCasperFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Monk") && imageMonkFace != null) graphics.drawImage(imageMonkFace, x + 19, y + 38, 106, 96, null);
        if (npc.getName().equals("Knight") && imageKnightFace != null) graphics.drawImage(imageKnightFace, x + 19, y + 38, 106, 96, null);



        graphics.setFont(new Font("Monospaced", Font.BOLD, 22));
        graphics.setColor(Color.WHITE);
        graphics.drawString(npc.getName(), x + 20, y + 20);
        graphics.setColor(Color.BLACK);

        drawWrappedText(graphics, npc.getDialogues().get(dialogueIndex), x + 155, y + 55, boxWidth - 190);
    }

    public void paintDialogue(Chest chest, Graphics graphics) {
        if (chest == null) return;

        int boxWidth = GameConfiguration.WINDOW_WIDTH - 100;
        int boxHeight = 150;
        int x = 50, y = GameConfiguration.WINDOW_HEIGHT - boxHeight - 20;

        if (imageDialogBox2 != null) graphics.drawImage(imageDialogBox2, x, y, boxWidth, boxHeight, null);

        graphics.setFont(new Font("Monospaced", Font.BOLD, 22));
        graphics.setColor(Color.WHITE);
        graphics.drawString("Coffre", x + 22, y + 20);
        graphics.setColor(Color.BLACK);

        drawWrappedText(graphics, chest.toString(), x + 30, y + 55, boxWidth - 40);
    }

    private void drawWrappedText(Graphics graphics, String text, int startX, int startY, int maxWidth) {
        FontMetrics metrics = graphics.getFontMetrics();
        String[] words = text.split(" ");
        String currentLine = "";
        int textY = startY;

        for (String word : words) {
            String testLine = currentLine + word + " ";
            if (metrics.stringWidth(testLine) > maxWidth) {
                graphics.drawString(currentLine.trim(), startX, textY);
                textY += metrics.getHeight() + 2;
                currentLine = word + " ";
            } else {
                currentLine = testLine;
            }
        }
        graphics.drawString(currentLine.trim(), startX, textY);
    }

    public void paintHUD(Hero hero, Graphics graphics) {
        if (hero == null) return;

        // ---  PARAMÉTRAGES GLOBAUX ---
        int x = GameConfiguration.WINDOW_WIDTH - 80; // Position de la barre de vie
        int y = 20;
        Graphics2D g2d = (Graphics2D) graphics;

        // Transparence à 80% pour laisser voir
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f));
        boolean hasLevel10 = hero.getLevel().getCurrentLevel() >= 10;

        int spellX = 20;
        int spellY = 155;
        int bookSize = 42;
        int keySizeHUD = 25;
        int entryGap = 84;

        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.9f));

// ---------- FIRE ----------
        int fireY = spellY;

        g2d.setFont(new Font("Monospaced", Font.BOLD, 15));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Spell (LVL 10)", spellX + 1, fireY + 1);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Spell (LVL 10)", spellX, fireY);

        int fireLineY = fireY + 12;
        g2d.setColor(Color.WHITE);
        g2d.drawLine(spellX, fireLineY, spellX + 125, fireLineY);

        Image currentFireBook = hasLevel10 ? imageBookFire : imageBookFireDisabled;
        int fireBookY = fireLineY + 4;

        if (currentFireBook != null) {
            g2d.setColor(Color.BLACK);
            g2d.drawRect(spellX - 1, fireBookY - 1, bookSize + 2, bookSize + 2);

            g2d.setColor(new Color(255, 215, 0));
            g2d.drawRect(spellX, fireBookY, bookSize, bookSize);

            g2d.drawImage(currentFireBook, spellX, fireBookY, bookSize, bookSize, null);
        }

        if (imageKeyR != null) {
            int keyX = spellX + bookSize + 10;
            int keyY = fireBookY + (bookSize - keySizeHUD) / 2;
            g2d.drawImage(imageKeyR, keyX, keyY, keySizeHUD, keySizeHUD, null);
        }

        g2d.setFont(new Font("Monospaced", Font.PLAIN, 11));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Fire Spell (QUEST: SPIRIT)", spellX + 1, fireBookY + bookSize + 12);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Fire Spell (QUEST: SPIRIT)", spellX, fireBookY + bookSize + 11);

// ---------- SHIELD ----------
        int shieldY = spellY + entryGap;

        g2d.setFont(new Font("Monospaced", Font.BOLD, 15));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Spell (LVL 10)", spellX + 1, shieldY + 1);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Spell (LVL 10)", spellX, shieldY);

        int shieldLineY = shieldY + 12;
        g2d.setColor(Color.WHITE);
        g2d.drawLine(spellX, shieldLineY, spellX + 125, shieldLineY);

        Image currentShieldBook = hasLevel10 ? imageBookShield : imageBookShieldDisabled;
        int shieldBookY = shieldLineY + 4;

        if (currentShieldBook != null) {
            g2d.setColor(Color.BLACK);
            g2d.drawRect(spellX - 1, shieldBookY - 1, bookSize + 2, bookSize + 2);

            g2d.setColor(new Color(255, 215, 0));
            g2d.drawRect(spellX, shieldBookY, bookSize, bookSize);

            g2d.drawImage(currentShieldBook, spellX, shieldBookY, bookSize, bookSize, null);
        }

        if (imageKeyC != null) {
            int keyX = spellX + bookSize + 10;
            int keyY = shieldBookY + (bookSize - keySizeHUD) / 2;
            g2d.drawImage(imageKeyC, keyX, keyY, keySizeHUD, keySizeHUD, null);
        }

        g2d.setFont(new Font("Monospaced", Font.PLAIN, 11));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Shield Spell (QUEST: LAVAL)", spellX + 1, shieldBookY + bookSize + 12);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Shield Spell (QUEST: LAVAL)", spellX, shieldBookY + bookSize + 11);

// ---------- HEAL ----------
        int healY = spellY + entryGap * 2;

        g2d.setFont(new Font("Monospaced", Font.BOLD, 15));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Spell (LVL 10)", spellX + 1, healY + 1);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Spell (LVL 10)", spellX, healY);

        int healLineY = healY + 12;
        g2d.setColor(Color.WHITE);
        g2d.drawLine(spellX, healLineY, spellX + 125, healLineY);

        Image currentHealBook = hasLevel10 ? imageBookHeal : imageBookHealDisabled;
        int healBookY = healLineY + 4;

        if (currentHealBook != null) {
            g2d.setColor(Color.BLACK);
            g2d.drawRect(spellX - 1, healBookY - 1, bookSize + 2, bookSize + 2);

            g2d.setColor(new Color(255, 215, 0));
            g2d.drawRect(spellX, healBookY, bookSize, bookSize);

            g2d.drawImage(currentHealBook, spellX, healBookY, bookSize, bookSize, null);
        }

        if (imageKeyA != null) {
            int keyX = spellX + bookSize + 10;
            int keyY = healBookY + (bookSize - keySizeHUD) / 2;
            g2d.drawImage(imageKeyA, keyX, keyY, keySizeHUD, keySizeHUD, null);
        }

        g2d.setFont(new Font("Monospaced", Font.PLAIN, 11));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Heal Spell (QUEST: MONK)", spellX + 1, healBookY + bookSize + 12);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Heal Spell (QUEST: MONK)", spellX, healBookY + bookSize + 11);
        /// ////////////////

        //  TOUCHES BAS DROITE
        int keySize = 32;
        int spacing = 5;
        int baseY = GameConfiguration.WINDOW_HEIGHT - 60;
        int baseX = GameConfiguration.WINDOW_WIDTH - 340;
        int rowY = baseY;

        // Z au-dessus
        if (imageKeyZ != null) {
            g2d.drawImage(
                    imageKeyZ,
                    baseX + keySize + spacing,
                    baseY - keySize - spacing,
                    keySize,
                    keySize,
                    null
            );
        }

        // Ligne du bas : Q S D F E I
        if (imageKeyQ != null) {
            g2d.drawImage(imageKeyQ, baseX, rowY, keySize, keySize, null);
        }
        if (imageKeyS != null) {
            g2d.drawImage(imageKeyS, baseX + keySize + spacing, rowY, keySize, keySize, null);
        }
        if (imageKeyD != null) {
            g2d.drawImage(imageKeyD, baseX + (keySize + spacing) * 2, rowY, keySize, keySize, null);
        }
        if (imageKeyF != null) {
            g2d.drawImage(imageKeyF, baseX + 150, rowY, keySize, keySize, null);
        }
        if (imageKeyE != null) {
            g2d.drawImage(imageKeyE, baseX - 70, rowY, keySize, keySize, null);
        }
        if (imageKeyI != null) {
            g2d.drawImage(imageKeyI, baseX + 260, rowY, keySize, keySize, null);
        }

        g2d.setFont(new Font("Monospaced", Font.BOLD, 20));
        int textY = rowY + keySize + 18;

        // MOVE sous QSD
        int moveX = baseX + 25;
        g2d.setColor(Color.BLACK);
        g2d.drawString("MOVE", moveX + 2, textY + 1);
        g2d.setColor(Color.WHITE);
        g2d.drawString("MOVE", moveX, textY);

        // ATTACK sous F
        int attackX = baseX + 130;
        g2d.setColor(Color.BLACK);
        g2d.drawString("ATTACK", attackX + 2, textY + 1);
        g2d.setColor(Color.WHITE);
        g2d.drawString("ATTACK", attackX, textY);

        // INTERACT sous E
        int interactX = baseX - 100;
        g2d.setColor(Color.BLACK);
        g2d.drawString("INTERACT", interactX + 2, textY + 1);
        g2d.setColor(Color.WHITE);
        g2d.drawString("INTERACT", interactX, textY);

         // INVENTORY sous I
        int invX = baseX + 225;
        g2d.setColor(Color.BLACK);
        g2d.drawString("INVENTORY", invX + 2, textY + 1);
        g2d.setColor(Color.WHITE);
        g2d.drawString("INVENTORY", invX, textY);


        //COIN
        int coinX = 20;
        int coinY = GameConfiguration.WINDOW_HEIGHT - 60;
        int coinSize = 32;

        if (imageCoin != null) {
            g2d.drawImage(imageCoin, coinX, coinY, coinSize, coinSize, null);
        }

        String coinText = String.valueOf(hero.getMoney());

        g2d.setFont(new Font("Monospaced", Font.BOLD, 20));
        g2d.setColor(Color.BLACK);
        g2d.drawString(coinText, coinX + 40 + 1, coinY + 23 + 1);

        g2d.setColor(Color.WHITE);
        g2d.drawString(coinText, coinX + 40, coinY + 23);
        //LEVEL
        String levelText = "LEVEL " + hero.getLevel().getCurrentLevel();

        g2d.setFont(new Font("Monospaced", Font.BOLD | Font.ITALIC, 22));

        int textWidth = g2d.getFontMetrics().stringWidth(levelText);

        int levelX = (GameConfiguration.WINDOW_WIDTH - textWidth) / 2;
        int levelY = GameConfiguration.WINDOW_HEIGHT - 25;

        g2d.setColor(Color.BLACK);
        g2d.drawString(levelText, levelX + 2, levelY + 2);

        g2d.setColor(Color.WHITE);
        g2d.drawString(levelText, levelX, levelY);
        // ---  BARRE DE VIE ---
        int hp = hero.getStats().getHp();
        int maxHp = hero.getStats().getMaxHp();
        int currentBarHeight = (int) (((double) hp / maxHp) * 86);

        if (imageHudFrame != null) graphics.drawImage(imageHudFrame, x, y, 60, 120, null);
        if (imageHealthBar != null && currentBarHeight > 0) {
            graphics.drawImage(imageHealthBar, x + 11, y + 17 + (86 - currentBarHeight), 38, currentBarHeight, null);
        }

        // --- FIOLE DE MANA ---
        int manaSize = 50; // La taille de ta fiole
        int manaX = x - manaSize - 10;
        int manaY = y + 120 - manaSize - 5;

        // On dessine TOUJOURS la fiole vide
        if (imageManaFlask != null) {
            g2d.drawImage(imageManaFlask, manaX, manaY, manaSize, manaSize, null);
        }

        // Le contenu ne s'active que si le Héros a passé le niveau 10 (Zone 2)
        if (hero.getLevel().getCurrentLevel() > 10 && imageManaProgress != null) {
            int mp = hero.getStats().getMp();
            int maxMp = hero.getStats().getMaxMp();

            // Sécurité au cas où
            if (mp < 0) mp = 0;
            if (mp > maxMp) mp = maxMp;

            int fillHeight = (int) (((double) mp / maxMp) * manaSize);

            if (fillHeight > 0) {
                // On crée un masque invisible qui ne laisse passer le dessin que sur la hauteur calculée
                Shape originalClip = g2d.getClip();
                g2d.setClip(manaX, manaY + (manaSize - fillHeight), manaSize, fillHeight);

                // On dessine le liquide plein, mais seul le bas défini par le masque apparaîtra !
                g2d.drawImage(imageManaProgress, manaX, manaY, manaSize, manaSize, null);

                // On restaure l'affichage normal
                g2d.setClip(originalClip);
            }
        }

        // On retire la transparence pour que les textes de PV soient bien opaques
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));

        // --- TEXTES ---
        String hpText = hp + " / " + maxHp;
        g2d.setFont(new Font("Monospaced", Font.BOLD, 16));
        g2d.setColor(Color.BLACK);
        g2d.drawString(hpText, x + (60 - g2d.getFontMetrics().stringWidth(hpText)) / 2 + 1, y + 141);
        g2d.setColor(Color.WHITE);
        g2d.drawString(hpText, x + (60 - g2d.getFontMetrics().stringWidth(hpText)) / 2, y + 140);
    }

    public void paintLog(ArrayList<UIMessage> messages, java.awt.Graphics g) {
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
        int y = config.GameConfiguration.WINDOW_HEIGHT - 100;

        for (int i = 0; i < messages.size(); i++) {
            gui.render.UIMessage msg = messages.get(i);
            java.awt.Color c = java.awt.Color.WHITE; // Par défaut

            if (msg.getType() != null) {
                switch (msg.getType()) {
                    case "DAMAGE": c = java.awt.Color.RED; break;
                    case "XP": c = java.awt.Color.YELLOW; break;
                    case "LEVELUP": c = java.awt.Color.CYAN; break;
                    case "QUEST": c = java.awt.Color.ORANGE; break;
                }
            }

            g.setColor(java.awt.Color.BLACK); // Ombre
            g.drawString(msg.getText(), 21, y - (i * 20) + 1);
            g.setColor(c);
            g.drawString(msg.getText(), 20, y - (i * 20));
        }
    }

    public void paintBossHealthBar(Boss boss, Graphics g) {
        if (boss == null || boss.getStats().getHp() <= 0) return;

        int screenWidth = config.GameConfiguration.WINDOW_WIDTH;
        int barWidth = 500;
        int barHeight = 20;
        int x = (screenWidth - barWidth) / 2;
        int y = 50;

        // Sécurité anti-dépassement ici aussi
        int displayHp = Math.min(boss.getStats().getHp(), boss.getStats().getMaxHp());
        int currentHpWidth = (int) (barWidth * ((double) displayHp / boss.getStats().getMaxHp()));
        if (currentHpWidth < 0) currentHpWidth = 0;

        // Le fond noir (Bordure)
        g.setColor(java.awt.Color.BLACK);
        g.fillRect(x - 2, y - 2, barWidth + 4, barHeight + 4);

        // Le rouge sombre (Vie manquante)
        g.setColor(new java.awt.Color(100, 0, 0));
        g.fillRect(x, y, barWidth, barHeight);

        // Le rouge vif (Vie actuelle)
        g.setColor(java.awt.Color.RED);
        g.fillRect(x, y, currentHpWidth, barHeight);

        // Le Nom du Boss centré juste au-dessus de la barre
        g.setColor(java.awt.Color.WHITE);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
        String name = boss.getName();
        int nameWidth = g.getFontMetrics().stringWidth(name);
        g.drawString(name, (screenWidth - nameWidth) / 2, y - 8);
    }

    public void paintCurrentQuest(engine.process.manager.QuestManager questManager, java.awt.Graphics g) {
        if (questManager == null || questManager.getActiveQuests().isEmpty()) return;

        engine.data.quest.Quest q = questManager.getActiveQuests().get(0);

        int x = 20;
        int y = 20;
        int padding = 10;
        int lineH = 18;
        boolean hasSecondary = q.getTargetName2() != null;

        int boxHeight = padding + lineH + lineH + (hasSecondary ? lineH : 0) + padding;

        g.setColor(new java.awt.Color(0, 0, 0, 180));
        g.fillRect(x, y, 250, boxHeight);

        g.setColor(java.awt.Color.ORANGE);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 13));
        g.drawString("Quete : " + q.getTitle(), x + padding, y + padding + lineH - 4);

        g.setColor(new java.awt.Color(255, 255, 255, 60));
        g.drawLine(x + padding, y + padding + lineH, x + 240, y + padding + lineH);

        g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));

        boolean primary = q.getCurrentAmount() >= q.getRequiredAmount();
        g.setColor(primary ? new java.awt.Color(100, 220, 100) : java.awt.Color.WHITE);
        String obj1 = (primary ? "OK " : "- ") + q.getCurrentAmount() + " / " + q.getRequiredAmount() + " " + q.getTargetName();
        g.drawString(obj1, x + padding, y + padding + lineH * 2);

        if (hasSecondary) {
            boolean secondary = q.getCurrentAmount2() >= q.getRequiredAmount2();
            g.setColor(secondary ? new java.awt.Color(100, 220, 100) : java.awt.Color.WHITE);
            String obj2 = (secondary ? "OK " : "- ") + q.getCurrentAmount2() + " / " + q.getRequiredAmount2() + " " + q.getTargetName2();
            g.drawString(obj2, x + padding, y + padding + lineH * 3);
        }
    }
}