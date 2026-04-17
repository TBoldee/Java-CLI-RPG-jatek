package adventuregame.commands;

import adventuregame.gamemanagement.GameState;

public abstract class Command {
    private final int actionPointCost;
    private final String name;
    public Command(String na) {
        name = na;
        actionPointCost = 0;
    }
    public Command(String na, int cost) {
        name = na;
        actionPointCost = cost;
    }

    public abstract void action(String[] cmd, GameState gameState);

    public String getName() {return name;}
    public int getActionPointCost() {return actionPointCost;}
}
