package adventuregame.entities;

import adventuregame.items.Weapon;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DamageableTest {
    Damageable monster1;
    Damageable monster2;
    Player player;
    Weapon sword;
    Weapon wand;
    @Before
    public void setUp() {
        player = new Player();
        player.setPhysBoost(3);
        player.setMagicBoost(3);
        EnemyAttack physAttack = new EnemyAttack(".",10,0,0.5);
        EnemyAttack magicAttack = new EnemyAttack(".",0,10,0.5);
        monster1 = new Monster("1","1",100,5,5,physAttack,magicAttack,".",".",true);
        monster2 = new Monster("2","2",5,2,2,physAttack,magicAttack,".",".",true);
        sword = new Weapon(".","sword",".",".");
        sword.setPhysDmg(10);
        sword.setPureMagicDmg(2);
        wand = new Weapon(".","wand",".",".");
        wand.setMagicDmg(10);
    }

    @Test
    public void testDamageWithAttack(){
        monster1.damageWithAttack(sword.toAttack(player));
        assertEquals("damage monster1 sword",90,monster1.getCurrentHealth());
        monster1.damageWithAttack(wand.toAttack(player));
        assertEquals("damage monster1 wand",82,monster1.getCurrentHealth());
        monster2.damageWithAttack(sword.toAttack(player));
        assertEquals("damage monster2 sword",0,monster2.getCurrentHealth());
        monster2.damageWithAttack(wand.toAttack(player));
        assertEquals("damage monster2 wand",0,monster2.getCurrentHealth());
    }

    @Test
    public void testHealToFull(){
        monster1.damageWithAttack(sword.toAttack(player));
        monster1.healToFull();
        monster2.damageWithAttack(sword.toAttack(player));
        monster2.healToFull();
        assertEquals("heal monster1",monster1.getMaxHealth(),monster1.getCurrentHealth());
        assertEquals("heal monster2",monster2.getMaxHealth(),monster2.getCurrentHealth());
    }

    @Test
    public void defendTest(){
        player.defend();
        player.damageWithAttack(sword.toAttack(player));
        assertEquals("defend player sword",10,player.getCurrentHealth());
        player.healToFull();
        player.defend();
        player.damageWithAttack(wand.toAttack(player));
        assertEquals("defend player wand1",12,player.getCurrentHealth());
        player.defend();
        player.damageWithAttack(wand.toAttack(player));
        assertEquals("defend player wand2",4,player.getCurrentHealth());
    }
}
