package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.areas.Node;
import adventuregame.entities.Player;

import java.util.ArrayList;

public class Quest extends Command {
    public Quest() {super("quest");}

    @Override
    public void action(String[] cmd, GameState gameState){
        Player p = gameState.getPlayer();
        if (cmd.length == 1){
            Node location = gameState.getPlayer().getLocation();
            ArrayList<adventuregame.quest.Quest> quests = location.getQuests();
            for (adventuregame.quest.Quest q : quests){
                p.addQuest(q);
                System.out.println("Quest accepted: "+q);
            }
            quests.clear();
        } else if (cmd[1].equals("list")){
            System.out.println("Quest List");
            if (p.getQuests().isEmpty()) System.out.println("List is empty.");
            else{
                for (adventuregame.quest.Quest q : p.getQuests()){
                    System.out.println("\n"+q);
                    System.out.println(q.getDescription());
                    System.out.println("Reward: "+q.getReward());
                }
            }
        }
    }
}
