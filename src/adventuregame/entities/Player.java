package adventuregame.entities;

import adventuregame.areas.Node;
import adventuregame.items.Inventory;
import adventuregame.quest.Quest;

import java.io.Serializable;
import java.util.ArrayList;

public class Player extends Damageable implements Serializable {
    private Node location;
    private final Inventory inventory;
    private int physBoost;
    private int magicBoost;
    private int actionPoint;
    private final ArrayList<Quest> quests;
    public Player() {
        super("You",20,20,0,0);
        location = null;
        inventory = new Inventory();
        actionPoint = 1;
        quests = new ArrayList<>();
    }

    public void move(Node where) {
        if (where == null) return;
        location = where;
        location.displayNode();
    }

    public void move(String where){
        Node newLocation;
        if (location.getLeft() != null && where.equalsIgnoreCase(location.getLeft().getName())){
            newLocation = location.getLeft();
        } else if (location.getRight() != null && where.equalsIgnoreCase((location.getRight().getName()))){
            newLocation = location.getRight();
        } else if (location.getParent() != null && (where.equalsIgnoreCase(location.getParent().getName())
            || where.equalsIgnoreCase("back"))){
            newLocation = location.getParent();
        } else return;
        if (!newLocation.isOpen()) {
            System.out.println("The way is blocked.");
            return;
        }
        location.setContainsPlayer(false);
        location=newLocation;
        location.setContainsPlayer(true);
    }

    public void revive(){
        healToFull();
        this.move(location.getParent());
    }

    public void addQuest(Quest quest){
        quests.add(quest);
    }
    public void removeQuest(Quest quest){
        quests.remove(quest);
    }

    public Node getLocation() {return location;}
    public void setLocation(Node location) {this.location = location;}
    public Inventory getInventory() {return inventory;}
    public int getPhysBoost() {return physBoost;}
    public void setPhysBoost(int physBoost) {this.physBoost = physBoost;}
    public int getMagicBoost() {return magicBoost;}
    public void setMagicBoost(int magicBoost) {this.magicBoost = magicBoost;}
    public int getActionPoint() {return actionPoint;}
    public void setActionPoint(int actionPoint) {this.actionPoint = actionPoint;}
    public ArrayList<Quest> getQuests() {return quests;}
}
