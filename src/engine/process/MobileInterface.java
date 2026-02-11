package engine.process;

import engine.mobile.Enemy;
import engine.mobile.Hero;
import engine.mobile.Spell;

public interface MobileInterface {

    public void set(Hero hero);

    public void set(Enemy enemy);

    public void moveLeftHero();

    public void moveRightHero();

    public void moveUpHero();

    public void moveDownHero();

    public void generateSpell();

    public void addSpell(Spell spell);

    public void moveLeftEnemy();

    public void moveRightEnemy();

    public void moveUpEnemy();

    public void moveDownEnemy();

    public void moveEnnemy();

    public void nextRound();

    public Hero getHero();

    public Enemy getEnemy();
}
