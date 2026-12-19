package engine.data.core;

import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;
import engine.process.manager.SoundManager;

public class Level implements Serializable {
    private static final long serialVersionUID = 1L;
    private int currentLevel;
    private int currentXp;
    private int requiredXp;
    private SoundManager soundManager = new SoundManager();

    private Stats stats;
    private final int MAX_LEVEL = 20;
    private boolean isManaUnlocked;

    private static final Logger log = LoggerUtility.getLogger(Level.class,"html");

    public Level(Stats stats){
        this.stats = stats;
        this.currentLevel = 1;
        this.currentXp = 0;
        this.requiredXp = 50;
    }

    public void addXp(int amount) {
        if (currentLevel < MAX_LEVEL && amount > 0) {
            this.currentXp += amount;
            checkLevelUp();
        }
    }

    public void checkLevelUp() {
        while (currentXp >= requiredXp && currentLevel < MAX_LEVEL) {
            currentLevel++;
            currentXp -= requiredXp;
            requiredXp = calculateNextRequiredXp();
            SoundManager.getInstance().playSFX(5);

            applyLevelUpBonuses();
            log.info(currentLevel - 1 + "->" + currentLevel);
        }
        if (currentLevel == MAX_LEVEL) {
            currentXp = 0;
        }
    }

    public void applyLevelUpBonuses(){
        stats.setMaxHp(stats.getMaxHp() + 5);
        stats.setHp(stats.getMaxHp());

        if(isManaUnlocked && stats.getMaxMp() < 100){
            stats.setMaxMp(stats.getMaxMp() + 10);
            stats.setMp(stats.getMaxMp());
        }

        stats.setAttack(stats.getAttack() + 2);
        stats.setDefense(stats.getDefense() + 1);
    }

    public void unlockMana() {
        this.isManaUnlocked = true;
        int newMaxMp = Math.min(currentLevel * 10, 100);

        stats.setMaxMp(newMaxMp);
        stats.setMp(newMaxMp);

        log.info("Mana débloqué ! MP Max ajustés avec rattrapage : " + newMaxMp);
    }

    private int calculateNextRequiredXp(){
        return (int) (requiredXp * 1.5);
    }

    public int getCurrentLevel() {
        return currentLevel;
    }
}
