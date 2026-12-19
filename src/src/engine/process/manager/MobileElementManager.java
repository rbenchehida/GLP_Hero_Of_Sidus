package engine.process.manager;

import config.GameConfiguration;
import engine.data.core.GameEvent;
import engine.map.Block;
import engine.map.Zone;
import engine.mobile.entity.Enemy;
import engine.mobile.entity.Hero;
import engine.mobile.entity.MobileElement;
import engine.mobile.npc.Merchant;
import engine.mobile.npc.NPC;
import engine.mobile.object.Chest;
import engine.mobile.object.Projectile;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MobileElementManager implements Serializable {
    private static final long serialVersionUID = 1L;

    // Sous-Managers (La logique décentralisée)
    private MapManager mapManager;
    private HeroController heroController;
    private CombatManager combatManager;
    private InteractionManager interactionManager;
    private ShopManager shopManager;
    private InventoryManager inventoryManager;
    private QuestManager questManager;
    private AIManager aiManager;
    private SoundManager soundManager;

    // Données principales
    private Hero hero;
    private ArrayList<Enemy> enemies;
    private List<Projectile> projectiles;
    private ArrayList<NPC> npcs;
    private ArrayList<Chest> chests;
    private ArrayList<GameEvent> gameEvents = new ArrayList<>();

    private int currentState = GameConfiguration.PLAYING_STATE;
    private int tickCounter = 0;

    public MobileElementManager(Zone startingZone, int startRow, int startCol) {
        this.questManager = new QuestManager();
        this.shopManager = new ShopManager();
        this.inventoryManager = new InventoryManager();
        this.heroController = new HeroController();
        this.combatManager = new CombatManager();
        this.interactionManager = new InteractionManager();
        this.aiManager = new AIManager(this);
        this.soundManager = SoundManager.getInstance();

        // S'initialise en dernier car il configure les listes (enemies, npcs)
        this.mapManager = new MapManager(startingZone, startRow, startCol, this);
    }

    public void loadSavedMap(int row, int col) { mapManager.loadSavedMap(row, col, this); }

    public boolean isOccupied(Block block, MobileElement mover) {
        int line = block.getLine(), col = block.getColumn();
        if (CollisionManager.isBlockSolid(mapManager.getMap(), line, col)) return true;
        if (CollisionManager.hasEntityCollision(line, col, enemies, mover)) return true;
        if (CollisionManager.checkNPCCollision(line, col, npcs) != null) return true;
        if (CollisionManager.checkChestCollision(line, col, chests) != null) return true;
        return false;
    }

    public void nextRound() {
        if (currentState != GameConfiguration.PLAYING_STATE) return;
        if (hero.isDead()) { currentState = GameConfiguration.GAMEOVER_STATE; return; }

        hero.decrementInvincibility();
        heroController.decrementDelays();

        if (hero.isAttacking()) {
            if (tickCounter % 3 == 0) {
                hero.incrementAttackFrame();
                if (hero.getAttackFrame() >= 4) hero.stopAttack();
            }
        }

        tickCounter++;
        if (tickCounter % 2 == 0) combatManager.moveSpells(this);
        if (tickCounter % 15 == 0) { aiManager.moveEnemies(); aiManager.generateEnemies(); }

        combatManager.spellImpact(this);
        hero.updateEffects();
        combatManager.updateEffects(this);
    }

    /**
     * Vérifie si le boss final (Garmadon / Helios) a été vaincu.
     */
    public boolean isFinalBossDefeated() {
        return questManager.isHeliosBossDefeated();
    }

    public void updateVisuals() {
        hero.updateVisualPosition();
        for (Enemy enemy : enemies) enemy.updateVisualPosition();
        for (Projectile projectile : projectiles) projectile.updateVisualPosition();
    }

    public void addMessage(String msg, String type) { gameEvents.add(new GameEvent(msg, type)); }

    // --- Délégation Contrôles ---
    public void moveLeftHero() { heroController.moveLeftHero(this); }
    public void moveRightHero() { heroController.moveRightHero(this); }
    public void moveUpHero() { heroController.moveUpHero(this); }
    public void moveDownHero() { heroController.moveDownHero(this); }
    public void heroMeleeAttack() { heroController.heroMeleeAttack(this); }
    public void heroCastSpell(int spellIndex) { heroController.heroCastSpell(this, spellIndex); }

    // --- Délégation Interactions ---
    public void heroInteract() { interactionManager.heroInteract(this); }
    public void advanceDialogue() { interactionManager.advanceDialogue(this); }
    public void advanceDialogueChest() { interactionManager.advanceDialogueChest(this); }
    public void closeInteraction() { interactionManager.closeInteraction(this); }

    // --- Délégation Shop ---
    public void switchShopMode() { shopManager.switchShopMode(); }
    public void moveShopCursorUp() { shopManager.moveCursorUp(); }
    public void moveShopCursorDown() { if (interactionManager.getCurrentInteractingNPC() instanceof Merchant) shopManager.moveCursorDown((Merchant) interactionManager.getCurrentInteractingNPC(), hero); }
    public void confirmTransaction() { if (interactionManager.getCurrentInteractingNPC() instanceof Merchant) shopManager.confirmTransaction((Merchant) interactionManager.getCurrentInteractingNPC(), hero); }
    public void cancelTransaction() { shopManager.cancelTransaction(); }
    public void processTransaction() { if (interactionManager.getCurrentInteractingNPC() instanceof Merchant) shopManager.processTransaction((Merchant) interactionManager.getCurrentInteractingNPC(), hero); }
    public void exitShop() { closeInteraction(); }

    // --- Délégation Inventaire ---
    public void toggleInventory() {
        if (currentState == GameConfiguration.PLAYING_STATE) { currentState = GameConfiguration.INVENTORY_STATE; inventoryManager.resetCursor(); }
        else if (currentState == GameConfiguration.INVENTORY_STATE) { currentState = GameConfiguration.PLAYING_STATE; }
    }
    public void moveInventoryCursorUp() { inventoryManager.moveCursorUp(); }
    public void moveInventoryCursorDown() { inventoryManager.moveCursorDown(hero); }
    public void useSelectedInventoryItem() { inventoryManager.useSelectedItem(hero); }

    // --- Accesseurs Globaux ---
    public void setHero(Hero hero) { this.hero = hero; }
    public Hero getHero() { return hero; }
    public void setEnemies(ArrayList<Enemy> enemies) { this.enemies = enemies; }
    public ArrayList<Enemy> getEnemies() { return enemies; }
    public void setProjectiles(List<Projectile> projectiles) { this.projectiles = projectiles; }
    public List<Projectile> getSpells() { return projectiles; }
    public void addSpell(Projectile projectile) { projectiles.add(projectile); }
    public void setNpcs(ArrayList<NPC> npcs) { this.npcs = npcs; }
    public ArrayList<NPC> getNpcs() { return npcs; }
    public void setChests(ArrayList<Chest> chests) { this.chests = chests; }
    public ArrayList<Chest> getChests() { return chests; }
    public int getCurrentState() { return currentState; }
    public void setCurrentState(int state) { this.currentState = state; }
    public ArrayList<GameEvent> getGameEvents() { return gameEvents; }
    public void clearGameEvents() { gameEvents.clear(); }

    public MapManager getMapManager() { return mapManager; }
    public engine.map.Map getMap() { return mapManager.getMap(); }
    public HeroController getHeroController() { return heroController; }
    public CombatManager getCombatManager() { return combatManager; }
    public InteractionManager getInteractionManager() { return interactionManager; }
    public ShopManager getShopManager() { return shopManager; }
    public InventoryManager getInventoryManager() { return inventoryManager; }
    public QuestManager getQuestManager() { return questManager; }
    public void setQuestManager(QuestManager questManager) { this.questManager = questManager; }
    public SoundManager getSoundManager() { return soundManager; }

    public NPC getCurrentInteractingNPC() { return interactionManager.getCurrentInteractingNPC(); }
    public Chest getCurrentInteractingChest() { return interactionManager.getCurrentInteractingChest(); }
    public int getCurrentDialogueIndex() { return interactionManager.getCurrentDialogueIndex(); }
    public int getInventoryCursorIndex() { return inventoryManager.getInventoryCursorIndex(); }
    public boolean wasBossHitThisFrame() { return combatManager.wasBossHitThisFrame(); }
    public void clearBossHitFlag() { combatManager.setBossWasHitThisFrame(false); }
    public boolean isConfirmingTransaction() { return shopManager.isConfirmingTransaction(); }
}