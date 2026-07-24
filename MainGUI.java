package view;

import dao.TargetDAO;
import entity.Target;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainGUI extends JFrame {

    JTextField txtNama = new JTextField();

    JTextField txtBounty = new JTextField();

    JButton btnTambah = new JButton("Tambahkan");

    JTable tabel = new JTable();

    DefaultTableModel model = new DefaultTableModel();

    TargetDAO dao = new TargetDAO();

    public MainGUI() {

        setTitle("Database Buronan");

        setSize(600, 400);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel atas = new JPanel(new GridLayout(3, 2));

        atas.add(new JLabel("Nama"));

        atas.add(txtNama);

        atas.add(new JLabel("Bounty"));

        atas.add(txtBounty);

        atas.add(new JLabel());

        atas.add(btnTambah);

        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Bounty");

        tabel.setModel(model);

        JScrollPane scroll = new JScrollPane(tabel);

        add(atas, BorderLayout.NORTH);

        add(scroll, BorderLayout.CENTER);

        tampilData();

        btnTambah.addActionListener(e -> {

            try {

                String nama = txtNama.getText();

                int bounty = Integer.parseInt(txtBounty.getText());

                Target t = new Target(nama, bounty);

                dao.simpanTarget(t);

                txtNama.setText("");

                txtBounty.setText("");

                // [UAS] - Bukti Pemahaman
                // Membersihkan seluruh isi JTable
                // sebelum render ulang data MySQL.

                model.setRowCount(0);

                tampilData();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Bounty harus berupa angka!");

            }

        });

    }

    public void tampilData() {

        for (Target t : dao.getAllTarget()) {

            model.addRow(new Object[] {

                    t.getId(),
                    t.getNamaTarget(),
                    t.getHargaBounty()

            });

        }

    }

}