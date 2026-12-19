package engine.process.manager;

import config.GameConfiguration;
import engine.data.quest.Quest;
import engine.map.Block;
import engine.mobile.entity.Hero;
import engine.mobile.npc.Merchant;
import engine.mobile.npc.NPC;
import engine.mobile.npc.QuestGiver;
import engine.mobile.object.Chest;

import java.io.Serializable;

public class InteractionManager implements Serializable {
    private static final long serialVersionUID = 1L;

    private NPC currentInteractingNPC = null;
    private Chest currentInteractingChest = null;
    private int currentDialogueIndex = 0;

    public void heroInteract(MobileElementManager manager) {
        Block targetPos = manager.getHeroController().getTargetBlockInFrontOfHero(manager);
        if (targetPos == null) return;

        Hero hero = manager.getHero();
        int line = targetPos.getLine();
        int col = targetPos.getColumn();

        NPC npc = CollisionManager.checkNPCCollision(line, col, manager.getNpcs());
        if (npc != null && npc.getDialogues() != null && !npc.getDialogues().isEmpty()) {
            currentInteractingNPC = npc;
            currentDialogueIndex = 0;

            switch (hero.getDirection()) {
                case "UP": npc.setDirection("DOWN"); break;
                case "DOWN": npc.setDirection("UP"); break;
                case "LEFT": npc.setDirection("RIGHT"); break;
                case "RIGHT": npc.setDirection("LEFT"); break;
            }

            if (npc instanceof Merchant) {
                manager.setCurrentState(GameConfiguration.SHOP_STATE);
                manager.getShopManager().reset();
            } else {
                npc.interact(hero);
                if (npc instanceof QuestGiver) {
                    Quest quest = ((QuestGiver) npc).getQuest();
                    boolean alreadyActive = manager.getQuestManager().getActiveQuests().stream().anyMatch(q -> q.getId().equals(quest.getId()));
                    boolean alreadyCompleted = manager.getQuestManager().getCompletedQuests().stream().anyMatch(q -> q.getId().equals(quest.getId()));

                    if (!alreadyActive && !alreadyCompleted) {
                        if (manager.getQuestManager().canAcceptQuest(quest.getPrerequisiteQuestId())) {
                            manager.getQuestManager().addQuest(quest, hero);
                        } else {
                            npc.getDialogues().clear();
                            npc.getDialogues().add("Tu n'es pas encore prêt. Termine d'abord tes autres missions !");
                            quest.setAccepted(false);
                        }
                    }

                    Quest managedQuest = manager.getQuestManager().getActiveQuestById(quest.getId());
                    if (managedQuest != null && managedQuest.isObjectiveMet()) {
                        manager.getQuestManager().getActiveQuests().remove(managedQuest);
                        manager.getQuestManager().getCompletedQuests().add(managedQuest);
                        if (managedQuest.getId().equals("D_TUTO_01")) {
                            manager.getHero().getLevel().unlockMana();
                        }
                    }
                }
                manager.setCurrentState(GameConfiguration.DIALOGUE_STATE);
            }
            return;
        }

        Chest chest = CollisionManager.checkChestCollision(line, col, manager.getChests());
        if (chest != null) {
            if (!chest.isOpen() && chest.getContent() != null) {
                manager.getQuestManager().notifyItemGathered(chest.getContent().getName(), 1);
                String chestId = manager.getMapManager().getCurrentWorldRow() + "_" + manager.getMapManager().getCurrentWorldCol() + "_" + line + "_" + col;
                manager.getQuestManager().setChestOpened(chestId);
            }
            currentInteractingChest = chest;
            chest.interact(hero);
            manager.setCurrentState(GameConfiguration.DIALOGUE_STATE);
        }
    }

    public void advanceDialogue(MobileElementManager manager) {
        if (currentInteractingNPC != null) {
            currentDialogueIndex++;
            if (currentDialogueIndex >= currentInteractingNPC.getDialogues().size()) {
                closeInteraction(manager);
            }
        }
    }

    public void advanceDialogueChest(MobileElementManager manager) {
        if (currentInteractingChest != null) closeInteraction(manager);
    }

    public void closeInteraction(MobileElementManager manager) {
        currentInteractingNPC = null;
        currentInteractingChest = null;
        currentDialogueIndex = 0;
        manager.setCurrentState(GameConfiguration.PLAYING_STATE);
    }

    public void syncChests(MobileElementManager manager) {
        if (manager.getQuestManager() == null || manager.getChests() == null) return;
        for (Chest chest : manager.getChests()) {
            String chestId = manager.getMapManager().getCurrentWorldRow() + "_" + manager.getMapManager().getCurrentWorldCol() + "_" + chest.getPosition().getLine() + "_" + chest.getPosition().getColumn();
            if (manager.getQuestManager().isChestOpened(chestId)) chest.setOpen(true);
        }
    }

    public NPC getCurrentInteractingNPC() { return currentInteractingNPC; }
    public Chest getCurrentInteractingChest() { return currentInteractingChest; }
    public int getCurrentDialogueIndex() { return currentDialogueIndex; }
}