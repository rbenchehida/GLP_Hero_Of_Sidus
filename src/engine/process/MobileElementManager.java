package engine.process;

import engine.map.Block;

import config.GameConfiguration;
import engine.map.Map;
import engine.mobile.*;

import java.util.*;

public class MobileElementManager implements MobileInterface{
    private Map map;

    private Hero hero;
    private Enemy enemy;
    private List<Spell> spells = new ArrayList<Spell>();

    public MobileElementManager(Map map) {
        this.map = map;
    }

    @Override
    public void moveLeftHero(){
        Block position = hero.getPosition();
        if (position.getColumn() > 0){
            Block newPosition = map.getBlock(position.getLine(), position.getColumn() -1);
            hero.setPosition(newPosition);
        }
    }

    @Override
    public void moveRightHero(){
        Block position = hero.getPosition();
        if (position.getColumn() < GameConfiguration.COLUMN_COUNT - 1){
            Block newPosition = map.getBlock(position.getLine(), position.getColumn() +1 );
            hero.setPosition(newPosition);
        }

    }

    @Override
    public void moveUpHero(){
        Block position = hero.getPosition();
        if (position.getLine() > 0){
            Block newPosition = map.getBlock(position.getLine() - 1, position.getColumn() );
            hero.setPosition(newPosition);
        }
    }

    @Override
    public void moveDownHero(){
        Block position = hero.getPosition();
        if (position.getLine() < GameConfiguration.LINE_COUNT - 1){
            Block newPosition = map.getBlock(position.getLine() + 1, position.getColumn() );
            hero.setPosition(newPosition);
        }
    }

    @Override
    public void moveLeftEnemy(){
        Block position = enemy.getPosition();

        if (position.getColumn() > 0) {
            Block newPosition = map.getBlock(position.getLine(), position.getColumn() - 1);
            enemy.setPosition(newPosition);
        }
    }

    @Override
    public void moveRightEnemy(){
        Block position = enemy.getPosition();

        if (position.getColumn() < GameConfiguration.COLUMN_COUNT - 1) {
            Block newPosition = map.getBlock(position.getLine(), position.getColumn() + 1);
            enemy.setPosition(newPosition);
        }
    }

    @Override
    public void moveUpEnemy(){
        Block position = enemy.getPosition();

        if (position.getLine() > 0) {
            Block newPosition = map.getBlock(position.getLine() - 1, position.getColumn());
            enemy.setPosition(newPosition);
        }
    }

    @Override
    public void moveDownEnemy(){
        Block position = enemy.getPosition();

        if (position.getLine() < GameConfiguration.LINE_COUNT - 1) {
            Block newPosition = map.getBlock(position.getLine() + 1, position.getColumn());
            enemy.setPosition(newPosition);
        }
    }

    @Override
    public void moveEnemy(){
        Random rand = new Random();
        int randomChoice = rand.nextInt(3);
        switch (randomChoice){
            case 0 :
                moveDownEnemy();
                break;
            case 1:
                moveUpEnemy();
                break;
            case 2:
                moveRightEnemy();
                break;
            case 3 :
                moveLeftEnemy();
                break;
        }
    }

    @Override
    public void generateSpells(){
        Block position = hero.getPosition();
        Spell spell = new Spell(position);
        addSpell(spell);
    }

    @Override
    public void moveSpells(){
        List<Spell> outOfBoundSpells = new ArrayList<Spell>();

        for (Spell spell : spells) {
            Block position = spell.getPosition();

            if (!map.isOnBorder(position)) {
                Block newPosition = map.getBlock(position.getLine() - 1, position.getColumn());
                spell.setPosition(newPosition);
                map.getSpells().remove(position);
                map.getSpells().put(newPosition, spell);
            } else {
                outOfBoundSpells.add(spell);
            }

        }

        for (Spell missile : outOfBoundSpells) {
            spells.remove(missile);
        }
    }

    @Override
    public void nextRound(){
        moveEnemy();
        moveSpells();
    }

    @Override
    public Hero getHero(){
        return hero;
    }

    @Override
    public Enemy getEnemy(){
        return enemy;
    }

    @Override
    public List<Spell> getSpells(){
        return spells;
    }

    @Override
    public void addSpell(Spell spell){
        spells.add(spell);
    }

    @Override
    public void set(Hero hero) {
        this.hero = hero;
    }

    @Override
    public void set(Enemy enemy) {
        this.enemy = enemy;
    }
}
