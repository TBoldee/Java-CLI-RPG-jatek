package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.items.Item;
import adventuregame.entities.Player;

import java.util.ArrayList;
import java.util.Scanner;

public class Get extends Command{
    public Get() {super("get");}

    @Override
    public void action(String[] cmd, GameState gameState){
        if (cmd.length > 1){
            Player p = gameState.getPlayer();
            adventuregame.items.Inventory inv = p.getInventory();
            ArrayList<Item> items = p.getLocation().getGroundItems();
            String temp = String.join(" ", cmd);
            cmd = temp.split(" ",2);
            for (Item i : items){
                if (cmd[1].equalsIgnoreCase(i.getName()) || cmd[1].equalsIgnoreCase(i.getType())){
                    int cost = i.getPrice();
                    if (cost == 0){
                        inv.store(i);
                        items.remove(i);
                        System.out.println("Picked up: " + i.getName());
                        break;
                    } else {
                        System.out.println("Are you sure you want to buy "+i.getName()+"?");
                        Scanner input = new Scanner(System.in);
                        String line = input.nextLine();
                        if (line.equalsIgnoreCase("yes")){
                            if (cost <= inv.getGold()){
                                inv.store(i);
                                items.remove(i);
                                inv.removeGold(cost);
                                System.out.println("Bought "+i.getName()+" for "+cost+" Gold.");
                            } else System.out.println("Not enough gold.");
                            break;
                        }
                    }
                }
            }
        }
    }
}