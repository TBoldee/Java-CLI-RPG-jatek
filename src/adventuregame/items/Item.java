package adventuregame.items;

import java.io.Serializable;

public abstract class Item implements Equipable, Serializable {
    protected String name;
    protected String type;
    protected String description;
    protected String location;
    protected int price;
    public Item(String na, String typ, String desc, String loc) {
        name = na;
        type = typ;
        description = desc;
        location = loc;
        price = 0;
    }
    public Item(){
        name = type = description = null;
    }

    public String getType() {return type;}
    public void setType(String typ){type = typ;}
    public String getName() {return name;}
    public void setName(String na){name = na;}
    public String getDescription() {return description;}
    public void setDescription(String desc){description = desc;}
    public String toString(){return name;}
    public String getLocation() {return location;}
    public int getPrice() {return price;}
    public void setPrice(int p){price = p;}

}
