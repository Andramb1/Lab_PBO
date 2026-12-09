
package com.ibik.pbo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements MouseListener {

    JPanel board;
    JLabel scoreLabel;
    int scoreX = 0;
    int scoreO = 0;
    String player = "X";

    public TicTacToe() {
        setTitle("Tic Tac Toe");
        setSize(350, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        scoreLabel = new JLabel("Score X: 0    O: 0", SwingConstants.CENTER);
        board = new JPanel(new GridLayout(3, 3, 5, 5));

        for (int i = 0; i < 9; i++) {
            JButton button = new JButton("");
            button.setFont(new Font("Arial", Font.BOLD, 35));
            button.addMouseListener(this);
            board.add(button);
        }

        add(scoreLabel, BorderLayout.NORTH);
        add(board, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        JButton button = (JButton) e.getSource();

        if (!button.getText().isEmpty()) {
            return;
        }

        button.setText(player);

        if (cekMenang()) {
            if (player.equals("X")) {
                scoreX++;
            } else {
                scoreO++;
            }

            scoreLabel.setText("Score X: " + scoreX + "    O: " + scoreO);
            JOptionPane.showMessageDialog(this, player + " got point 1");
            resetBoard();
            return;
        }

        boolean penuh = true;

        for (Component component : board.getComponents()) {
            JButton b = (JButton) component;
            if (b.getText().isEmpty()) {
                penuh = false;
                break;
            }
        }

        if (penuh) {
            JOptionPane.showMessageDialog(this, "Draw!");
            resetBoard();
            return;
        }

        player = player.equals("X") ? "O" : "X";
    }

    boolean cekMenang() {
        JButton[] buttons = new JButton[9];

        for (int i = 0; i < 9; i++) {
            buttons[i] = (JButton) board.getComponent(i);
        }

        int[][] kombinasi = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };

        for (int[] k : kombinasi) {
            String a = buttons[k[0]].getText();

            if (!a.isEmpty() &&
                a.equals(buttons[k[1]].getText()) &&
                a.equals(buttons[k[2]].getText())) {
                return true;
            }
        }

        return false;
    }

    void resetBoard() {
        for (Component component : board.getComponents()) {
            JButton button = (JButton) component;
            button.setText("");
        }

        player = "X";
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToe());
    }
}
