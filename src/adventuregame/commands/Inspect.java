package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.areas.GroundObject;
import adventuregame.areas.Node;
import adventuregame.entities.Monster;
import adventuregame.items.Inventory;
import adventuregame.items.Item;
import adventuregame.entities.Player;

import java.util.ArrayList;

public class Inspect extends Command{
    public Inspect() {super("inspect");}

    @Override
    public void action(String[] cmd, GameState gameState){
        Player p = gameState.getPlayer();
        Node location = p.getLocation();
        String desc = "";
        if (cmd.length > 1){
            Inventory inv = p.getInventory();
            ArrayList<Item> items = inv.getItems();
            ArrayList<GroundObject> groundObjects = location.getGroundObjects();
            ArrayList<Monster> monsters = location.getMonsters();
            if (cmd[1].matches("\\d+")) desc = items.get(Integer.parseInt(cmd[1]) - 1).getDescription();
            else{
                String temp = String.join(" ", cmd);
                cmd = temp.split(" ",2);

                for (Item i : items) {
                    if (i.getName().equalsIgnoreCase(cmd[1])) {
                        desc = i.getDescription();
                        break;
                    }
                }
                if (desc.isEmpty()){
                    for (GroundObject go : groundObjects) {
                        if (go.getName().equalsIgnoreCase(cmd[1])) {
                            desc = go.getDescription();
                            break;
                        }
                    }
                }
                if (desc.isEmpty()){
                    for (Monster m : monsters) {
                        if (m.getName().equalsIgnoreCase(cmd[1])) {
                            desc = m.getDescription();
                            break;
                        }
                    }
                }
            }
            if (desc.isEmpty()) return;
            System.out.println(desc);
        } else location.displayNode();
    }
}
