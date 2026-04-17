package adventuregame.gamemanagement;

import adventuregame.areas.*;
import adventuregame.entities.EnemyAttack;
import adventuregame.entities.Monster;
import adventuregame.entities.Player;
import adventuregame.items.*;
import adventuregame.quest.Quest;

import java.io.*;
import java.util.ArrayList;

public class FileReading {

    public static ArrayList<Item> itemReading(){
        try {
            FileReader fr = new FileReader("items.txt");
            BufferedReader br = new BufferedReader(fr);
            ArrayList<String> listOfItemProperties;
            ArrayList<Item> items = new ArrayList<>();
            Item item = null;
            while (br.ready()) {
                listOfItemProperties = new ArrayList<>();
                String line = br.readLine();
                String[] linesplit = line.split("-"); //'item'-itemclass
                if (linesplit[0].equalsIgnoreCase("item")){
                    while (br.ready() && !(line = br.readLine()).isEmpty()) {
                        listOfItemProperties.add(line.split("-",2)[1]);
                    }
                    switch (linesplit[1]){
                        case "armor":
                            item = new Armor(listOfItemProperties);
                            break;
                        case "weapon":
                            item = new Weapon(listOfItemProperties);
                            break;
                        case "accessory":
                            item = new Accessory(listOfItemProperties);
                            break;
                        case "basic":
                            item = new BasicItem(listOfItemProperties);
                    }
                    if (item != null) items.add(item);
                }
            }
            br.close();
            return items;
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
        return null;
    }

    public static ArrayList<Node> areaReading(){
        ArrayList<Node> treeNodes = new ArrayList<>();
        try{
            FileReader fr = new FileReader("areas.txt");
            BufferedReader br = new BufferedReader(fr);
            while(br.ready()){
                String line = br.readLine();
                String[] linesplit = line.split(" ",2);
                if (linesplit[0].equalsIgnoreCase("area")){
                        Node newNode = new Node(linesplit[1]);
                        newNode.setParentName(br.readLine());
                        newNode.setDescription(br.readLine());
                        newNode.setOpen(Boolean.parseBoolean(br.readLine().split("-",2)[1]));
                        treeNodes.add(newNode);
                }
            }
            br.close();
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
        return treeNodes;
    }

    public static ArrayList<Monster> monsterReading(){
        ArrayList<Monster> monsters = new ArrayList<>();
        try{
            FileReader fr = new FileReader("monsters.txt");
            BufferedReader br = new BufferedReader(fr);
            while(br.ready()){
                String line = br.readLine();
                String[] linesplit = line.split(" ",2);
                if (linesplit[0].equalsIgnoreCase("monster")){
                    String name = linesplit[1];
                    String internalName = br.readLine();
                    int hp = Integer.parseInt(br.readLine().split("-")[1]);
                    int physDef = Integer.parseInt(br.readLine().split("-")[1]);
                    int magicDef = Integer.parseInt(br.readLine().split("-")[1]);
                    String[] attackData = br.readLine().split("-");
                    EnemyAttack physAttack = new EnemyAttack(attackData[1],Integer.parseInt(attackData[2]),0,Double.parseDouble(attackData[3]));
                    attackData = br.readLine().split("-");
                    EnemyAttack magicAttack = new EnemyAttack(attackData[1],0,Integer.parseInt(attackData[2]),Double.parseDouble(attackData[3]));
                    String description = br.readLine().split("-",2)[1];
                    String location = br.readLine().split("-",2)[1];
                    boolean active = Boolean.parseBoolean(br.readLine().split("-",2)[1]);
                    monsters.add(new Monster(name,internalName, hp, physDef, magicDef, physAttack, magicAttack, description, location, active));
                }
            }
            br.close();
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
        return monsters;
    }

    public static ArrayList<Quest> questReading(){
        ArrayList<Quest> quests = new ArrayList<>();
        try{
            FileReader fr = new FileReader("quests.txt");
            BufferedReader br = new BufferedReader(fr);
            while(br.ready()){
                String line = br.readLine();
                String[] linesplit = line.split("-",2);
                if (linesplit[0].equalsIgnoreCase("quest")){
                    String name = linesplit[1];
                    String description = br.readLine();
                    int reward = Integer.parseInt(br.readLine().split("-")[1]);
                    String targetName = br.readLine().split("-")[1];
                    String loc = br.readLine().split("-")[1];
                    quests.add(new Quest(name, description, reward, targetName, loc));
                }
            }
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
        return quests;
    }

    public static ArrayList<GroundObject> groundObjectReading(){
        ArrayList<GroundObject> groundObjects = new ArrayList<>();
        ArrayList<ObjectEffect> objectEffects = new ArrayList<>();
        ObjectEffect objectEffect = null;
        try{
            FileReader fr = new FileReader("groundobjects.txt");
            BufferedReader br = new BufferedReader(fr);
            while(br.ready()){
                String line = br.readLine();
                String[] linesplit = line.split("-",2);
                if (linesplit[0].equalsIgnoreCase("groundobject")){
                    String description = br.readLine().split("-",2)[1];
                    String location = br.readLine().split("-",2)[1];
                    groundObjects.add(new GroundObject(linesplit[1], description, location));
                } else if (linesplit[0].equalsIgnoreCase("objecteffect")){
                    String target = br.readLine().split("-",2)[1];
                    String parentObject = br.readLine().split("-",2)[1];
                    switch (linesplit[1]){
                        case "spawnereffect":
                            objectEffect = new SpawnerEffect(target,parentObject);
                            break;
                        case "unlockereffect":
                            objectEffect = new UnlockerEffect(target,parentObject);
                            break;
                    }
                    if (objectEffect != null) objectEffects.add(objectEffect);
                }
            }
            for (ObjectEffect oe : objectEffects) {
                for (GroundObject go : groundObjects) {
                    if (oe.getParentObjectName().equalsIgnoreCase(go.getName())){
                        oe.setParentObject(go);
                        go.addObjectEffect(oe);
                        break;
                    }
                }
            }
            br.close();
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
        return groundObjects;
    }

    public static GameState gameLoading(){
        try{
            FileInputStream fr = new FileInputStream("save.txt");
            ObjectInputStream in = new ObjectInputStream(fr);
            AreaTree tree = (AreaTree) in.readObject();
            Player p = (Player) in.readObject();
            in.close();
            return new GameState(p,tree);
        } catch (FileNotFoundException e){
            System.out.println("Save file not found.");
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
        return null;
    }
}
