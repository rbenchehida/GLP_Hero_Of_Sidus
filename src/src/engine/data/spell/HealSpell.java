package engine.data.spell;

import engine.mobile.entity.Hero;
import engine.process.manager.SoundManager;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import java.io.Serializable;

public class HealSpell extends Spell implements Serializable {
    private static final Logger log = LoggerUtility.getLogger(HealSpell.class,"html");

    public HealSpell(){
        super("Soin",10,15,false);
    }

    @Override
    public void cast(Hero caster) {
        int currentHp = caster.getStats().getHp();
        if (currentHp + this.getDamage() < caster.getStats().getMaxHp()) {
            caster.getStats().setHp(currentHp + this.getDamage());
            log.info("Tu viens de te soigner " + this.getDamage() + "HP!");
        }else{
            caster.getStats().setHp(caster.getStats().getMaxHp());
        }

        // Déclenche l'animation de soin
        caster.triggerHealAnim();
        SoundManager.getInstance().playSFX(9);
    }
}