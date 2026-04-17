package adventuregame.items;

import java.io.Serializable;
import java.util.ArrayList;

public class Inventory implements Serializable {
    private ArrayList<Item> items;
    private Armor helmet;
    private Armor chestplate;
    private Armor boots;
    private Weapon sword;
    private Weapon wand;
    private final ArrayList<Accessory> accessories;
    private int gold;

    public Inventory() {
        items = new ArrayList<>();
        helmet = chestplate = boots = null;
        sword = wand = null;
        accessories = new ArrayList<>();
        gold = 20;
    }
    public void addGold(int gold) {
        this.gold += gold;
        System.out.println(gold+" gold gained.");
    }

    public void removeGold(int gold) {
        this.gold -= gold;
        System.out.println(gold+" gold paid.");
    }

    public ArrayList<Item> getEquippedItems() {
        ArrayList<Item> equippedItems = new ArrayList<>();
        if (helmet != null) equippedItems.add(helmet);
        if (chestplate != null)equippedItems.add(chestplate);
        if (boots != null)equippedItems.add(boots);
        if (sword != null)equippedItems.add(sword);
        if (wand != null)equippedItems.add(wand);
        for (Accessory a : accessories) {
            if (a != null) equippedItems.add(a);
        }
        return equippedItems;
    }

    public void equipAccessory(Accessory accessory) {
        int maxSize = 2;
        accessories.addFirst(accessory);
        if (accessories.size() > maxSize){
            store(accessories.remove(maxSize));
        }
    }

    public void unequipAccessory(Accessory accessory) {
        accessories.remove(accessory);
        store(accessory);
    }

    public void store(Item item){
        if (item == null) {
            System.err.println("Null item can't be stored.");
            return;
        }
        items.add(item);
    }

    public ArrayList<Item> getItems(){return items;}
    public Armor getHelmet() {return helmet;}
    public void setHelmet(Armor helmet) {this.helmet = helmet;}
    public Armor getChestplate() {return chestplate;}
    public void setChestplate(Armor chestplate) {this.chestplate = chestplate;}
    public Armor getBoots() {return boots;}
    public void setBoots(Armor boots) {this.boots = boots;}
    public Weapon getSword() {return sword;}
    public void setSword(Weapon sword) {this.sword = sword;}
    public Weapon getWand() {return wand;}
    public void setWand(Weapon wand) {this.wand = wand;}
    public ArrayList<Accessory> getAccessories() {return accessories;}
    public int getGold() {return gold;}
    public void setGold(int gold) {this.gold = gold;}
}
