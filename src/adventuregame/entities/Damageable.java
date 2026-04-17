package adventuregame.entities;

import java.io.Serializable;

public abstract class Damageable implements Serializable {
    protected String name;
    protected int currentHealth;
    protected int maxHealth;
    protected int physDef;
    protected int magicDef;
    protected int shieldAmount;

    public Damageable(String name, int currentHealth, int maxHealth, int physDef, int magicDef) {
        this.name = name;
        this.currentHealth = currentHealth;
        this.maxHealth = maxHealth;
        this.physDef = physDef;
        this.magicDef = magicDef;
        this.shieldAmount = 0;
    }

    private void damage(int damage) {
        if (damage < 0) return;
        int shieldDamage = Math.min(damage, shieldAmount);
        shieldAmount -= shieldDamage;
        if (shieldDamage > 0) {
            System.out.println("Shielded "+shieldDamage+" damage.");
            damage -= shieldDamage;
        }
        currentHealth -= damage;
        System.out.println(name+" took "+damage+" damage.");
        if (currentHealth <= 0) {
            currentHealth = 0;
            System.out.println(name+" died.");
        }
    }

    public void damageWithAttack(Attack attack){
        int physTaken = Math.max(attack.getPhysDmg()-physDef,0);
        int magicTaken = Math.max(attack.getMagicDmg()-magicDef,0);
        damage(physTaken + magicTaken + attack.getPureMagicDmg());
    }

    public void healToFull(){currentHealth = maxHealth;}

    public void defend(){
        shieldAmount = (int) Math.max(5, (physDef + magicDef)/1.5);
        System.out.println(name+" used Defend. Shielded for "+shieldAmount+".");
    }

    public String getName(){return name;}
    public int getCurrentHealth() {return currentHealth;}
    public void setCurrentHealth(int currentHealth) {this.currentHealth = currentHealth;}
    public int getMaxHealth() {return maxHealth;}
    public void setMaxHealth(int maxHealth) {this.maxHealth = maxHealth;}
    public int getPhysDef() {return physDef;}
    public void setPhysDef(int physDef) {this.physDef = physDef;}
    public int getMagicDef() {return magicDef;}
    public void setMagicDef(int magicDef) {this.magicDef = magicDef;}
    public int getShieldAmount() {return shieldAmount;}
    public void setShieldAmount(int shieldAmount) {this.shieldAmount = shieldAmount;}
}
