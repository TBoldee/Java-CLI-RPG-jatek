package adventuregame.quest;

import adventuregame.entities.Monster;
import adventuregame.entities.Player;
import adventuregame.items.Inventory;

import java.io.Serializable;
import java.util.ArrayList;

public class Quest implements Serializable {
    private String name;
    private String description;
    private String targetName;
    private int reward;
    private Monster target;
    private String location;

    public Quest (String name, String description, int reward, String targetName, String loc){
        this.name = name;
        this.description = description;
        this.targetName = targetName;
        this.reward = reward;
        this.location = loc;
        target = null;
    }

    private boolean checkCompletion(){
        return target.getCurrentHealth() == 0;
    }

    public static void checkPlayerQuestCompletion(Player p){
        ArrayList<Quest> quests = p.getQuests();
        Inventory inv = p.getInventory();
        for (int i = 0; i < quests.size(); i++){
            Quest quest = quests.get(i);
            if (quest.checkCompletion()){
                inv.addGold(quest.reward);
                p.removeQuest(quest);
                System.out.println("Quest completed: "+quest);
            }
        }
    }

    public String toString(){return name;}
    public String getDescription() {return description;}
    public String getTargetName() {return targetName;}
    public Monster getTarget() {return target;}
    public void setTarget(Monster target) {this.target = target;}
    public String getLocation() {return location;}
    public int getReward() {return reward;}
}
