package com.ibik.pbo;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    JTextField email;
    JPasswordField password;

    public Main() {
        setTitle("Login");
        setSize(350, 230);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        email = new JTextField();
        password = new JPasswordField();

        JButton login = new JButton("Login");
        JButton register = new JButton("Register");

        panel.add(new JLabel("Email"));
        panel.add(email);
        panel.add(new JLabel("Password"));
        panel.add(password);
        panel.add(login);
        panel.add(register);

        add(panel);

        login.addActionListener(e -> {
            if (email.getText().isEmpty() || password.getPassword().length == 0) {
                JOptionPane.showMessageDialog(this, "Email dan Password harus diisi");
            } else {
                JOptionPane.showMessageDialog(this, "Selamat datang di Asisten Dosen PBO");
                new FormPenilaian();
                dispose();
            }
        });

        register.addActionListener(e -> {
            JTextField nama = new JTextField();
            JTextField emailDaftar = new JTextField();
            JTextField telepon = new JTextField();

            Object[] fields = {
                "Fullname:", nama,
                "Email:", emailDaftar,
                "Phone:", telepon
            };

            int result = JOptionPane.showConfirmDialog(
                this, fields, "Register", JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {
                if (nama.getText().isEmpty() ||
                    emailDaftar.getText().isEmpty() ||
                    telepon.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Semua data harus diisi");
                } else {
                    email.setText(emailDaftar.getText());
                    JOptionPane.showMessageDialog(this, "Berhasil ditambahkan");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
