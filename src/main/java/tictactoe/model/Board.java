package tictactoe.model;

import java.util.Objects;

public final class Board
{
    public static final int SIZE = 3;
    public static final int SQUARE_COUNT = SIZE * SIZE;

    private final Mark[][] squares = new Mark[SIZE][SIZE];


    public boolean placeMark(int position, Mark mark)
    {
        Objects.requireNonNull(mark);
        // this checks the mark being placed is an actual X or O. otherwise throws an null pointer exception. the null would mean an
        //        // empty square

        if (position < 1 || position > SQUARE_COUNT)
        {
            return false;
        }

        int row = (position - 1) / SIZE;
        int column = (position - 1) % SIZE;

        /* to get row 0 for pos= 3->[0][2]  */

        if (squares[row][column] != null)
        {
            return false;
        }

        squares[row][column] = mark;
        return true;
    }

}
