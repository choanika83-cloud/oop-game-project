package tictactoe.game;

import tictactoe.model.Board;
import tictactoe.player.Player;
import tictactoe.ui.GameDisplay;

public final class TicTacToeGame
{
    private final GameDisplay display;
    private final Player playerOne;
    private final Player playerTwo;
    private Board board;
    private Player currentPlayer;

    public TicTacToeGame(GameDisplay display, Player playerOne, Player playerTwo)
    {
        this.display = display;

        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        // playerOne/playerTwo can be a human or computer player
    }

    public void start() {
        board = new Board();
        currentPlayer = playerOne;
        display.showBoard(board);
        showTurn();
    }

    private void showTurn()
    {
        display.showStatus(currentPlayer.displayName() + " to move", currentPlayer.mark());
    }

    public void playMove(int position)
    {
        if (!board.placeMark(position, currentPlayer.mark()))
        {
            return;
        }

        display.showBoard(board);

        // switch players
        if(currentPlayer== playerOne)
        {
            currentPlayer= playerTwo;
        }
        else
        {
            currentPlayer= playerOne;
        }

        showTurn();
    }


}