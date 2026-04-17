package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.items.Inventory;
import adventuregame.items.Item;
import adventuregame.entities.Player;

import java.util.ArrayList;

public class Unequip extends Command{
    public Unequip() {super("unequip");}

    @Override
    public void action(String[] cmd, GameState gameState) {
        if (cmd.length > 1){
            Player p = gameState.getPlayer();
            Inventory inv = p.getInventory();
            String temp = String.join(" ", cmd);
            cmd = temp.split(" ",2);
            ArrayList<Item> equippedItems = inv.getEquippedItems();
            for (Item item : equippedItems){
                if (cmd[1].equalsIgnoreCase(item.getType()) || cmd[1].equalsIgnoreCase(item.getName())){
                    item.unequip(p);
                    return;
                }
            }
            System.out.println("Item not found.");
        }
    }
}
