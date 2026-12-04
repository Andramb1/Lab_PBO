package com.suit;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class GameSuit extends JFrame {

    String[] pilihan = {"Batu", "Gunting", "Kertas"};

    int scorePlayer = 0;
    int scoreComputer = 0;

    JLabel lblJudul, lblScore, lblPlayer, lblComputer, lblHasil;
    JButton btnBatu, btnGunting, btnKertas;

    Color warnaLatar   = new Color(30, 41, 59);   
    Color warnaTeks    = Color.WHITE;
    Color warnaJudul   = new Color(250, 204, 21);  
    Color warnaBatu    = new Color(100, 116, 139); 
    Color warnaGunting = new Color(239, 68, 68);   
    Color warnaKertas  = new Color(59, 130, 246);  

    public GameSuit() {
        setTitle("Game Suit");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); 

        getContentPane().setBackground(warnaLatar);

        lblJudul = new JLabel("GAME SUIT");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 24));
        lblJudul.setForeground(warnaJudul);
        lblJudul.setBounds(140, 15, 200, 30);
        add(lblJudul);

        lblScore = new JLabel("Score  Player 0 : 0 Computer");
        lblScore.setFont(new Font("Arial", Font.BOLD, 14));
        lblScore.setForeground(warnaTeks);
        lblScore.setBounds(100, 55, 250, 25);
        add(lblScore);

        lblPlayer = new JLabel("Player : -");
        lblPlayer.setForeground(warnaTeks);
        lblPlayer.setBounds(50, 100, 150, 25);
        add(lblPlayer);

        lblComputer = new JLabel("Computer : -");
        lblComputer.setForeground(warnaTeks);
        lblComputer.setBounds(230, 100, 150, 25);
        add(lblComputer);

        btnBatu = new JButton("Batu");
        btnBatu.setBounds(40, 160, 100, 40);
        btnBatu.setBackground(warnaBatu);
        btnBatu.setForeground(warnaTeks);
        btnBatu.setFocusPainted(false);
        add(btnBatu);

        btnGunting = new JButton("Gunting");
        btnGunting.setBounds(155, 160, 100, 40);
        btnGunting.setBackground(warnaGunting);
        btnGunting.setForeground(warnaTeks);
        btnGunting.setFocusPainted(false);
        add(btnGunting);

        btnKertas = new JButton("Kertas");
        btnKertas.setBounds(270, 160, 100, 40);
        btnKertas.setBackground(warnaKertas);
        btnKertas.setForeground(warnaTeks);
        btnKertas.setFocusPainted(false);
        add(btnKertas);

        lblHasil = new JLabel("Hasil : Silakan pilih!");
        lblHasil.setFont(new Font("Arial", Font.BOLD, 16));
        lblHasil.setForeground(warnaTeks);
        lblHasil.setBounds(110, 230, 250, 30);
        add(lblHasil);

        btnBatu.addActionListener(e -> mainkan("Batu"));
        btnGunting.addActionListener(e -> mainkan("Gunting"));
        btnKertas.addActionListener(e -> mainkan("Kertas"));
    }

    void mainkan(String player) {
        int acak = (int) (Math.random() * 3);
        String computer = pilihan[acak];

        lblPlayer.setText("Player : " + player);
        lblComputer.setText("Computer : " + computer);

        String hasil;
        if (player.equals(computer)) {
            hasil = "Seri!";
            lblHasil.setForeground(warnaJudul); 
        } else if ((player.equals("Batu") && computer.equals("Gunting"))
                || (player.equals("Gunting") && computer.equals("Kertas"))
                || (player.equals("Kertas") && computer.equals("Batu"))) {
            hasil = "Kamu Menang!";
            scorePlayer++;
            lblHasil.setForeground(new Color(74, 222, 128)); 
        } else {
            hasil = "Kamu Kalah!";
            scoreComputer++;
            lblHasil.setForeground(new Color(248, 113, 113)); 
        }

        lblHasil.setText("Hasil : " + hasil);
        lblScore.setText("Score  Player " + scorePlayer + " : " + scoreComputer + " Computer");
    }

    public static void main(String[] args) {
        new GameSuit().setVisible(true);
    }
}