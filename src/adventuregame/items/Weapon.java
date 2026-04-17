package adventuregame.items;

import adventuregame.entities.Attack;
import adventuregame.entities.Player;

import java.io.Serializable;
import java.util.ArrayList;

public class Weapon extends Item implements Serializable {
    private int physDmg;
    private int magicDmg;
    private int pureMagicDmg;

    public Weapon(String na, String typ, String desc, String loc){
        super(na, typ, desc, loc);
    }

    public Weapon(ArrayList<String> listOfItemProperties){
        super(listOfItemProperties.get(0), listOfItemProperties.get(1), listOfItemProperties.get(5), listOfItemProperties.get(6));
        if (listOfItemProperties.size()>7) this.setPrice(Integer.parseInt(listOfItemProperties.get(7)));
        physDmg = Integer.parseInt(listOfItemProperties.get(2));
        magicDmg = Integer.parseInt(listOfItemProperties.get(3));
        pureMagicDmg = Integer.parseInt(listOfItemProperties.get(4));
    }

    @Override
    public void equip(Player p) {
        Inventory inv = p.getInventory();
        switch (type.toLowerCase()){
            case "sword":
                if (inv.getSword() != null) inv.getSword().unequip(p);
                inv.setSword(this);
                break;
            case "wand":
                if (inv.getWand() != null) inv.getWand().unequip(p);
                inv.setWand(this);
                break;
        }

        System.out.println("Equipped: "+this);
    }

    @Override
    public void unequip(Player p){
        Inventory inv = p.getInventory();
        switch (type.toLowerCase()){
            case "sword":
                inv.setSword(null);
                break;
            case "wand":
                inv.setWand(null);
                break;
        }
        inv.store(this);
        System.out.println("Unequipped: "+this);
    }

    public Attack toAttack(Player p){
        int physBoost = 0;
        int magicBoost = 0;
        if (physDmg > 0) physBoost = p.getPhysBoost();
        if (magicDmg > 0) magicBoost = p.getMagicBoost();
        int physTotal= physDmg + physBoost;
        int magicTotal = magicDmg + magicBoost;
        return new Attack(physTotal, magicTotal, pureMagicDmg);
    }

    @Override
    public String getDescription(){
        StringBuilder sb = new StringBuilder(description);
        sb.append("\nStats:\n");
        if (physDmg > 0) sb.append("Physical Damage: ").append(physDmg).append("\n");
        if (magicDmg > 0) sb.append("Magic Damage: ").append(magicDmg).append("\n");
        if (pureMagicDmg > 0) sb.append("Pure Magic Damage: ").append(pureMagicDmg).append("\n");
        return sb.toString();
    }

    public int getPhysDmg() {return physDmg;}
    public void setPhysDmg(int physDmg) {this.physDmg = physDmg;}
    public int getMagicDmg() {return magicDmg;}
    public void setMagicDmg(int magicDmg) {this.magicDmg = magicDmg;}
    public int getPureMagicDmg() {return pureMagicDmg;}
    public void setPureMagicDmg(int pureMagicDmg) {this.pureMagicDmg = pureMagicDmg;}

}
