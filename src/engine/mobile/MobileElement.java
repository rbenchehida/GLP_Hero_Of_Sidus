package engine.mobile;

import engine.map.*;

public abstract class MobileElement {
    private Block position;

    public MobileElement(Block position){
        this.position = position;
    }

    public Block getPosition(){
        return position;
    }

    public void setPosition(Block position){
        this.position = position;
    }
}
