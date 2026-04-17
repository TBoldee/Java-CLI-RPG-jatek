package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.areas.AreaTree;
import adventuregame.entities.Player;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Save extends Command {
    public Save() {super("save");}

    @Override
    public void action(String[] cmd, GameState gameState){
        Player p = gameState.getPlayer();
        AreaTree tree = gameState.getTree();
        try{
            FileOutputStream fileOut = new FileOutputStream("save.txt");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(tree);
            out.writeObject(p);
            out.close();
            System.out.println("Successfully saved the game.");
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
    }
}
