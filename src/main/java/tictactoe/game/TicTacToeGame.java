package tictactoe.game;

import tictactoe.model.Board;
import tictactoe.player.Player;
import tictactoe.ui.GameDisplay;

public final class TicTacToeGame {
    private final GameDisplay display;
    private final Player playerOne;
    private final Player playerTwo;
    private Board board;
    private Player currentPlayer;
    private boolean roundOver = true;

    public TicTacToeGame(GameDisplay display, Player playerOne, Player playerTwo) {
        this.display = display;
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
    }
    public void start() {
        board = new Board();
        currentPlayer = playerOne;
        roundOver = false;
        display.showBoard(board, roundOver);
        showTurn();
    }

    public void playMove(int position)
    {
        if (roundOver || !board.placeMark(position, currentPlayer.mark()))
        {
            return;
        }

        boolean won = board.hasWinner(currentPlayer.mark());
        roundOver = won || board.isFull();
        display.showBoard(board, roundOver);

        if (won) {
            display.showStatus(currentPlayer.displayName() + " wins!", currentPlayer.mark());
        } else if (roundOver) {
            display.showStatus("It's a draw!", null);
        } else {
            currentPlayer = currentPlayer == playerOne ? playerTwo : playerOne;
            showTurn();
        }
    }

    private void showTurn() {
        display.showStatus(currentPlayer.displayName() + " to move", currentPlayer.mark());
    }
}
