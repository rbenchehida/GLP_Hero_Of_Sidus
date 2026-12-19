package engine.process.manager;

import engine.data.item.Item;
import engine.data.quest.Quest;
import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class QuestManager implements Serializable {
    private static final long serialVersionUID = 1L;


    private List<String> openedChests;
    private List<Quest> activeQuests;
    private List<Quest> completedQuests;

    private boolean wishwoodBossDefeated = false;
    private boolean heliosBossDefeated = false;

    private static final Logger log = LoggerUtility.getLogger(QuestManager.class,"html");

    public QuestManager() {
        this.activeQuests    = new ArrayList<>();
        this.completedQuests = new ArrayList<>();
        this.openedChests    = new ArrayList<>();
    }




    public void markBossDefeated(String biome) {
        switch (biome) {
            case "WISHWOOD_BOSS": wishwoodBossDefeated = true; break;
            case "HELIOS_BOSS":   heliosBossDefeated = true; break;
        }
    }

    public boolean isBossDefeated(String biome) {
        switch (biome) {
            case "WISHWOOD_BOSS": return wishwoodBossDefeated;
            case "HELIOS_BOSS":   return heliosBossDefeated;
        }
        return false;
    }

    // --- QUÊTES ---

    public void addQuest(Quest quest, Hero hero) {
        boolean isAlreadyActive    = getActiveQuestById(quest.getId()) != null;
        boolean isAlreadyCompleted = isQuestCompleted(quest.getId());

        if (!isAlreadyActive && !isAlreadyCompleted) {
            quest.setAccepted(true);
            activeQuests.add(quest);
            log.info("Nouvelle quête acceptée : " + quest.getTitle());
            log.info("Objectif : " + quest.getDescription());
            SoundManager.getInstance().playSFX(3);


            if ("GATHER".equals(quest.getObjectiveType())) {
                int count = 0;
                for (Item item : hero.getInventory().getItems()) {
                    if (item.getName().equals(quest.getTargetName())) count++;
                }
                if (count > 0) {
                    log.warn("[SYSTÈME] Vous possédez déjà l'objet requis !");
                    quest.addProgress(count);
                }
            }
        }
    }

    public ArrayList<String> notifyEnemyKilled(String enemyName) {
        ArrayList<String> notifications = new ArrayList<>();
        for (Quest quest : activeQuests) {
            if (quest.getObjectiveType().equals("KILL")) {
                int prev1 = quest.getCurrentAmount();
                int prev2 = quest.getCurrentAmount2();
                quest.addProgressFor(enemyName, 1);

                if (quest.getCurrentAmount() > prev1)
                    notifications.add("Quête: " + quest.getCurrentAmount() + "/" + quest.getRequiredAmount() + " " + quest.getTargetName());
                if (quest.getTargetName2() != null && quest.getCurrentAmount2() > prev2)
                    notifications.add("Quête: " + quest.getCurrentAmount2() + "/" + quest.getRequiredAmount2() + " " + quest.getTargetName2());
                if (quest.isObjectiveMet())
                    notifications.add("Objectif atteint : " + quest.getTitle());
            }
        }
        return notifications;
    }

    public boolean canAcceptQuest(String prereqId) {
        if (prereqId == null || prereqId.isEmpty()) return true;
        for (Quest completed : completedQuests) {
            if (completed.getId().equals(prereqId)) return true;
        }
        return false;
    }

    public void notifyItemGathered(String itemName, int amount) {
        for (Quest quest : activeQuests) {
            if (quest.getObjectiveType().equals("GATHER") && quest.getTargetName().equals(itemName)) {
                quest.addProgress(amount);
            }
        }
    }

    public Quest getActiveQuestById(String id) {
        for (Quest quest : activeQuests) {
            if (quest.getId().equals(id)) return quest;
        }
        return null;
    }

    public boolean isQuestCompleted(String id) {
        for (Quest q : completedQuests) {
            if (q.getId().equals(id)) return true;
        }
        return false;
    }

    public List<Quest> getActiveQuests() { return activeQuests; }
    public List<Quest> getCompletedQuests() { return completedQuests; }

    public void setChestOpened(String chestId) {
        if (openedChests == null) openedChests = new ArrayList<>();
        if (!openedChests.contains(chestId)) openedChests.add(chestId);
    }

    public boolean isChestOpened(String chestId) {
        if (openedChests == null) openedChests = new ArrayList<>();
        return openedChests.contains(chestId);
    }

    public boolean isHeliosBossDefeated()    { return heliosBossDefeated; }
}