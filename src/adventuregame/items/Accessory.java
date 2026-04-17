package adventuregame.items;

import adventuregame.entities.Player;

import java.io.Serializable;
import java.util.ArrayList;

public class Accessory extends Item implements Serializable {
    private final int health;
    private final int physBoost;
    private final int magicBoost;

    public Accessory(ArrayList<String> listOfItemProperties) {
        super(listOfItemProperties.get(0),listOfItemProperties.get(1),listOfItemProperties.get(5),listOfItemProperties.get(6));
        if (listOfItemProperties.size()>7) this.setPrice(Integer.parseInt(listOfItemProperties.get(7)));
        health = Integer.parseInt(listOfItemProperties.get(2));
        physBoost = Integer.parseInt(listOfItemProperties.get(3));
        magicBoost = Integer.parseInt(listOfItemProperties.get(4));
    }

    public void equip(Player p) {
        Inventory inv = p.getInventory();
        inv.equipAccessory(this);
        boolean wasMaxHp = p.getCurrentHealth() == p.getMaxHealth();
        p.setMaxHealth(p.getMaxHealth()+health);
        if (wasMaxHp) p.setCurrentHealth(p.getMaxHealth());
        p.setPhysBoost(p.getPhysBoost()+this.physBoost);
        p.setMagicBoost(p.getMagicBoost()+this.magicBoost);
        System.out.println("Equipped: "+this);
    }

    public void unequip(Player p) {
        Inventory inv = p.getInventory();
        inv.unequipAccessory(this);
        p.setMaxHealth(p.getMaxHealth()-this.health);
        if(p.getCurrentHealth() > p.getMaxHealth()) p.setCurrentHealth(p.getMaxHealth());
        p.setPhysBoost(p.getPhysBoost()-this.physBoost);
        p.setMagicBoost(p.getMagicBoost()-this.magicBoost);
        System.out.println("Unequipped: "+this);
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder(description);
        sb.append("\nStats:\n");
        if (health > 0) sb.append("Health: ").append(health).append("\n");
        if (physBoost > 0) sb.append("Physical Boost: ").append(physBoost).append("\n");
        if (magicBoost > 0) sb.append("Magic Boost: ").append(magicBoost).append("\n");
        return sb.toString();
    }
}
