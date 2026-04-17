package adventuregame.items;

import adventuregame.entities.Player;

public interface Equipable {
    void equip(Player p);
    void unequip(Player p);
}
