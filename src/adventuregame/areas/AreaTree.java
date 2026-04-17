package adventuregame.areas;

import adventuregame.gamemanagement.FileReading;
import adventuregame.entities.Monster;
import adventuregame.entities.Player;
import adventuregame.items.Item;
import adventuregame.quest.Quest;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class AreaTree implements Iterable<Node>, Serializable {
    private Node root;
    private ArrayList<Node> treeNodes;

    public AreaTree() {
        root = null;
        this.constructTree();
    }

    public void constructTree(){
        ArrayList<Node> treeNodes = FileReading.areaReading();
        for (Node n: treeNodes){
            if (n.getParentName().equalsIgnoreCase("start")){
                root = n;
                continue;
            }
            String[] parentData = n.getParentName().split(":");
            for (Node p : treeNodes){
                if(p.getName().equalsIgnoreCase(parentData[1])){
                    if(parentData[2].equals("l")) p.setLeft(n);
                    else if(parentData[2].equals("r")) p.setRight(n);
                    n.setParent(p);
                    break;
                }
            }
        }
        this.treeNodes = treeNodes;
    }

    public void addItemsToTree(Player p){
        ArrayList<Item> items = FileReading.itemReading();
        for (Item i : items){
            if (i.getLocation().equalsIgnoreCase("player")){
                p.getInventory().store(i);
                continue;
            }
            for (Node node : this){
                if (i.getLocation().equalsIgnoreCase(node.getName())){
                    node.addItem(i);
                    break;
                }
            }
        }
    }

    public void addMonstersToTree(){
        ArrayList<Monster> monsters = FileReading.monsterReading();
        for (Monster m : monsters){
            for (Node node : this){
                if (m.getLocation().equalsIgnoreCase(node.getName())){
                    node.addMonster(m);
                    break;
                }
            }
        }
    }

    public void addQuestsToTree(){
        ArrayList<Quest> quests = FileReading.questReading();
        for (Quest q : quests){
            for (Node node : this){
                if (q.getLocation().equalsIgnoreCase(node.getName())){
                    node.addQuest(q);
                }
                if (q.getTarget() == null){
                    for (Monster m : node.getMonsters()){
                        if (m.getInternalName().equalsIgnoreCase(q.getTargetName())) q.setTarget(m);
                        break;
                    }
                }
            }
        }
    }

    public void addGroundObjectsToTree(){
        ArrayList<GroundObject> groundObjects = FileReading.groundObjectReading();
        for (GroundObject go : groundObjects){
            for (Node node : this){
                if (go.getLocation().equalsIgnoreCase(node.getName())){
                    node.addGroundObject(go);
                    break;
                }
            }
        }
    }

    public Node getRoot() {return root;}

    @Override
    public Iterator<Node> iterator() {
        return treeNodes.iterator();
    }
}
