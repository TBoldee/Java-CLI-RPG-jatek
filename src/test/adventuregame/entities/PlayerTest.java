package adventuregame.entities;

import adventuregame.areas.Node;
import adventuregame.items.Armor;
import adventuregame.quest.Quest;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class PlayerTest {
    Player player;
    Armor helmet;
    Attack attack;
    Quest quest;
    Node node1;
    Node node2;
    Node node3;

    @Before
    public void setUp() {
        player = new Player();
        helmet = new Armor("helmet","helmet",".",".");
        helmet.setMagicDef(1);
        helmet.setPhysDef(4);
        attack = new Attack(100,100);
        quest = new Quest(".",".",0,".",".");
        node1 = new Node("node1");
        node2 = new Node("node2");
        node3 = new Node("node3");
        node1.setLeft(node2);
        node1.setRight(node3);
        node2.setParent(node1);
        node3.setParent(node1);
        player.move(node2);
    }

    @Test
    public void testRevive(){
        Node start = player.getLocation();
        player.damageWithAttack(attack);
        player.revive();
        assertEquals("player revive zone",player.getLocation(),start.getParent());
        assertEquals("player revive health",player.getCurrentHealth(),player.getMaxHealth());
    }

    @Test
    public void testMove(){
        Node start = player.getLocation();
        player.move("back");
        assertEquals("player move back1",player.getLocation(),start.getParent());
        player.move("back");
        assertEquals("player move back2",player.getLocation(),node1);
        player.move("node3");
        assertEquals("player move node3",player.getLocation(),node3);
        player.move("gmjjdngjdfg");
        assertEquals("player move gibberish",player.getLocation(),node3);
        player.move("back");
        assertEquals("player move back3",player.getLocation(),node1);
    }

    @Test
    public void testAddQuest(){
        player.addQuest(quest);
        assertFalse("player addquest quest added",player.getQuests().isEmpty());
    }

    @Test
    public void testRemoveQuest(){
        player.addQuest(quest);
        player.removeQuest(quest);
        assertTrue("player removequest quest removed",player.getQuests().isEmpty());

    }
}
