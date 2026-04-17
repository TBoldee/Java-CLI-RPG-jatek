package adventuregame.entities;

import adventuregame.items.Weapon;

import java.io.Serializable;
import java.util.Random;

public class Monster extends Damageable implements Serializable {
    private String internalName;
    private EnemyAttack physAttack;
    private EnemyAttack magicAttack;
    private String description;
    private String location;
    private boolean active;

    public Monster(String name,String internalName, int maxHealth, int physDef, int magicDef, EnemyAttack physAttack, EnemyAttack magicAttack, String description, String location, boolean active) {
        super(name,maxHealth,maxHealth,physDef,magicDef);
        this.internalName = internalName;
        this.physAttack = physAttack;
        this.magicAttack = magicAttack;
        this.description = description;
        this.location = location;
        this.active = active;
    }

    public EnemyAttack chooseAttack(){
        Random rand = new Random();
        int rng = rand.nextInt(1,100+1);
        if (rng <= physAttack.getChance()) return physAttack;
        else return magicAttack;
    }

    public String getLocation() {return location;}
    public String getDescription() {return description;}
    public String getInternalName() {return internalName;}
    public boolean isActive() {return active;}
    public boolean isInactive() {return !isActive();}
    public void setActive(boolean active) {this.active = active;}
}
