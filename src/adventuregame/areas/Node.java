package adventuregame.areas;

import adventuregame.entities.Monster;
import adventuregame.items.Item;
import adventuregame.quest.Quest;

import java.io.Serializable;
import java.util.ArrayList;

public class Node implements Serializable {
    private final String name;
    private String description;
    private Node parent;
    private String parentName;
    private Node left;
    private Node right;
    private final ArrayList<Item> groundItems;
    private final ArrayList<Monster> monsters;
    private final ArrayList<Quest> quests;
    private final ArrayList<GroundObject> groundObjects;
    private boolean containsPlayer;
    private boolean open;

    public Node(String name){
        this.name = name;
        description = "";
        parent = left = right = null;
        parentName = null;
        groundItems = new ArrayList<>();
        monsters = new ArrayList<>();
        quests = new ArrayList<>();
        groundObjects = new ArrayList<>();
        containsPlayer = false;
        open = true;
    }

    public void displayNode(){
        System.out.println("Entering area: "+getName()+"\n");
        String desc = getDescription();
        String[] split = desc.split("([.!?])\\1{0,2} ");
        desc = String.join(". \n", split);
        System.out.println(desc);
        if(!quests.isEmpty()) System.out.println("There is a quest available.");
        for (Item i : groundItems){
            if (i.getPrice()>0) System.out.println("Item for sale: "+i.getName()+" - "+i.getPrice()+" Gold.");
        }
    }

    public void addQuest(Quest quest){quests.add(quest);}
    public void addItem(Item item){groundItems.add(item);}
    public void addMonster(Monster monster){monsters.add(monster);}
    public void removeMonster(Monster monster){monsters.remove(monster);}

    public String toString() {return description;}
    public Node getLeft() {return left;}
    public Node getRight() {return right;}
    public Node getParent() {return parent;}
    public String getParentName() {return parentName;}
    public String getName() {return name;}
    public String getDescription() {return description;}
    public void setLeft(Node left) {this.left = left;}
    public void setRight(Node right) {this.right = right;}
    public void setParent(Node parent) {this.parent = parent;}
    public void setDescription(String description) {this.description = description;}
    public void setParentName(String parentName) {this.parentName = parentName;}
    public ArrayList<Item> getGroundItems() {return groundItems;}
    public ArrayList<Monster> getMonsters() {return monsters;}
    public boolean getContainsPlayer() {return containsPlayer;}
    public void setContainsPlayer(boolean containsPlayer) {this.containsPlayer = containsPlayer;}
    public ArrayList<Quest> getQuests() {return quests;}
    public void setOpen(boolean open) {this.open = open;}
    public boolean isOpen() {return open;}
    public ArrayList<GroundObject> getGroundObjects() {return groundObjects;}
    public void addGroundObject(GroundObject groundObject) {groundObjects.add(groundObject);}
}
