package adventuregame.commands;

import adventuregame.gamemanagement.GameState;
import adventuregame.entities.Player;
import adventuregame.items.Weapon;

public class Stats extends Command{
    public Stats() {super("stats");}

    @Override
    public void action(String[] cmd, GameState gameState){
        Player p = gameState.getPlayer();
        int shieldAmount = p.getShieldAmount();
        System.out.println("+---------+");
        System.out.println("HP: "+p.getCurrentHealth()+"/"+p.getMaxHealth());
        if (shieldAmount > 0)System.out.println("Shield: "+shieldAmount);
        System.out.println("Physical Defense: "+p.getPhysDef());
        System.out.println("Magic Defense: "+p.getMagicDef());
        System.out.println("Physical Damage Boost: "+p.getPhysBoost());
        System.out.println("Magic Damage Boost: "+p.getMagicBoost());
        Weapon sword = p.getInventory().getSword();
        if (sword != null) {
            System.out.println("\n"+sword.getName());
            int physDmg = sword.getPhysDmg();
            int pureMagicDmg = sword.getPureMagicDmg();
            System.out.println("Physical Damage: "+physDmg+" + "+p.getPhysBoost());
            if (pureMagicDmg > 0) System.out.println("Pure Magic: "+pureMagicDmg);
        }
        Weapon wand = p.getInventory().getWand();
        if (wand != null) {
            System.out.println("\n"+wand.getName());
            int magicDmg = wand.getMagicDmg();
            int pureMagicDmg = wand.getPureMagicDmg();
            System.out.println("Magic Damage: "+magicDmg+" + "+p.getMagicBoost());
            if (pureMagicDmg > 0) System.out.println("Pure Magic: "+pureMagicDmg);
        }
        System.out.println("+---------+");
    }
}
