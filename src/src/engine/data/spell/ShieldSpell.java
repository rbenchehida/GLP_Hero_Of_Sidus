package engine.data.spell;

import config.GameConfiguration;
import engine.data.effect.ShieldEffect;
import engine.mobile.entity.Hero;
import engine.process.manager.SoundManager;

import java.io.Serializable;

public class ShieldSpell extends Spell implements Serializable {

    public ShieldSpell(){
        super("Bouclier",10,15,false);
    }

    @Override
    public void cast(Hero caster){
        int durationTicks = 5 * GameConfiguration.UPS;
        ShieldEffect shieldEffect = new ShieldEffect(durationTicks, super.getDamage());
        caster.addEffect(shieldEffect);
        SoundManager.getInstance().playSFX(8);

    }
}
