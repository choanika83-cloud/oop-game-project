package tictactoe.player;

import tictactoe.model.Mark;

public abstract class Player
{
    private final Mark mark;

    protected Player(Mark mark)
    {
        this.mark = mark;
    }

    public final Mark mark()
    {
        return mark;
    }

    public abstract String displayName();


}
