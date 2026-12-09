package com.ibik.pbo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FormPenilaian extends JFrame {

    JTextField npm, nama;
    JRadioButton[] nilai;
    ButtonGroup group;
    JTable table;
    DefaultTableModel model;

    public FormPenilaian() {
        setTitle("Form Penilaian Matakuliah PBO");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel kiri = new JPanel();
        kiri.setLayout(new BoxLayout(kiri, BoxLayout.Y_AXIS));
        kiri.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        npm = new JTextField(15);
        nama = new JTextField(15);

        nilai = new JRadioButton[6];
        group = new ButtonGroup();

        JPanel panelNilai = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] pilihan = {"A", "B", "C", "D", "E", "F"};

        for (int i = 0; i < 6; i++) {
            nilai[i] = new JRadioButton(pilihan[i]);
            group.add(nilai[i]);
            panelNilai.add(nilai[i]);
        }

        JButton save = new JButton("Save");
        JButton delete = new JButton("Delete");
        JButton clear = new JButton("Clear");

        JPanel tombol = new JPanel(new GridLayout(1, 3, 5, 5));
        tombol.add(save);
        tombol.add(delete);
        tombol.add(clear);

        kiri.add(new JLabel("NPM"));
        kiri.add(npm);
        kiri.add(Box.createVerticalStrut(10));
        kiri.add(new JLabel("Nama"));
        kiri.add(nama);
        kiri.add(Box.createVerticalStrut(10));
        kiri.add(new JLabel("Nilai"));
        kiri.add(panelNilai);
        kiri.add(tombol);

        model = new DefaultTableModel(new String[]{"NPM", "Nama", "Nilai"}, 0);
        table = new JTable(model);

        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");

        exit.addActionListener(e -> System.exit(0));
        file.add(exit);
        menuBar.add(file);
        setJMenuBar(menuBar);

        JLabel heading = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        add(heading, BorderLayout.NORTH);
        add(kiri, BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);

        save.addActionListener(e -> simpanData());

        delete.addActionListener(e -> {
            int selected = table.getSelectedRow();

            if (selected != -1) {
                model.removeRow(selected);
            } else {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");
            }
        });

        clear.addActionListener(e -> bersihkan());

        setVisible(true);
    }

    void simpanData() {
        String nilaiTerpilih = "";

        for (JRadioButton button : nilai) {
            if (button.isSelected()) {
                nilaiTerpilih = button.getText();
            }
        }

        if (npm.getText().isEmpty() || nama.getText().isEmpty() || nilaiTerpilih.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua data harus diisi");
            return;
        }

        model.addRow(new Object[]{npm.getText(), nama.getText(), nilaiTerpilih});
        bersihkan();
    }

    void bersihkan() {
        npm.setText("");
        nama.setText("");
        group.clearSelection();
    }
}
