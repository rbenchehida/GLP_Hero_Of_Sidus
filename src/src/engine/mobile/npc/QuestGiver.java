package engine.mobile.npc;

import engine.data.quest.Quest;
import engine.map.Block;
import engine.mobile.entity.Hero;

import java.util.ArrayList;

public class QuestGiver extends NPC {
    private String inProgressText;
    private String successText;
    private String completedText;
    private Quest quest;

    public QuestGiver(Block position, String name, ArrayList<String> introDialogues, String inProgressText, String successText, String completedText, Quest quest) {
        super(position, name, introDialogues);
        this.inProgressText = inProgressText;
        this.successText = successText;
        this.completedText = completedText;
        this.quest = quest;
    }

    @Override
    public void interact(Hero hero) {
        // Quête déjà terminée et récompense récupérée
        if (quest.isCompleted()) {
            getDialogues().clear();
            getDialogues().add(completedText);
            return;
        }

        // Quête en cours
        if (quest.isAccepted()) {
            if (quest.isObjectiveMet()) {
                getDialogues().clear();
                getDialogues().add(successText);
                quest.completeQuest(hero);
            } else {
                getDialogues().clear();
                getDialogues().add(inProgressText);
            }
        }
    }

    // --- GETTERS & SETTERS ---
    public Quest getQuest() { return quest; }
}