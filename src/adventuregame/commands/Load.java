package adventuregame.commands;

import adventuregame.gamemanagement.FileReading;
import adventuregame.gamemanagement.GameState;
import adventuregame.areas.AreaTree;
import adventuregame.entities.Player;

public class Load extends Command {
    public Load() {super("load");}

    @Override
    public void action(String[] cmd, GameState gameState){
        GameState loaded = FileReading.gameLoading();
        if (loaded == null) return;
        Player loadedPlayer = loaded.getPlayer();
        if (loadedPlayer != null) gameState.setPlayer(loadedPlayer);
        AreaTree loadedTree = loaded.getTree();
        if (loadedTree != null) gameState.setTree(loadedTree);
        System.out.println("Load complete.");
    }
}
