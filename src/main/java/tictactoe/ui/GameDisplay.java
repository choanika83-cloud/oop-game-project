package tictactoe.ui;

import tictactoe.model.Board;
import tictactoe.model.Mark;

public interface GameDisplay
{
    void showBoard(Board board, boolean roundOver);
    void showStatus(String message, Mark playerMark);
}
