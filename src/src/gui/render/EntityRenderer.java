package gui.render;

import config.GameConfiguration;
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
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class EntityRenderer {

    private Image openChestImage, closedChestImage;
    private Image bilalDown, bilalLeft, bilalRight, bilalUp;
    private Image sarahDown, sarahLeft, sarahRight, sarahUp;
    private Image coltDown, coltLeft, coltRight, coltUp;
    private Image jakeDown, jakeLeft, jakeRight, jakeUp;
    private Image leoDown, leoLeft, leoRight, leoUp;
    private Image jeanDown, jeanLeft, jeanRight, jeanUp;
    private Image bobDown, bobLeft, bobRight, bobUp;
    private Image NinjaYellowDown, NinjaYellowLeft, NinjaYellowRight, NinjaYellowUp;
    private Image lavalDown, lavalUp, lavalLeft, lavalRight;
    private Image casperDown, casperUp, casperLeft, casperRight;
    private Image monkDown, monkUp, monkLeft, monkRight;
    private Image knightDown, knightUp, knightLeft, knightRight;


    private Image[] heroDown = new Image[4], heroUp = new Image[4],
            heroRight = new Image[4], heroLeft = new Image[4];
    private Image[] heroAttack = new Image[4];
    private Image imageShadow;

    // --- SPRITES ENNEMIS ---
    private Image[] slimeDown = new Image[4], slimeUp = new Image[4],
            slimeRight = new Image[4], slimeLeft = new Image[4];
    private Image[] beastDown = new Image[4], beastUp = new Image[4],
            beastRight = new Image[4], beastLeft = new Image[4];
    private Image[] reptileDown = new Image[4], reptileUp = new Image[4],
            reptileRight = new Image[4], reptileLeft = new Image[4];
    private Image[] skullDown = new Image[4], skullUp = new Image[4],
            skullRight = new Image[4], skullLeft = new Image[4];

    // --- SPRITES BOSS SLIME GÉANT ---
    private Image[] bossIdle = new Image[5];
    private Image[] bossJump = new Image[13];
    private Image[] bossHit  = new Image[5];
    private Image[] fireSpellFrames = new Image[4];
    private int bossHitTimer = 0; // frames restantes d'animation Hit

    private Image[] samuraiIdle = new Image[5];
    private Image[] samuraiCharge = new Image[3];
    private Image[] samuraiAttack = new Image[4];
    private Image[] samuraiHit  = new Image[4];

    // --- NOUVEAUX SORTS ---
    private Image[] shieldFrames = new Image[6];
    private Image[] iceFrames = new Image[8];
    private Image[] healFrames; // Initialisé dynamiquement
    private int healFrameCount = 5;

    // --- VARIABLES D'ANIMATION HÉROS ---
    private int heroAnimTick  = 0;
    private int heroAnimFrame = 0;
    private int bossAnimFrame = 0;

    // --- VARIABLES D'ANIMATION ENNEMIS ---
    // Incrémentées une seule fois par frame dans advanceEnemyAnim(),
    // pas dans render(Enemy) pour éviter l'accélération par nombre d'ennemis.
    private int enemyAnimTick  = 0;
    private int enemyAnimFrame = 0;

    private static final Logger log = LoggerUtility.getLogger(EntityRenderer.class,"html");

    public EntityRenderer() {
        try {
            // Coffres
            BufferedImage chestSheet = ImageIO.read(new File("src/ressources/entity/BigTreasureChest.png"));
            closedChestImage = chestSheet.getSubimage(0, 0, chestSheet.getWidth() / 2, chestSheet.getHeight());
            openChestImage = chestSheet.getSubimage(chestSheet.getWidth() / 2, 0, chestSheet.getWidth() / 2, chestSheet.getHeight());
            // KNIGHT Chevalier Doré
            BufferedImage knightSheet = ImageIO.read(new File("src/ressources/entity/Knight_Idle.png"));
            int kkW = knightSheet.getWidth() / 4, kkH = knightSheet.getHeight();
            knightDown = knightSheet.getSubimage(0, 0, kkW, kkH);
            knightUp = knightSheet.getSubimage(kkW, 0, kkW, kkH);
            knightLeft = knightSheet.getSubimage(kkW * 2, 0, kkW, kkH);
            knightRight = knightSheet.getSubimage(kkW * 3, 0, kkW, kkH);
            //MONK
            BufferedImage monkSheet = ImageIO.read(new File("src/ressources/entity/Monk_Idle.png"));
            int mkW = monkSheet.getWidth() / 4, mkH = monkSheet.getHeight();
            monkDown = monkSheet.getSubimage(0, 0, mkW, mkH);
            monkUp = monkSheet.getSubimage(mkW, 0, mkW, mkH);
            monkLeft = monkSheet.getSubimage(mkW * 2, 0, mkW, mkH);
            monkRight = monkSheet.getSubimage(mkW * 3, 0, mkW, mkH);
            // CASPER
            BufferedImage casperSheet = ImageIO.read(new File("src/ressources/entity/Spirit_Idle.png"));
            int cw = casperSheet.getWidth() / 4, ch = casperSheet.getHeight();
            casperDown = casperSheet.getSubimage(0, 0, cw, ch);
            casperUp = casperSheet.getSubimage(cw, 0, cw, ch);
            casperLeft = casperSheet.getSubimage(cw * 2, 0, cw, ch);
            casperRight = casperSheet.getSubimage(cw * 3, 0, cw, ch);

            // LAVAL
            BufferedImage lavalSheet = ImageIO.read(new File("src/ressources/entity/Lion_Idle.png"));
            int lw = lavalSheet.getWidth() / 4, lh = lavalSheet.getHeight();
            lavalDown = lavalSheet.getSubimage(0, 0, lw, lh);
            lavalUp = lavalSheet.getSubimage(lw, 0, lw, lh);
            lavalLeft = lavalSheet.getSubimage(lw*2, 0, lw, lh);
            lavalRight = lavalSheet.getSubimage(lw*3, 0, lw, lh);

            // Bilal
            BufferedImage bilalSheet = ImageIO.read(new File("src/ressources/entity/Bilal_Idle.png"));
            int bW = bilalSheet.getWidth() / 4, bH = bilalSheet.getHeight();
            bilalDown = bilalSheet.getSubimage(0,0, bW, bH);
            bilalUp = bilalSheet.getSubimage(bW,0, bW, bH);
            bilalLeft = bilalSheet.getSubimage(bW * 2, 0, bW, bH);
            bilalRight = bilalSheet.getSubimage(bW * 3, 0, bW, bH);

            // Sarah
            BufferedImage sarahSheet = ImageIO.read(new File("src/ressources/entity/Sarah_Idle.png"));
            int sW = sarahSheet.getWidth() / 4, sH = sarahSheet.getHeight();
            sarahDown = sarahSheet.getSubimage(0,0, sW, sH);
            sarahUp = sarahSheet.getSubimage(sW,0, sW, sH);
            sarahLeft = sarahSheet.getSubimage(sW * 2, 0, sW, sH);
            sarahRight = sarahSheet.getSubimage(sW * 3, 0, sW, sH);

            // Colt
            BufferedImage coltSheet = ImageIO.read(new File("src/ressources/entity/Colt_Idle.png"));
            int cW = coltSheet.getWidth() / 4, cH = coltSheet.getHeight();
            coltDown = coltSheet.getSubimage(0,0, cW, cH);
            coltUp = coltSheet.getSubimage(cW,0, cW, cH);
            coltLeft = coltSheet.getSubimage(cW * 2, 0, cW, cH);
            coltRight = coltSheet.getSubimage(cW * 3, 0, cW, cH);

            // Jake
            BufferedImage jakeSheet = ImageIO.read(new File("src/ressources/entity/Jake_Idle.png"));
            int jW = jakeSheet.getWidth() / 4, jH = coltSheet.getHeight();
            jakeDown = jakeSheet.getSubimage(0,0, jW, jH);
            jakeUp = jakeSheet.getSubimage(jW,0, jW, jH);
            jakeLeft = jakeSheet.getSubimage(jW * 2, 0, jW, jH);
            jakeRight = jakeSheet.getSubimage(jW * 3, 0, jW, jH);

            // Leo
            BufferedImage leoSheet = ImageIO.read(new File("src/ressources/entity/Leo_Idle.png"));
            int lW = leoSheet.getWidth() / 4, lH = coltSheet.getHeight();
            leoDown = leoSheet.getSubimage(0,0, lW, lH);
            leoUp = leoSheet.getSubimage(lW,0, lW, lH);
            leoLeft = leoSheet.getSubimage(lW * 2, 0, lW, lH);
            leoRight = leoSheet.getSubimage(lW * 3, 0, lW, lH);

            // Jean
            BufferedImage jeanSheet = ImageIO.read(new File("src/ressources/entity/Jean_Idle.png"));
            int jaW = jeanSheet.getWidth() / 4, jaH = coltSheet.getHeight();
            jeanDown = jeanSheet.getSubimage(0,0, jaW, jaH);
            jeanUp = jeanSheet.getSubimage(jaW,0, jaW, jaH);
            jeanLeft = jeanSheet.getSubimage(jaW * 2, 0, jaW, jaH);
            jeanRight = jeanSheet.getSubimage(jaW * 3, 0, jaW, jaH);

            // Bob
            BufferedImage bobSheet = ImageIO.read(new File("src/ressources/entity/Bob_Idle.png"));
            int boW = bobSheet.getWidth() / 4, boH = coltSheet.getHeight();
            bobDown = bobSheet.getSubimage(0,0, boW, boH);
            bobUp = bobSheet.getSubimage(boW,0, boW, boH);
            bobLeft = bobSheet.getSubimage(boW * 2, 0, boW, boH);
            bobRight = bobSheet.getSubimage(boW * 3, 0, boW, boH);

            // NinjaYellow
            BufferedImage ninjaSheet = ImageIO.read(new File("src/ressources/entity/NinjaYellow_idle.png"));
            int now = ninjaSheet.getWidth() / 4, nih = ninjaSheet.getHeight();
            NinjaYellowDown = ninjaSheet.getSubimage(0,0, now, nih);
            NinjaYellowUp = ninjaSheet.getSubimage(now,0, now, nih);
            NinjaYellowLeft = ninjaSheet.getSubimage(now * 2, 0, now, nih);
            NinjaYellowRight = ninjaSheet.getSubimage(now * 3, 0, now, nih);

            // Hero Walk
            BufferedImage heroSheet = ImageIO.read(new File("src/ressources/entity/Hero_Walk.png"));
            int hW = heroSheet.getWidth() / 4, hH = heroSheet.getHeight() / 4;
            for (int i = 0; i < 4; i++) {
                heroDown[i] = heroSheet.getSubimage(0,i * hH, hW, hH);
                heroUp[i] = heroSheet.getSubimage(hW,i * hH, hW, hH);
                heroLeft[i] = heroSheet.getSubimage(hW * 2, i * hH, hW, hH);
                heroRight[i] = heroSheet.getSubimage(hW * 3, i * hH, hW, hH);
            }

            // Hero Attack
            BufferedImage attackSheet = ImageIO.read(new File("src/ressources/entity/Hero_Attack.png"));
            int aW = attackSheet.getWidth() / 4, aH = attackSheet.getHeight();
            for (int i = 0; i < 4; i++) {
                heroAttack[i] = attackSheet.getSubimage(i * aW, 0, aW, aH);
            }

            BufferedImage fireSheet = ImageIO.read(new File("src/ressources/entity/FireSpell.png"));
            int fW = fireSheet.getWidth() / 4;
            int fH = fireSheet.getHeight();

            for (int i = 0; i < 4; i++) {
                fireSpellFrames[i] = fireSheet.getSubimage(i * fW, 0, fW, fH);
            }

            // Slime
            BufferedImage slimeSheet = ImageIO.read(new File("src/ressources/entity/Slime.png"));
            int slW = slimeSheet.getWidth() / 4, slH = slimeSheet.getHeight() / 4;
            for (int i = 0; i < 4; i++) {
                slimeDown[i] = slimeSheet.getSubimage(0,i * slH, slW, slH);
                slimeUp[i] = slimeSheet.getSubimage(slW,i * slH, slW, slH);
                slimeLeft[i] = slimeSheet.getSubimage(slW * 2, i * slH, slW, slH);
                slimeRight[i] = slimeSheet.getSubimage(slW * 3, i * slH, slW, slH);
            }

            // Beast
            BufferedImage beastSheet = ImageIO.read(new File("src/ressources/entity/Beast2.png"));
            int beW = beastSheet.getWidth() / 4, beH = beastSheet.getHeight() / 4;
            for (int i = 0; i < 4; i++) {
                beastDown[i] = beastSheet.getSubimage(0,i * beH, beW, beH);
                beastUp[i] = beastSheet.getSubimage(beW,i * beH, beW, beH);
                beastLeft[i] = beastSheet.getSubimage(beW * 2, i * beH, beW, beH);
                beastRight[i] = beastSheet.getSubimage(beW * 3, i * beH, beW, beH);
            }

            BufferedImage reptileSheet = ImageIO.read(new File("src/ressources/entity/Reptile.png"));
            int repW = reptileSheet.getWidth() / 4, repH = reptileSheet.getHeight() / 4;
            for (int i = 0; i < 4; i++) {
                reptileDown[i] = reptileSheet.getSubimage(0, i * repH, repW, repH);
                reptileUp[i] = reptileSheet.getSubimage(repW, i * repH, repW, repH);
                reptileLeft[i] = reptileSheet.getSubimage(repW * 2, i * repH, repW, repH);
                reptileRight[i] = reptileSheet.getSubimage(repW * 3, i * repH, repW, repH);
            }

            BufferedImage skullSheet = ImageIO.read(new File("src/ressources/entity/Skull.png"));
            int skW = skullSheet.getWidth() / 4, skH = skullSheet.getHeight() / 4;
            for (int i = 0; i < 4; i++) {
                skullDown[i] = skullSheet.getSubimage(0, i * skH, skW, skH);
                skullUp[i] = skullSheet.getSubimage(skW, i * skH, skW, skH);
                skullLeft[i] = skullSheet.getSubimage(skW * 2, i * skH, skW, skH);
                skullRight[i] = skullSheet.getSubimage(skW * 3, i * skH, skW, skH);
            }

            // Boss
            BufferedImage idleSheet = ImageIO.read(new File("src/ressources/entity/Idle.png"));
            int idleW = idleSheet.getWidth() / 5;
            for (int i = 0; i < 5; i++) {
                bossIdle[i] = idleSheet.getSubimage(i * idleW, 0, idleW, idleSheet.getHeight());
            }

            BufferedImage jumpSheet = ImageIO.read(new File("src/ressources/entity/Jump.png"));
            int jumpW = jumpSheet.getWidth() / 13;
            for (int i = 0; i < 13; i++) {
                bossJump[i] = jumpSheet.getSubimage(i * jumpW, 0, jumpW, jumpSheet.getHeight());
            }

            BufferedImage hitSheet = ImageIO.read(new File("src/ressources/entity/Hit.png"));
            int hitW = hitSheet.getWidth() / 5;
            for (int i = 0; i < 5; i++) {
                bossHit[i] = hitSheet.getSubimage(i * hitW, 0, hitW, hitSheet.getHeight());
            }

            BufferedImage samIdleSheet = ImageIO.read(new File("src/ressources/entity/Samurai_Idle.png"));
            int samIdleW = samIdleSheet.getWidth() / 5; // 5 = nombre de frames de l'animation
            for (int i = 0; i < 5; i++) {
                samuraiIdle[i] = samIdleSheet.getSubimage(i * samIdleW, 0, samIdleW, samIdleSheet.getHeight());
            }

            BufferedImage samChargeSheet = ImageIO.read(new File("src/ressources/entity/Samurai_Charge.png"));
            int samChargeW = samChargeSheet.getWidth() / 3; // On divise bien par le nombre réel de sprites dessinés
            for (int i = 0; i < 3; i++) {
                samuraiCharge[i] = samChargeSheet.getSubimage(i * samChargeW, 0, samChargeW, samChargeSheet.getHeight());
            }

            BufferedImage samAttackSheet = ImageIO.read(new File("src/ressources/entity/Samurai_Attack.png"));
            int samAttackW = samAttackSheet.getWidth() / 4;
            for (int i = 0; i < 4; i++) {
                samuraiAttack[i] = samAttackSheet.getSubimage(i * samAttackW, 0, samAttackW, samAttackSheet.getHeight());
            }

            BufferedImage samHitSheet = ImageIO.read(new File("src/ressources/entity/Samurai_Hit.png"));
            int samHitW = samHitSheet.getWidth() / 4;
            for (int i = 0; i < 4; i++) {
                samuraiHit[i] = samHitSheet.getSubimage(i * samHitW, 0, samHitW, samHitSheet.getHeight());
            }

            BufferedImage shieldSheet = ImageIO.read(new File("src/ressources/entity/ShieldSpell.png"));
            int shW = shieldSheet.getWidth() / 6;
            for (int i = 0; i < 6; i++) {
                shieldFrames[i] = shieldSheet.getSubimage(i * shW, 0, shW, shieldSheet.getHeight());
            }

            BufferedImage iceSheet = ImageIO.read(new File("src/ressources/entity/IceSpell.png"));
            int icW = iceSheet.getWidth() / 8;
            for (int i = 0; i < 8; i++) {
                iceFrames[i] = iceSheet.getSubimage(i * icW, 0, icW, iceSheet.getHeight());
            }

            healFrames = new Image[healFrameCount];
            BufferedImage healSheet = ImageIO.read(new File("src/ressources/entity/HealSpell.png"));
            int hlW = healSheet.getWidth() / healFrameCount;
            for (int i = 0; i < healFrameCount; i++) {
                healFrames[i] = healSheet.getSubimage(i * hlW, 0, hlW, healSheet.getHeight());
            }

            imageShadow = ImageIO.read(new File("src/ressources/entity/Shadow.png"));

        } catch (IOException e) {
            log.error("Erreur : Impossible de charger les sprites des entités.");
        }
    }

    public void advanceEnemyAnim() {
        enemyAnimTick++;
        if (enemyAnimTick >= 8) {
            enemyAnimFrame = (enemyAnimFrame + 1) % 4;
            bossAnimFrame  = (bossAnimFrame  + 1) % 100;
            enemyAnimTick  = 0;
        }
        if (bossHitTimer > 0) bossHitTimer--;
    }

    public void triggerBossHit() {
        bossHitTimer = 20;
    }

    public void render(Hero hero, Graphics graphics) {
        int blockSize = GameConfiguration.BLOCK_SIZE;
        int x = (int) hero.getX();
        int y = (int) hero.getY();

        Image[] walkAnim = heroDown;
        if (hero.getDirection() != null) {
            switch (hero.getDirection()) {
                case "UP": walkAnim = heroUp; break;
                case "DOWN": walkAnim = heroDown; break;
                case "LEFT": walkAnim = heroLeft; break;
                case "RIGHT": walkAnim = heroRight; break;
            }
        }

        int targetX = hero.getPosition().getColumn() * blockSize;
        int targetY = hero.getPosition().getLine()   * blockSize;
        boolean isMoving = Math.abs(x - targetX) > 1 || Math.abs(y - targetY) > 1;

        if (isMoving && !hero.isAttacking()) {
            heroAnimTick++;
            if (heroAnimTick >= 5) {
                heroAnimFrame = (heroAnimFrame + 1) % 4;
                heroAnimTick  = 0;
            }
        } else if (!hero.isAttacking()) {
            heroAnimFrame = 0;
            heroAnimTick  = 0;
        }

        Image bodyFrame = walkAnim[hero.isAttacking() ? 0 : heroAnimFrame];
        if (bodyFrame != null) {
            graphics.drawImage(bodyFrame, x, y, blockSize, blockSize, null);
        } else {
            graphics.setColor(Color.BLUE);
            graphics.fillOval(x, y, blockSize, blockSize);
        }

        if (hero.isAttacking()) {
            int frame = Math.min(hero.getAttackFrame(), heroAttack.length - 1);
            if (heroAttack[frame] != null) {
                graphics.drawImage(heroAttack[frame], x, y, blockSize, blockSize, null);
            }
        }

        // --- ANIMATIONS DES SORTS (PAR DESSUS LE HEROS) ---

        // Animation du Bouclier
        if (hero.hasShieldEffect() && shieldFrames[0] != null) {
            // On utilise heroAnimFrame modulo 6 pour faire tourner l'animation
            int sFrame = bossAnimFrame % 6; // bossAnimFrame tourne tout seul en boucle (0 à 99)
            graphics.drawImage(shieldFrames[sFrame], x, y, blockSize, blockSize, null);
        }

        // Animation du Soin
        if (hero.getHealAnimTimer() > 0 && healFrames != null && healFrames[0] != null) {
            int hFrame = bossAnimFrame % healFrameCount;
            graphics.drawImage(healFrames[hFrame], x, y, blockSize, blockSize, null);
        }
    }

    public void render(NPC npc, Graphics graphics) {
        int blockSize = GameConfiguration.BLOCK_SIZE;
        int x = (int) npc.getX();
        int y = (int) npc.getY();

        if (imageShadow != null) {
            int sw = 28, sh = 10;
            graphics.drawImage(imageShadow, x + (blockSize - sw) / 2, y + blockSize - 5, sw, sh, null);
        }

        Image imgToDraw = null;
        String dir = npc.getDirection() != null ? npc.getDirection() : "DOWN";

        if (npc.getName().equals("Bilal")) {
            switch (dir) {
                case "UP": imgToDraw = bilalUp; break;
                case "LEFT": imgToDraw = bilalLeft; break;
                case "RIGHT": imgToDraw = bilalRight; break;
                default: imgToDraw = bilalDown; break;
            }
        } else if (npc.getName().equals("Sarah")) {
            switch (dir) {
                case "UP":
                    imgToDraw = sarahUp;
                    break;
                case "LEFT":
                    imgToDraw = sarahLeft;
                    break;
                case "RIGHT":
                    imgToDraw = sarahRight;
                    break;
                default:
                    imgToDraw = sarahDown;
                    break;
            }
        }else if (npc.getName().equals("Knight")) {
                switch (dir) {
                    case "UP": imgToDraw = knightUp; break;
                    case "LEFT": imgToDraw = knightLeft; break;
                    case "RIGHT": imgToDraw = knightRight; break;
                    default: imgToDraw = knightDown; break;
                }
        }else if (npc.getName().equals("Monk")) {
            switch (dir) {
                case "UP": imgToDraw = monkUp; break;
                case "LEFT": imgToDraw = monkLeft; break;
                case "RIGHT": imgToDraw = monkRight; break;
                default: imgToDraw = monkDown; break;
            }
        } else if (npc.getName().equals("Laval")) {
            switch (dir) {
                case "UP": imgToDraw = lavalUp; break;
                case "LEFT": imgToDraw = lavalLeft; break;
                case "RIGHT": imgToDraw = lavalRight; break;
                default: imgToDraw = lavalDown; break;
            }
        } else if (npc.getName().equals("Casper")) {
            switch (dir) {
                case "UP": imgToDraw = casperUp; break;
                case "LEFT": imgToDraw = casperLeft; break;
                case "RIGHT": imgToDraw = casperRight; break;
                default: imgToDraw = casperDown; break;
            }
        } else if (npc.getName().equals("NinjaYellow")) {
            switch (dir) {
                case "UP": imgToDraw = NinjaYellowUp; break;
                case "LEFT": imgToDraw = NinjaYellowLeft; break;
                case "RIGHT": imgToDraw = NinjaYellowRight; break;
                default: imgToDraw = NinjaYellowDown; break;
            }
        } else if (npc.getName().equals("Colt")) {
            switch (dir) {
                case "UP": imgToDraw = coltUp; break;
                case "LEFT": imgToDraw = coltLeft; break;
                case "RIGHT": imgToDraw = coltRight; break;
                default: imgToDraw = coltDown; break;
            }
        } else if (npc.getName().equals("Jake")) {
            switch (dir) {
                case "UP": imgToDraw = jakeUp; break;
                case "LEFT": imgToDraw = jakeLeft; break;
                case "RIGHT": imgToDraw = jakeRight; break;
                default: imgToDraw = jakeDown; break;
            }
        } else if (npc.getName().equals("Leo")) {
            switch (dir) {
                case "UP": imgToDraw = leoUp; break;
                case "LEFT": imgToDraw = leoLeft; break;
                case "RIGHT": imgToDraw = leoRight; break;
                default: imgToDraw = leoDown; break;
            }
        } else if (npc.getName().equals("Jean")) {
            switch (dir) {
                case "UP": imgToDraw = jeanUp; break;
                case "LEFT": imgToDraw = jeanLeft; break;
                case "RIGHT": imgToDraw = jeanRight; break;
                default: imgToDraw = jeanDown; break;
            }
        } else if (npc.getName().equals("Bob")) {
            switch (dir) {
                case "UP": imgToDraw = bobUp; break;
                case "LEFT": imgToDraw = bobLeft; break;
                case "RIGHT": imgToDraw = bobRight; break;
                default: imgToDraw = bobDown; break;
            }
        }

        if (imgToDraw != null) {
            graphics.drawImage(imgToDraw, x, y, blockSize, blockSize, null);
        } else {
            graphics.setColor(Color.GREEN);
            graphics.fillOval(x, y, blockSize, blockSize);
        }
    }

    public void render(Enemy enemy, Graphics graphics) {
        if (enemy instanceof Boss) {
            render((Boss) enemy, graphics);
            return;
        }

        int x = (int) enemy.getX();
        int y = (int) enemy.getY();
        int blockSize = GameConfiguration.BLOCK_SIZE;

        // Barre de vie
        int hpBarWidth = 32;
        int displayHp = Math.min(enemy.getStats().getHp(), enemy.getStats().getMaxHp());
        int currentHpWidth = Math.max(0, (int) (hpBarWidth * ((double) displayHp / enemy.getStats().getMaxHp())));
        graphics.setColor(Color.GRAY);
        graphics.fillRect(x, y - 10, hpBarWidth, 4);
        graphics.setColor(Color.RED);
        graphics.fillRect(x, y - 10, currentHpWidth, 4);

        // Sprite animé — enemyAnimFrame est déjà avancé par advanceEnemyAnim()
        String type = enemy.getName();
        String dir = enemy.getDirection() != null ? enemy.getDirection() : "DOWN";

        // Moteur de rendu selon le nom de l'ennemi
        if ("Slime".equals(type)) {
            Image[] frames;
            switch (dir) {
                case "UP": frames = slimeUp; break;
                case "LEFT": frames = slimeLeft; break;
                case "RIGHT": frames = slimeRight; break;
                default: frames = slimeDown; break;
            }
            if (frames[enemyAnimFrame] != null) {
                graphics.drawImage(frames[enemyAnimFrame], x, y, blockSize, blockSize, null);
            }
        } else if ("Bete".equals(type)) {
            Image[] frames;
            switch (dir) {
                case "UP": frames = beastUp; break;
                case "LEFT": frames = beastLeft; break;
                case "RIGHT": frames = beastRight; break;
                default: frames = beastDown; break;
            }
            if (frames[enemyAnimFrame] != null) {
                graphics.drawImage(frames[enemyAnimFrame], x, y, blockSize, blockSize, null);
            }
        } else if ("Garvon".equals(type)) {
            Image[] frames;
            switch (dir) {
                case "UP": frames = reptileUp; break;
                case "LEFT": frames = reptileLeft; break;
                case "RIGHT": frames = reptileRight; break;
                default: frames = reptileDown; break;
            }
            if (frames[enemyAnimFrame] != null) {
                graphics.drawImage(frames[enemyAnimFrame], x, y, blockSize, blockSize, null);
            }
        } else if ("Skullos".equals(type)) {
            Image[] frames;
            switch (dir) {
                case "UP": frames = skullUp; break;
                case "LEFT": frames = skullLeft; break;
                case "RIGHT": frames = skullRight; break;
                default: frames = skullDown; break;
            }
            if (frames[enemyAnimFrame] != null) {
                graphics.drawImage(frames[enemyAnimFrame], x, y, blockSize, blockSize, null);
            }
        } else {
            graphics.setColor(Color.RED);
            graphics.fillOval(x, y, blockSize, blockSize);
            graphics.setColor(Color.BLACK);
            graphics.drawOval(x, y, blockSize, blockSize);
        }

        // --- ANIMATION DE GLACE SI GELÉ ---
        if (enemy.isFrozen() && iceFrames[0] != null) {
            int iFrame = bossAnimFrame % 8; // On utilise bossAnimFrame pour une boucle fluide
            graphics.drawImage(iceFrames[iFrame], x, y, blockSize, blockSize, null);
        }
    }

    public void render(Boss boss, Graphics graphics){
        int blockSize = GameConfiguration.BLOCK_SIZE;
        int hitboxBlocks = boss.getHitboxSize();
        int bossSize = blockSize * hitboxBlocks;

        int offset = blockSize * (hitboxBlocks - 1) / 2;
        int x = (int) boss.getX() - offset;
        int y = (int) boss.getY() - offset;

        // Barre de vie locale (fine, au-dessus du sprite)
        int hpBarWidth = bossSize;
        int displayHp  = Math.min(boss.getStats().getHp(), boss.getStats().getMaxHp());
        int currentHpWidth = Math.max(0, (int) (hpBarWidth * ((double) displayHp / boss.getStats().getMaxHp())));

        graphics.setColor(new Color(80, 0, 0));
        graphics.fillRect(x, y - 10, hpBarWidth, 6);
        graphics.setColor(Color.RED);
        graphics.fillRect(x, y - 10, currentHpWidth, 6);

        if (boss.getName().equals("Slime Geant")) {
            Image[] anim;
            int frameCount;
            if (bossHitTimer > 0) {
                anim = bossHit;
                frameCount = 5;
            } else {
                anim = bossJump;
                frameCount = 13;
            }
            int frame = bossAnimFrame % frameCount;
            Image sprite = (anim != null && frame < anim.length) ? anim[frame] : null;

            if (sprite != null) {
                graphics.drawImage(sprite, x, y, bossSize, bossSize, null);
            } else {
                graphics.setColor(new Color(34, 139, 34));
                graphics.fillRect(x, y, bossSize, bossSize);
            }

        } else if (boss.getName().equals("Roi Demon Garmadon")) {
            Image sprite = null;

            if (bossHitTimer > 0) {
                int frame = bossAnimFrame % samuraiHit.length;
                sprite = samuraiHit[frame];
            } else {
                int chargeFrames = samuraiCharge.length;
                int attackFrames = samuraiAttack.length;
                int totalActionFrames = chargeFrames + attackFrames;

                int currentFrame = bossAnimFrame % totalActionFrames;

                if (currentFrame < chargeFrames) {
                    sprite = samuraiCharge[currentFrame];
                } else {
                    sprite = samuraiAttack[currentFrame - chargeFrames];
                }
            }

            if (sprite != null) {
                graphics.drawImage(sprite, x, y, bossSize, bossSize, null);
            } else {
                graphics.setColor(Color.DARK_GRAY);
                graphics.fillRect(x, y, bossSize, bossSize);
            }
        } else {
            graphics.setColor(Color.MAGENTA);
            graphics.fillOval(x, y, bossSize, bossSize);
        }

        // --- ANIMATION DE GLACE POUR LE BOSS ---
        if (boss.isFrozen() && iceFrames[0] != null) {
            int iFrame = bossAnimFrame % 8;
            graphics.drawImage(iceFrames[iFrame], x, y, bossSize, bossSize, null);
        }
    }

    public void render(Chest chest, Graphics graphics) {
        int blockSize = GameConfiguration.BLOCK_SIZE;
        graphics.drawImage(
                chest.isOpen() ? openChestImage : closedChestImage,
                (int) chest.getX(), (int) chest.getY(), blockSize, blockSize, null
        );
    }

    public void render(Projectile projectile, Graphics graphics) {
        int blockSize = GameConfiguration.BLOCK_SIZE;
        int x = (int) projectile.getX();
        int y = (int) projectile.getY();

        if (fireSpellFrames[0] != null) {
            int frame = enemyAnimFrame % fireSpellFrames.length;
            graphics.drawImage(fireSpellFrames[frame], x, y, blockSize, blockSize, null);
        } else {
            graphics.setColor(Color.ORANGE);
            graphics.fillOval(x, y, blockSize, blockSize);
        }
    }
}