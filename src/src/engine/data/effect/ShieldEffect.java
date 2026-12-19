package engine.data.effect;

import engine.data.core.Stats;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class ShieldEffect extends StatusEffect implements Serializable {
    private static final long serialVersionUID = 1L;
    private int bonusDefense;

    private static final Logger log = LoggerUtility.getLogger(ShieldEffect.class,"html");

    public ShieldEffect(int durationTicks, int bonusDefense) {
        super("Bouclier Magique", durationTicks);
        this.bonusDefense = bonusDefense;
    }

    @Override
    public void onApply(Stats targetStats) {
        targetStats.setDefense(targetStats.getDefense() + bonusDefense);
        log.info("Tu viens de gagner " + bonusDefense + " Défense!");
    }

    @Override
    public void applyTickEffect(Stats targetStats) {
        // Il ne se passe rien à chaque tick (le bonus reste juste actif)
    }

    @Override
    public void onRemove(Stats targetStats) {
        // Quand le sort se termine, on retire la défense bonus
        targetStats.setDefense(targetStats.getDefense() - bonusDefense);
        log.info("Ton sort Bouclier est arrivé à la fin !");
    }
}
