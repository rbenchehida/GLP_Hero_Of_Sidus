package engine.process;

import engine.map.Block;
import engine.mobile.*;

import java.util.*;

public class MobileElementManager implements MobileInterface{
    private Map map;

    private Hero hero;
    private Enemy enemy;

    public MobileElementManager(Map map) {
        this.map = map;
    }

    @Override
    public void set(Hero hero) {
        this.hero = hero;
    }

    @Override
    public void set(Enemy enemy) {
        this.enemy = enemy;
    }


    @Override
    public void moveLeftHero(){

    }

    @Override
    public void moveRightHero(){

    }

    @Override
    public void moveUpHero(){

    }

    @Override
    public void moveDownHero(){

    }

    @Override
    public void moveLeftEnemy(){

    }

    @Override
    public void moveRightEnemy(){

    }

    @Override
    public void moveUpEnemy(){

    }

    @Override
    public void moveDownEnemy(){

    }

    @Override
    public void moveEnnemy(){

    }

    @Override
    public void nextRound(){
        moveEnnemy();
    }

    @Override
    public Hero getHero(){
        return hero;
    }

    @Override
    public Enemy getEnemy(){
        return enemy;
    }
}
