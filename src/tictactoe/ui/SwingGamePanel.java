package tictactoe.ui;
import java.awt.*;
import javax.swing.*;
import java.util.function.IntConsumer;
import tictactoe.model.Board;
import tictactoe.model.Mark;

public final class SwingGamePanel extends JPanel implements GameDisplay {
    private static final Color BACKGROUND = new Color(0x171824);
    private static final Color TILE = new Color(0x252739);
    private static final Color TILE_HOVER = new Color(0x34374F);
    private static final Color TILE_PRESSED = new Color(0x424662);
    private static final Color TEXT = new Color(0xF2F3FA);
    private static final Color X_COLOR = new Color(0x8EE5D2);
    private static final Color O_COLOR = new Color(0xFFC881);

    private final GameButton[] squares = new GameButton[Board.SQUARE_COUNT];
    private final GameButton newRound = new GameButton("New round", 14);
    private final JLabel status = new JLabel();

    public SwingGamePanel() {
        super(new BorderLayout(0, 20));
        setBackground(BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JLabel title = new JLabel("Tic-Tac-Toe");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        title.setForeground(TEXT);
        newRound.setPreferredSize(new Dimension(112, 36));

        JPanel header = new JPanel(new BorderLayout(20, 0));
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(newRound, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(new GridLayout(Board.SIZE, Board.SIZE, 8, 8));
        boardPanel.setOpaque(false);

        // creates real button for every cell in GameButton array
        for (int index = 0; index < squares.length; index++) {
             GameButton square = new GameButton("", 50);
            square.setPreferredSize(new Dimension(110, 110));
            square.setEnabled(false);
            squares[index] = square;
            boardPanel.add(square);
        }

        add(boardPanel, BorderLayout.CENTER);

        status.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        footer.setOpaque(false);
        footer.add(status);
        add(footer, BorderLayout.SOUTH);
    }

    public void onSquareSelected(IntConsumer action)
    {
        for (int index = 0; index < squares.length; index++)
        {
            int position = index + 1;
            squares[index].addActionListener(event -> action.accept(position));
        }
    }

    public void onNewRound(Runnable action) {
    newRound.addActionListener(event -> action.run());
    }

public Mark choosePlayerOneMark() {
    Mark[] sides = {Mark.X, Mark.O};
    int selected = JOptionPane.showOptionDialog(this,
            "Choose Player 1's mark. Player 2 gets the other mark. X moves first.",
            "Choose sides", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
            null, sides, Mark.X);
    return selected == JOptionPane.CLOSED_OPTION ? null : sides[selected];
}

    @Override
    public void showBoard(Board board, boolean roundOver)
    {
        for (int index = 0; index < squares.length; index++)
        {
            Mark mark = board.markAt(index / Board.SIZE, index % Board.SIZE);
            GameButton square = squares[index];
            square.setText(mark == null ? "" : mark.name());
            square.setForeground(colorFor(mark));
            square.setEnabled(!roundOver && mark == null);
            square.getAccessibleContext().setAccessibleName(
                    "Square " + (index + 1) + (mark == null ? ", empty" : ", " + mark));
        }
    }

    @Override
    public void showStatus(String message, Mark playerMark)
    {
        status.setText(message);
        status.setForeground(colorFor(playerMark));
    }

    private static Color colorFor(Mark mark)
    {
        if (mark == Mark.X)
        {
            return X_COLOR;
        }
        if (mark == Mark.O)
        {
            return O_COLOR;
        }
        
        return TEXT;
    }

    private static final class GameButton extends JButton
    {
        GameButton(String text, int fontSize)
        {
            super(text);
            setFont(new Font(Font.SANS_SERIF, Font.BOLD, fontSize));
            setForeground(TEXT);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D drawing = (Graphics2D) graphics.create();
            try
            {
                drawing.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                drawing.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                Color fill = TILE;
                if (isEnabled() && getModel().isArmed() && getModel().isPressed()) {
                    fill = TILE_PRESSED;
                } else if (isEnabled() && getModel().isRollover()) {
                    fill = TILE_HOVER;
                }

                drawing.setColor(fill);
                drawing.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);

                if (isFocusOwner()) {
                    drawing.setColor(TEXT);
                    drawing.drawRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 14, 14);
                }

                drawing.setColor(getForeground());
                drawing.setFont(getFont());
                FontMetrics metrics = drawing.getFontMetrics();
                int textX = (getWidth() - metrics.stringWidth(getText())) / 2;
                int textY = (getHeight() - metrics.getHeight()) / 2 + metrics.getAscent();
                drawing.drawString(getText(), textX, textY);
            }

            finally
            {
                drawing.dispose();
            }
        }
    }
}
