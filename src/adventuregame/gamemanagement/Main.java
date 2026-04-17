package adventuregame.gamemanagement;

import adventuregame.areas.AreaTree;
import adventuregame.commands.*;
import adventuregame.entities.Player;

import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        HashSet<Command> commands = new HashSet<>();
        commandSetInitializer(commands);
        AreaTree areas = new AreaTree();
        Player p1 = new Player();
        GameState gameState = new GameState(p1, areas);
        areas.addItemsToTree(p1);
        areas.addMonstersToTree();
        areas.addQuestsToTree();
        areas.addGroundObjectsToTree();
        p1.move(areas.getRoot());
        Scanner input = new Scanner(System.in);
        String[] line = input.nextLine().split(" ");
        while (!line[0].equalsIgnoreCase("exit")){
            for (Command c : commands){
                if (c.getName().equalsIgnoreCase(line[0])){
                    c.action(line,gameState);
                    break;
                }
            }
            line = input.nextLine().split(" ");
        }
    }

    private static void commandSetInitializer(HashSet<Command> commands){
        commands.add(new Move());
        commands.add(new Equip());
        commands.add(new Inventory());
        commands.add(new Inspect());
        commands.add(new Unequip());
        commands.add(new Stats());
        commands.add(new Get());
        commands.add(new Save());
        commands.add(new Load());
        commands.add(new adventuregame.commands.Quest());
        commands.add(new Touch());
    }
}
