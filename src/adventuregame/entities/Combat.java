package adventuregame.entities;

import adventuregame.gamemanagement.GameState;
import adventuregame.areas.Node;
import adventuregame.commands.*;
import adventuregame.quest.Quest;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Combat {

    public static void fight(GameState gameState) {
        try{
            Player p = gameState.getPlayer();
            Node fightLocation = p.getLocation();
            ArrayList<Monster> monsters = p.getLocation().getMonsters();
            Monster monster = monsters.getFirst();
            if (monster.isInactive()) return;
            monster.healToFull();
            HashSet<Command> combatCommands = new HashSet<>();
            combatCommandsInitializer(combatCommands);
            Scanner input = new Scanner(System.in);

            System.out.println("\nCombat started! You are fighting: "+monster.getName());
            while (p.getCurrentHealth() > 0){
                System.out.println("It's your turn!");
                System.out.println("Enemy health: "+monster.getCurrentHealth()+"/"+monster.getMaxHealth());
                while (p.getActionPoint() > 0){
                    String[] line = input.nextLine().split(" ");
                    for (Command c : combatCommands) {
                        if (line[0].equals(c.getName())) {
                            c.action(line,gameState);
                            p.setActionPoint(p.getActionPoint()-c.getActionPointCost());
                            break;
                        }
                    }
                }
                p.setActionPoint(1);
                if (monster.getCurrentHealth() == 0) {
                    System.out.println("Combat is over.");
                    fightLocation.removeMonster(monster);
                    break;
                }
                TimeUnit.SECONDS.sleep(1);
                System.out.println("It's the enemy's turn!");
                EnemyAttack enemyAttack = monster.chooseAttack();
                System.out.println(monster.getName()+" uses "+enemyAttack.getName()+".");
                p.damageWithAttack(enemyAttack);
            }
            if (p.getCurrentHealth() == 0) p.revive();
            else p.healToFull();
            p.setShieldAmount(0);
            Quest.checkPlayerQuestCompletion(p);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    private static void combatCommandsInitializer(HashSet<Command> combatCommands){
        combatCommands.add(new adventuregame.commands.Attack());
        combatCommands.add(new Stats());
        combatCommands.add(new Inventory());
        combatCommands.add(new Equip(1));
        combatCommands.add(new Inspect());
        combatCommands.add(new Unequip());
        combatCommands.add(new Defend());
    }
}
