package adventuregame.areas;

import adventuregame.gamemanagement.GameState;

import java.io.Serializable;

public abstract class ObjectEffect implements Serializable {
    protected String name;
    protected GroundObject parentObject;
    protected String parentObjectName;

    public ObjectEffect(String name, String parentObjectName) {
        this.parentObjectName = parentObjectName;
        this.name = name;
    }

    public abstract void execute(GameState gameState);

    public String getParentObjectName() {return parentObjectName;}
    public void setParentObject(GroundObject parentObject) {this.parentObject = parentObject;}

}
