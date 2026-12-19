package engine.data.effect;

import engine.data.core.Stats;

import java.io.Serializable;

public abstract class StatusEffect implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int durationTicks; // La durée en nombre d'appels à nextRound()
    private int counter = 0;

    public StatusEffect(String name, int durationTicks) {
        this.name = name;
        this.durationTicks = durationTicks;
    }

    /**
     * Méthode appelée à chaque tour de jeu par le Manager.
     * C'est le cœur du Template Method Pattern !
     */

    public void tick(Stats targetStats) {
        if (durationTicks > 0) {
            counter++;

            // On n'applique l'effet que toutes les 1 seconde (soit tous les UPS ticks)
            if (counter >= config.GameConfiguration.UPS) {
                applyTickEffect(targetStats);
                counter = 0;
            }

            durationTicks--;
            if (durationTicks == 0){
                onRemove(targetStats);
            }
        }
    }

    public boolean isFinished() {
        return durationTicks <= 0;
    }

    public String getName() {
        return name;
    }

    public abstract void onApply(Stats targetStats);
    public abstract void applyTickEffect(Stats targetStats);
    public abstract void onRemove(Stats targetStats);
}