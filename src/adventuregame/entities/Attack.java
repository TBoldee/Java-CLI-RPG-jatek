package adventuregame.entities;

import java.io.Serializable;

public class Attack implements Serializable {
    protected int physDmg;
    protected int magicDmg;
    protected int pureMagicDmg;

    public Attack(int physDmg, int magicDmg) {
        this.physDmg = physDmg;
        this.magicDmg = magicDmg;
        this.pureMagicDmg = 0;
    }
    public Attack(int physDmg, int magicDmg, int pureMagicDmg) {
        this.physDmg = physDmg;
        this.magicDmg = magicDmg;
        this.pureMagicDmg = pureMagicDmg;
    }

    public int getPhysDmg() {return physDmg;}
    public int getMagicDmg() {return magicDmg;}
    public int getPureMagicDmg() {return pureMagicDmg;}
}
