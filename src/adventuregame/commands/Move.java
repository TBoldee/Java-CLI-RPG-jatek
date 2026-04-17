package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.entities.Combat;
import adventuregame.areas.Node;
import adventuregame.entities.Player;

public class Move extends Command{
    public Move() {
        super("move");
    }

    @Override
    public void action(String[] cmd, GameState gameState){
        if (cmd.length > 1){
            Player p = gameState.getPlayer();
            String temp = String.join(" ", cmd);
            cmd = temp.split(" ",2);
            String where = cmd[1];
            Node oldLocation = p.getLocation();
            p.move(where);
            Node newLocation = p.getLocation();
            if (oldLocation != newLocation) newLocation.displayNode();
            if (!newLocation.getMonsters().isEmpty()) Combat.fight(gameState);
        }
    }
}
