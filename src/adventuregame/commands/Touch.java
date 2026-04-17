package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.areas.GroundObject;
import adventuregame.areas.Node;
import adventuregame.entities.Player;

public class Touch extends Command {

    public Touch() {super("touch");}

    @Override
    public void action(String[] cmd, GameState gameState){
        if (cmd.length > 1){
            String temp = String.join(" ", cmd);
            cmd = temp.split(" ",2);
            Player p = gameState.getPlayer();
            Node location = p.getLocation();
            for (GroundObject go : location.getGroundObjects()){
                if (cmd[1].equalsIgnoreCase(go.getName())){
                    go.executeEffects(gameState);
                    break;
                }
            }
        }
    }
}
