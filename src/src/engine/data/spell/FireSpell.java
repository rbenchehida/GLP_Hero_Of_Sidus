package engine.data.spell;

import config.GameConfiguration;
import engine.data.effect.BurnEffect;
import engine.data.effect.StatusEffect;
import engine.mobile.entity.Hero;
import engine.process.manager.SoundManager;

import java.io.Serializable;

public class FireSpell extends Spell implements Serializable {


    public FireSpell(){
        super("Pulsar",5,15,true);
    }

    @Override
    public void cast(Hero caster){
        SoundManager.getInstance().playSFX(10);

    }

    public StatusEffect createBurnEffect() {
        int durationTicks = 5 * GameConfiguration.UPS; // 5 secondes
        int tickDamage = 1;
        return new BurnEffect(durationTicks, tickDamage);
    }
}
