
package com.ibik.pbo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KeyListenerGame extends JFrame implements KeyListener {

    int x = 150;
    int y = 120;
    int speed = 10;
    boolean berubah = false;

    JPanel panel;

    public KeyListenerGame() {
        setTitle("Contoh Key Listener");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.setColor(Color.BLUE);
                g.fillRect(0, 0, getWidth(), getHeight());

                if (berubah) {
                    g.setColor(Color.YELLOW);
                } else {
                    g.setColor(Color.WHITE);
                }

                g.fillOval(x, y, 45, 30);

                g.setColor(Color.BLACK);
                g.fillOval(x + 30, y + 10, 5, 5);
            }
        };

        panel.setFocusable(true);
        panel.addKeyListener(this);

        add(panel);

        setVisible(true);
        panel.requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
            x -= speed;
        }

        if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            x += speed;
        }

        if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
            y -= speed;
        }

        if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
            y += speed;
        }

        if (x < 0) {
            x = panel.getWidth() - 45;
            berubah = !berubah;
        }

        if (x > panel.getWidth() - 45) {
            x = 0;
            berubah = !berubah;
        }

        if (y < 0) {
            y = panel.getHeight() - 30;
            berubah = !berubah;
        }

        if (y > panel.getHeight() - 30) {
            y = 0;
            berubah = !berubah;
        }

        panel.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KeyListenerGame());
    }
}
