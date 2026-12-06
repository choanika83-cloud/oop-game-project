package tictactoe.model;

import java.util.Objects;

public final class Board {
    public static final int SIZE = 3;
    public static final int SQUARE_COUNT = SIZE * SIZE;

    private final Mark[][] squares = new Mark[SIZE][SIZE];
    private int movesPlayed;

    public Mark markAt(int row, int column) {
        return squares[row][column];
    }

    public boolean placeMark(int position, Mark mark) {
        Objects.requireNonNull(mark);
        if (position < 1 || position > SQUARE_COUNT) {
            return false;
        }

        int row = (position - 1) / SIZE;
        int column = (position - 1) % SIZE;
        if (squares[row][column] != null) {
            return false;
        }

        squares[row][column] = mark;
        movesPlayed++;
        return true;
    }

    private boolean matches(Mark mark, int row, int column, int rowStep, int columnStep) {
        for (int index = 0; index < SIZE; index++) {
            if (squares[row][column] != mark) {
                return false;
            }
            row += rowStep;
            column += columnStep;
        }
        return true;

    }

    public boolean hasWinner(Mark mark) {
        Objects.requireNonNull(mark);
        // this checks the mark being placed is an actual X or O. otherwise throws an null pointer exception. the null would mean an
        // empty square

        for (int index = 0; index < SIZE; index++) {
            if (matches(mark, index, 0, 0, 1) || matches(mark, 0, index, 1, 0)) {
                return true;
            }
        }
        return matches(mark, 0, 0, 1, 1) || matches(mark, 0, SIZE - 1, 1, -1);
    }

    public boolean isFull() {
        return movesPlayed == SQUARE_COUNT;
    }
}
