package adventuregame.areas;

import adventuregame.gamemanagement.GameState;

import java.io.Serializable;
import java.util.ArrayList;

public class GroundObject implements Serializable {
    private final String name;
    private final String description;
    private final String location;
    private final ArrayList<ObjectEffect> objectEffects;

    public GroundObject(String name, String description, String Location) {
        this.name = name;
        this.description = description;
        this.location = Location;
        this.objectEffects = new ArrayList<>();
    }

    public void addObjectEffect(ObjectEffect objectEffect) {objectEffects.add(objectEffect);}
    public void removeObjectEffects(){objectEffects.clear();}

    public void executeEffects(GameState gameState) {
        for (ObjectEffect oe: objectEffects) {
            oe.execute(gameState);
        }
        this.removeObjectEffects();
    }

    public String getName() {return name;}
    public String getDescription() {return description;}
    public String getLocation() {return location;}
    public ArrayList<ObjectEffect> getObjectEffects() {return objectEffects;}

}
