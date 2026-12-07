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
        TicTacToeGame game = new TicTacToeGame(display, new HumanPlayer("Player 1", Mark.X), new HumanPlayer("Player 2", Mark.O));
        display.onSquareSelected(game::playMove);
        game.start();

        JFrame window = new JFrame("Tic-Tac-Toe");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(true);
        window.setLocationRelativeTo(null);
        window.setSize(400,450);
        window.setContentPane(display);
        window.setResizable(true);
        window.pack();
        window.setVisible(true);
    }

}