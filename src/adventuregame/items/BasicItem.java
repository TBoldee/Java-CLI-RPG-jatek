package adventuregame.items;

import adventuregame.entities.Player;

import java.io.Serializable;
import java.util.ArrayList;

public class BasicItem extends Item implements Serializable {
    public BasicItem(String na, String typ, String desc, String loc) {
        super(na,typ,desc,loc);
    }

    public BasicItem(ArrayList<String> listOfItemProperties) {
        super(listOfItemProperties.get(0),listOfItemProperties.get(1),listOfItemProperties.get(2),listOfItemProperties.get(3));
        if (listOfItemProperties.size()>4) this.setPrice(Integer.parseInt(listOfItemProperties.get(4)));
    }

    @Override
    public void equip(Player p) {
        System.out.println("This kind of item can not be equipped.");
    }

    @Override
    public void unequip(Player p) {}
}
