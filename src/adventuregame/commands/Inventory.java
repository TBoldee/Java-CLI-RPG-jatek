package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.items.Item;
import adventuregame.entities.Player;

import java.util.ArrayList;
import java.util.Comparator;

public class Inventory extends Command{
    public Inventory() {super("inventory");}

    @Override
    public void action(String[] cmd, GameState gameState) {
        Player p = gameState.getPlayer();
        adventuregame.items.Inventory inv = p.getInventory();
        ArrayList<Item> items = inv.getItems();
        items.sort(Comparator.comparing(Item::getType).thenComparing(Item::getName));
        int pageNr = 1;
        if (cmd.length == 2) pageNr = Integer.parseInt(cmd[1]);
        System.out.println("+---------+");
        for (Item item : inv.getEquippedItems()) {
            String type = item.getType();
            String newType = type.substring(0, 1).toUpperCase() + type.substring(1);
            System.out.println("|"+newType+": "+item.getName());
        }
        System.out.println("+---------+");
        for (int i = (pageNr-1)*10; i < items.size() && i < pageNr*10; i++){
            Item nextItem = items.get(i);
            System.out.println(i+1+". "+nextItem);
        }
        System.out.println("+---------+");
        System.out.println("Gold: "+inv.getGold());
        System.out.println("+---------+");
        if (inv.getItems().size() <= (pageNr-1)*10) {System.out.println("This page of your inventory is empty.");}
        if (inv.getItems().size() > pageNr*10) {System.out.println("You have more items on the next page.");}
    }
}
