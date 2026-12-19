package engine.data.spell;

import engine.data.core.Stats;
import engine.mobile.entity.Hero;

import java.io.Serializable;
import java.util.ArrayList;

public class Spells implements Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Spell> knownSpells;

    public Spells(){
        knownSpells = new ArrayList<Spell>();
    }

    public void addSpell(Spell spell){
        knownSpells.add(spell);
    }

    public boolean castSpell(Hero caster, Spell spell){
        Stats stats = caster.getStats();

        if(stats.getMp() >= spell.getManaCost()){
            stats.setMp(stats.getMp() - spell.getManaCost());
            spell.cast(caster);

            return true;
        }
        return false;
    }

    public ArrayList<Spell> getKnownSpells() {
        return knownSpells;
    }
}
