package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.items.Inventory;
import adventuregame.items.Item;
import adventuregame.entities.Player;

import java.util.ArrayList;

public class Equip extends Command{
    public Equip() {super("equip");}
    public Equip(int cost) {super("equip", cost);}

    @Override
    public void action(String[] cmd, GameState gameState) {
        if (cmd.length > 1){
            Player p = gameState.getPlayer();
            Inventory inv = p.getInventory();
            ArrayList<Item> items = inv.getItems();
            Item item = null;
            if (cmd[1].matches("\\d+")) {
                int index = Integer.parseInt(cmd[1]);
                if (index > items.size()) return;
                item = items.get(index-1);
            }
            else {
                String temp = String.join(" ", cmd);
                cmd = temp.split(" ",2);

                for (Item i : items) {
                    if (i.getName().equalsIgnoreCase(cmd[1])) {
                        item = i;
                        break;
                    }
                }
            }
            if (item == null) return;
            item.equip(p);
            if (!item.getType().equalsIgnoreCase("basic")) items.remove(item);
        }
    }
}
