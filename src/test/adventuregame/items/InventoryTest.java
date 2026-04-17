package adventuregame.items;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class InventoryTest {
    Inventory inv;
    Item item1, item2, item3;

    @Before
    public void setUp() {
        inv = new Inventory();
        item1 = new Armor("1","helmet",".",".");
        item2 = new Armor("2","chestplate",".",".");
        item3 = new Armor("3","boots",".",".");
    }

    @Test
    public void testStore(){
        ArrayList<Item> items = inv.getItems();
        assertFalse("inventory store empty",items.contains(item1) || items.contains(item2) || items.contains(item3));
        inv.store(item1);
        assertTrue("inventory store item1",items.contains(item1));
        assertFalse("inventory store item1",items.contains(item2) || items.contains(item3));
        inv.store(item2);
        assertTrue("inventory store item1, item2",items.contains(item1) && items.contains(item2));
        assertFalse("inventory store item2, item3",items.contains(item3));
        inv.store(item3);
        assertTrue("inventory store item1, item2, item3",items.contains(item1) && items.contains(item2) && items.contains(item3));
    }

    @Test
    public void addGoldTest(){
        assertEquals("inventory addgold 0",20,inv.getGold());
        inv.addGold(3);
        assertEquals("inventory addgold 3",23,inv.getGold());
        inv.addGold(0);
        assertEquals("inventory addgold 3 + 0",23,inv.getGold());
    }

    @Test
    public void removeGoldTest(){
        inv.addGold(100);
        inv.removeGold(20);
        assertEquals("inventory removegold 120 - 20",100,inv.getGold());
        inv.removeGold(10);
        assertEquals("inventory removegold 100 - 10",90,inv.getGold());
        inv.removeGold(0);
        assertEquals("inventory removegold 90 - 0",90,inv.getGold());
    }

}
