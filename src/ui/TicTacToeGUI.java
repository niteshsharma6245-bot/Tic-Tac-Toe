package ui;

import logic.GameLogic;

import javax.swing.*;
import java.awt.*;

public class TicTacToeGUI extends JFrame {

    private JButton[][] buttons = new JButton[3][3];
    private char[][] board = new char[3][3];

    private char currentPlayer = 'X';

    public TicTacToeGUI() {

        setTitle("Tic Tac Toe");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 3));

        initializeBoard();

        setVisible(true);
    }

    private void initializeBoard() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                JButton button = new JButton("");

                button.setFont(new Font("Arial", Font.BOLD, 60));

                int row = i;
                int col = j;

                button.addActionListener(e -> handleMove(row, col));

                buttons[i][j] = button;

                add(button);
            }
        }
    }

    private void handleMove(int row, int col) {

        if (board[row][col] != '\0')
            return;

        board[row][col] = currentPlayer;

        buttons[row][col].setText(String.valueOf(currentPlayer));

        if (GameLogic.checkWinner(board, currentPlayer)) {

            JOptionPane.showMessageDialog(
                    this,
                    currentPlayer + " Wins!"
            );

            resetBoard();
            return;
        }

        if (GameLogic.isBoardFull(board)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Game Draw!"
            );

            resetBoard();
            return;
        }

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    private void resetBoard() {

        currentPlayer = 'X';

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                board[i][j] = '\0';

                buttons[i][j].setText("");
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                TicTacToeGUI::new
        );
    }
}
