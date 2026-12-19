package engine.data.quest;

import engine.data.spell.Spell;
import engine.data.item.Item;
import engine.mobile.entity.Hero;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class Quest implements Serializable {
    private static final long serialVersionUID = 1L;
    // --- IDENTITÉ ---
    private String id;
    private String title;
    private String description;
    private String prerequisiteQuestId;

    // --- ÉTAT DE LA QUÊTE ---
    private boolean isAccepted;
    private boolean isCompleted;

    // --- OBJECTIFS (NOUVEAU) ---
    private String objectiveType;
    private String targetName;
    private int requiredAmount;
    private int currentAmount;

    // NOUVEAU : Cible Secondaire Optionnelle
    private String targetName2 = null;
    private int requiredAmount2 = 0;
    private int currentAmount2 = 0;

    // --- RÉCOMPENSES ---
    private int rewardGold;
    private int rewardXp;
    private Spell rewardSpell;
    private Item rewardItem;

    private static final Logger log = LoggerUtility.getLogger(Quest.class,"html");

    public Quest(String id, String title, String description, String objectiveType, String targetName, int requiredAmount,
                 int rewardGold, int rewardXp, Spell rewardSpell, Item rewardItem) {
        this.id = id;
        this.title = title;
        this.description = description;

        this.objectiveType = objectiveType;
        this.targetName = targetName;
        this.requiredAmount = requiredAmount;
        this.currentAmount = 0;

        this.rewardGold = rewardGold;
        this.rewardXp = rewardXp;
        this.rewardSpell = rewardSpell;
        this.rewardItem = rewardItem;

        this.isAccepted = false;
        this.isCompleted = false;
    }

    // ==========================================
    // MÉTHODES DE PROGRESSION DE L'OBJECTIF
    // ==========================================

    /**
     * Fait progresser l'objectif de la quête (Ex: un monstre tué = +1)
     */
    public void addProgressFor(String target, int amount) {
        if (!isAccepted || isObjectiveMet()) return;

        boolean progressed = false;

        if (target.equals(targetName) && currentAmount < requiredAmount) {
            currentAmount += amount;
            progressed = true;
            log.info("Quête [" + title + "] : " + currentAmount + "/" + requiredAmount + " " + targetName);
        }

        else if (targetName2 != null && target.equals(targetName2) && currentAmount2 < requiredAmount2) {
            currentAmount2 += amount;
            progressed = true;
            log.info("Quête [" + title + "] : " + currentAmount2 + "/" + requiredAmount2 + " " + targetName2);
        }

        if (progressed && isObjectiveMet()) {
            log.info("Objectif atteint pour : " + title + " ! Retournez voir le commanditaire.");
        }
    }

    public void addProgress(int amount) {
        addProgressFor(targetName, amount);
    }

    public void setSecondaryTarget(String name, int amount) {
        this.targetName2 = name;
        this.requiredAmount2 = amount;
        this.currentAmount2 = 0;
    }

    /**
     * Vérifie si le joueur a fini le travail demandé (tué tous les monstres, etc.)
     */
    public boolean isObjectiveMet() {
        boolean primaryMet = currentAmount >= requiredAmount;
        boolean secondaryMet = (targetName2 == null) || (currentAmount2 >= requiredAmount2);
        return primaryMet && secondaryMet;
    }

    // ==========================================
    // VALIDATION FINALE & RÉCOMPENSES
    // ==========================================

    /**
     * Donne les récompenses uniquement si l'objectif est atteint et qu'elle n'est pas déjà complétée
     */
    public boolean completeQuest(Hero hero) {
        if (isAccepted && !isCompleted && isObjectiveMet()) {
            this.isCompleted = true;

            log.info("\n=== QUÊTE TERMINÉE : " + title + " ===");
            if (rewardGold > 0) {
                hero.addGold(rewardGold);
                log.info("+ " + rewardGold + " Or");
            }
            if (rewardXp > 0) {
                hero.getLevel().addXp(rewardXp);
                log.info("+ " + rewardXp + " XP");
            }
            if (rewardSpell != null) {
                hero.getSpells().addSpell(rewardSpell);
                log.info("+ Sort appris : " + rewardSpell.getName());
            }
            if (rewardItem != null) {
                hero.getInventory().addItem(rewardItem);
                log.info("+ Objet obtenu : " + rewardItem.getName());
            }
            log.info("====================================\n");

            return true; // La quête a bien été validée
        }
        return false; // Impossible de valider la quête (objectif non atteint)
    }

    // ==========================================
    // GETTERS & SETTERS BASIQUES
    // ==========================================

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getObjectiveType() { return objectiveType; }
    public String getTargetName() { return targetName; }
    public int getRequiredAmount() { return requiredAmount; }
    public int getCurrentAmount() { return currentAmount; }

    public boolean isAccepted() { return isAccepted; }
    public boolean isCompleted() { return isCompleted; }

    public void setAccepted(boolean accepted) { this.isAccepted = accepted; }

    public String getPrerequisiteQuestId() { return prerequisiteQuestId; }
    public void setPrerequisiteQuestId(String prerequisiteQuestId) { this.prerequisiteQuestId = prerequisiteQuestId; }

    public void setId(String id) {
        this.id = id;
    }

    public String getTargetName2() {
        return targetName2;
    }

    public int getCurrentAmount2() {
        return currentAmount2;
    }

    public int getRequiredAmount2() {
        return requiredAmount2;
    }
}