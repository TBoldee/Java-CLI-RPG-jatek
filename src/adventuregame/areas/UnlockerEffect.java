package adventuregame.areas;

import adventuregame.gamemanagement.GameState;

import java.io.Serializable;

public class UnlockerEffect extends ObjectEffect implements Serializable {
    private String unlockTarget;

    public UnlockerEffect(String unlockTarget, String parentObjectName) {
        super("UnlockerEffect", parentObjectName);
        this.unlockTarget = unlockTarget;
    }

    @Override
    public void execute(GameState gameState) {
        AreaTree tree = gameState.getTree();
        for (Node n: tree){
            if (unlockTarget.equalsIgnoreCase(n.getName())){
                n.setOpen(true);
                System.out.println("A way to "+n.getName()+" is open.");
                break;
            }
        }
    }
}
