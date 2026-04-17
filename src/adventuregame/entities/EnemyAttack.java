package adventuregame.entities;

import java.io.Serializable;

public class EnemyAttack extends Attack implements Serializable {
    private String name;
    private double chance;

    public EnemyAttack(String name, int physDmg, int magicDmg, double chance) {
        super(physDmg, magicDmg);
        this.name = name;
        this.chance = chance;
    }
    public double getChance() {return chance;}
    public String getName() {return name;}
}
