package engine.data.effect;

import engine.data.core.Stats;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class FreezeEffect extends StatusEffect implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerUtility.getLogger(FreezeEffect.class, "html");

    public FreezeEffect(int durationTicks) {
        super("Gel", durationTicks);
    }

    @Override
    public void onApply(Stats targetStats) {
        log.info("L'ennemi est gelé ! Il ne peut plus bouger.");
    }

    @Override
    public void applyTickEffect(Stats targetStats) {
        // Pas de dégâts par tick, juste le contrôle de foule
    }

    @Override
    public void onRemove(Stats targetStats) {
        log.info("L'effet de gel s'estompe, l'ennemi peut bouger à nouveau.");
    }
}