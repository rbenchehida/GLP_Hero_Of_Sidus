package engine.process;

import engine.mobile.Enemy;
import engine.mobile.Hero;
import engine.mobile.Spell;

import java.util.List;

public interface MobileInterface {

    void set(Hero hero);

    void set(Enemy enemy);

    void moveLeftHero();

    void moveRightHero();

    void moveUpHero();

    void moveDownHero();

    void moveLeftEnemy();

    void moveRightEnemy();

    void moveUpEnemy();

    void moveDownEnemy();

    void moveEnnemy();

    void addSpell(Spell spell);

    void generateSpells();

    void moveSpells();

    List<Spell> getSpells();

    void nextRound();

    Hero getHero();

    Enemy getEnemy();
}
