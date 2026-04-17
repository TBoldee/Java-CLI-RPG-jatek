package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.entities.Player;

public class Defend extends Command {
    public Defend() {super("defend",1);}

    public void action(String[] cmd, GameState gameState){
        Player p = gameState.getPlayer();
        p.defend();
    }
}
