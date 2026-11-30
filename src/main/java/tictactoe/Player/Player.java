package tictactoe.Player;

import tictactoe.model.Mark;

public abstract class Player
{
    private final Mark mark;

    protected Player(Mark mark) {
        this.mark = mark;
    }

    public final Mark mark() {
        return mark;
    }

    public abstract String displayName();

    public static final class HumanPlayer extends Player
    {
        private final String name;

        public HumanPlayer(String name, Mark mark)
        {
            super(mark);
            this.name = name;
        }

        @Override
        public String displayName() {
            return name + " (" + mark() + ")";
        }
    }
}
