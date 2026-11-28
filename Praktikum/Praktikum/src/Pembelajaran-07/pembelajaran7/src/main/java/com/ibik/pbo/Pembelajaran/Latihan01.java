package com.ibik.pbo.Pembelajaran;
import javax.swing.*;
import java.awt.*;

public class Latihan01 extends JFrame {

    public Latihan01() {
        setTitle("Latihan 01");
        setSize(400, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnHello = new JButton("ハロー");
        JButton btnEveryone = new JButton("ทุกคน");
        JButton btnIBIK = new JButton("IBIK");

        btnHello.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "ハロー is a word for 'Hello'",
                "You just click ハロー",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        btnEveryone.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "ทุกคน is a word for 'Everyone'",
                "You just click ทุกคน",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        btnIBIK.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
                "You just click IBIK",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        JPanel panel = new JPanel(new FlowLayout());

        panel.add(btnHello);
        panel.add(btnEveryone);
        panel.add(btnIBIK);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Latihan01();
    }
}
