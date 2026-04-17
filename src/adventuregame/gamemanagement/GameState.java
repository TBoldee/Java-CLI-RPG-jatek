package adventuregame.gamemanagement;

import adventuregame.areas.AreaTree;
import adventuregame.entities.Player;

public class GameState {
    private Player player;
    private AreaTree tree;

    public GameState(Player player, AreaTree tree) {
        this.player = player;
        this.tree = tree;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public AreaTree getTree() {
        return tree;
    }

    public void setTree(AreaTree tree) {
        this.tree = tree;
    }
}
