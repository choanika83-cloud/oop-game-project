
package tictactoe;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import tictactoe.game.TicTacToeGame;
import tictactoe.model.Mark;
import tictactoe.player.HumanPlayer;
import tictactoe.ui.SwingGamePanel;

public final class Main
{
    public static void main(String[] args)
    {
                SwingGamePanel display = new SwingGamePanel();
        TicTacToeGame game = new TicTacToeGame(display);
        display.onSquareSelected(game::playMove);
        Runnable chooseSides = () -> chooseSidesAndStart(display, game);
        display.onNewRound(chooseSides);
        display.showStatus("Choose sides to begin", null);

        JFrame window = new JFrame("Tic-Tac-Toe");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setContentPane(display);
        window.setResizable(true);
        window.pack();
        window.setLocationRelativeTo(null);
        window.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent event) {
                chooseSides.run();
            }
        });
        window.setVisible(true);
    }

        private static void chooseSidesAndStart(SwingGamePanel display, TicTacToeGame game) {
        Mark playerOneMark = display.choosePlayerOneMark();
        if (playerOneMark == null) {
            return;
        }

        Mark playerTwoMark = playerOneMark == Mark.X ? Mark.O : Mark.X;
        game.startNewRound(new HumanPlayer("Player 1", playerOneMark),
                new HumanPlayer("Player 2", playerTwoMark));
    }

}




