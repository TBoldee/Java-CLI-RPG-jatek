package adventuregame.areas;

import adventuregame.gamemanagement.GameState;
import adventuregame.entities.Combat;
import adventuregame.entities.Monster;

import java.io.Serializable;

public class SpawnerEffect extends ObjectEffect implements Serializable {
    private String spawnTargetName;

    public SpawnerEffect(String spawnTargetName, String parentObjectName) {
        super("SpawnerEffect", parentObjectName);
        this.spawnTargetName = spawnTargetName;
    }

    @Override
    public void execute(GameState gameState) {
        AreaTree tree = gameState.getTree();
        Monster target = null;
        Node location = null;
        for (Node n: tree){
            for (Monster m : n.getMonsters()){
                if(spawnTargetName.equalsIgnoreCase(m.getInternalName())){
                    target = m;
                    location = n;
                    break;
                }
            }
        }
        if (location != null && target != null) {
            target.setActive(true);
            if (location.getContainsPlayer()) {
                Combat.fight(gameState);
            }
        }
    }

}
