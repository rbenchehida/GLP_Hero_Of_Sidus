package engine.data.effect;

import engine.data.core.Stats;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class BurnEffect extends StatusEffect implements Serializable {
    private static final long serialVersionUID = 1L;
    private int tickDamage;

    private static final Logger log = LoggerUtility.getLogger(BurnEffect.class,"html");

    public BurnEffect(int durationTicks, int tickDamage) {
        super("Brûlure", durationTicks);
        this.tickDamage = tickDamage;
    }

    @Override
    public void onApply(Stats targetStats) {

    }

    @Override
    public void applyTickEffect(Stats targetStats) {
        int newHp = Math.max(0, targetStats.getHp() - tickDamage);
        targetStats.setHp(newHp);
        log.info("Brûlure en cours... PV restants : " + newHp);
    }

    @Override
    public void onRemove(Stats targetStats) {

    }
}
