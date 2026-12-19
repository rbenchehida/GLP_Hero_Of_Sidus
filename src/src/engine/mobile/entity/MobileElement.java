package engine.mobile.entity;

import config.GameConfiguration;
import engine.map.*;

import java.io.Serializable;

public abstract class MobileElement implements Serializable {
    private static final long serialVersionUID = 1L;
    private Block position;
    private int invincibilityTimer = 0;

    private float x;
    private float y;

    private String direction = "DOWN";

    public MobileElement(Block position){
        this.position = position;
        this.x = position.getColumn() * GameConfiguration.BLOCK_SIZE;
        this.y = position.getLine() * GameConfiguration.BLOCK_SIZE;
    }

    public void updateVisualPosition() {
        float targetX = position.getColumn() * GameConfiguration.BLOCK_SIZE;
        float targetY = position.getLine() * GameConfiguration.BLOCK_SIZE;

        // L'interpolation linéaire
        x += (targetX - x) * GameConfiguration.GLISSEMENT_VITESSE;
        y += (targetY - y) * GameConfiguration.GLISSEMENT_VITESSE;
    }

    public int getInvincibilityTimer() {
        return invincibilityTimer;
    }

    public void setInvincibilityTimer(int invincibilityTimer) {
        this.invincibilityTimer = invincibilityTimer;
    }

    public void decrementInvincibility() {
        if (invincibilityTimer > 0) {
            invincibilityTimer--;
        }
    }

    public Block getPosition(){
        return position;
    }

    public void setPosition(Block position){
        this.position = position;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }
}