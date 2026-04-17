package adventuregame.items;

import adventuregame.entities.Player;

import java.io.Serializable;
import java.util.ArrayList;

public class Armor extends Item implements Serializable {
    private int health;
    private int physDef;
    private int magicDef;
    private int physBoost;
    private int magicBoost;

    public Armor(String na, String typ, String desc, String loc){
        super(na,typ,desc,loc);
    }

    public Armor(ArrayList<String> listOfItemProperties){
        super(listOfItemProperties.get(0),listOfItemProperties.get(1),listOfItemProperties.get(7),listOfItemProperties.get(8));
        if (listOfItemProperties.size()>9) this.setPrice(Integer.parseInt(listOfItemProperties.get(9)));
        health = Integer.parseInt(listOfItemProperties.get(2));
        physDef = Integer.parseInt(listOfItemProperties.get(3));
        magicDef = Integer.parseInt(listOfItemProperties.get(4));
        physBoost = Integer.parseInt(listOfItemProperties.get(5));
        magicBoost = Integer.parseInt(listOfItemProperties.get(6));
    }

    @Override
    public void equip(Player p){
        Inventory inv = p.getInventory();
        switch (type.toLowerCase()){
            case "helmet":
                if (inv.getHelmet() != null) inv.getHelmet().unequip(p);
                inv.setHelmet(this);
                break;
            case "chestplate":
                if (inv.getChestplate() != null) inv.getChestplate().unequip(p);
                inv.setChestplate(this);
                break;
            case "boots":
                if (inv.getBoots() != null) inv.getBoots().unequip(p);
                inv.setBoots(this);
                break;
        }
        boolean wasMaxHp = p.getCurrentHealth() == p.getMaxHealth();
        p.setMaxHealth(p.getMaxHealth()+health);
        if (wasMaxHp) p.setCurrentHealth(p.getMaxHealth());
        p.setPhysDef(p.getPhysDef()+this.physDef);
        p.setMagicDef(p.getMagicDef()+this.magicDef);
        p.setPhysBoost(p.getPhysBoost()+this.physBoost);
        p.setMagicBoost(p.getMagicBoost()+this.magicBoost);
        System.out.println("Equipped: "+this);
    }

    @Override
    public void unequip(Player p){
        Inventory inv = p.getInventory();
        switch (type.toLowerCase()){
            case "helmet":
                inv.setHelmet(null);
                break;
            case "chestplate":
                inv.setChestplate(null);
                break;
            case "boots":
                inv.setBoots(null);
                break;
        }
        inv.store(this);
        p.setMaxHealth(p.getMaxHealth()-this.health);
        if (p.getCurrentHealth() > p.getMaxHealth()) p.setCurrentHealth(p.getMaxHealth());
        p.setPhysDef(p.getPhysDef()-this.physDef);
        p.setMagicDef(p.getMagicDef()-this.magicDef);
        p.setPhysBoost(p.getPhysBoost()-this.physBoost);
        p.setMagicBoost(p.getMagicBoost()-this.magicBoost);
        System.out.println("Unequipped: "+this);
    }
    @Override
    public String getDescription(){
        StringBuilder sb = new StringBuilder(description);
        sb.append("\nStats:\n");
        if (health > 0) sb.append("Health: ").append(health).append("\n");
        if (physDef > 0) sb.append("Physical Defense: ").append(physDef).append("\n");
        if (magicDef > 0) sb.append("Magic Defense : ").append(magicDef).append("\n");
        if (physBoost > 0) sb.append("Physical Boost: ").append(physBoost).append("\n");
        if (magicBoost > 0) sb.append("Magic Boost: ").append(magicBoost).append("\n");
        return sb.toString();
    }

    public int getHealth(){return health;}
    public void setHealth(int health) {this.health = health;}
    public int getPhysDef(){return physDef;}
    public void setPhysDef(int physDef) {this.physDef = physDef;}
    public int getMagicDef(){return magicDef;}
    public void setMagicDef(int magicDef) {this.magicDef = magicDef;}
    public int getPhysBoost(){return physBoost;}
    public void setPhysBoost(int physBoost) {this.physBoost = physBoost;}
    public int getMagicBoost(){return magicBoost;}
    public void setMagicBoost(int magicBoost) {this.magicBoost = magicBoost;}
}
