package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.entities.Monster;
import adventuregame.entities.Player;
import adventuregame.items.Weapon;

public class Attack extends Command {
    public Attack(){
        super("attack",1);
    }

    @Override
    public void action(String[] cmd, GameState gameState){
        Player p = gameState.getPlayer();
        adventuregame.items.Inventory inv = p.getInventory();
        Monster target = p.getLocation().getMonsters().getFirst();
        Weapon sword = inv.getSword();
        Weapon wand = inv.getWand();
        adventuregame.entities.Attack playerAttack = null;

        if (cmd.length > 1 && cmd[1].equalsIgnoreCase("wand")){
            if (wand != null){
                playerAttack = wand.toAttack(p);
            } else System.out.println("You don't have a wand.");
        } else {
            if (sword != null){
                playerAttack = sword.toAttack(p);
            } else System.out.println("You don't have a sword.");
        }
        if (playerAttack != null) target.damageWithAttack(playerAttack);
    }
}
