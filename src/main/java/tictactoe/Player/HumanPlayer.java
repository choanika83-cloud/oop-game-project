package tictactoe.Player;

import tictactoe.model.Mark;

public final class HumanPlayer extends Player {
    private final String name;

    public HumanPlayer(String name, Mark mark) {
        super(mark);
        this.name = name;
    }

    @Override
    public String displayName()
    {
        return name + " (" + mark() + ")";
    }
}