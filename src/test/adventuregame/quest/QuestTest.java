package adventuregame.quest;

import adventuregame.entities.EnemyAttack;
import adventuregame.entities.Monster;
import adventuregame.entities.Player;
import adventuregame.items.Weapon;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class QuestTest {
    Quest quest1;
    Quest quest2;
    Monster target1;
    Monster target2;
    Player player;
    Weapon sword;

    @Before
    public void setUp(){
        player = new Player();
        EnemyAttack physAttack = new EnemyAttack(".",10,0,0.5);
        EnemyAttack magicAttack = new EnemyAttack(".",0,10,0.5);
        target1 = new Monster("1","1",100,0,0,physAttack,magicAttack,".",".",true);
        target2 = new Monster("2","2",1,0,0,physAttack,magicAttack,".",".",true);
        sword = new Weapon(".","sword",".",".");
        sword.setPhysDmg(1);
        quest1 = new Quest("1","1",100,"1",".");
        quest1.setTarget(target1);
        quest2 = new Quest("2","2",10,"2",".");
        quest2.setTarget(target2);
        player.addQuest(quest1);
        player.addQuest(quest2);
    }

    @Test
    public void testCheckPlayerQuestCompletion(){
        Quest.checkPlayerQuestCompletion(player);
        assertEquals("quest complete fullhp", 2, player.getQuests().size());
        target2.damageWithAttack(sword.toAttack(player));
        Quest.checkPlayerQuestCompletion(player);
        assertEquals("quest complete target2 dead",1, player.getQuests().size());
        assertEquals("quest complete target2 dead reward",30,player.getInventory().getGold());
        target1.damageWithAttack(sword.toAttack(player));
        Quest.checkPlayerQuestCompletion(player);
        assertEquals("quest complete target1 not dead", 1, player.getQuests().size());
        assertEquals("quest complete target1 not dead reward",30,player.getInventory().getGold());
    }
}
