package tugas_2410010517;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class framePengguna extends JFrame {
    dbCRUD crud = new dbCRUD();
    JTextField txtId = new JTextField();
    JTextField txtNama = new JTextField();
    JTextField txtUsername = new JTextField();
    JTextField txtPassword = new JTextField();
    JComboBox<String> cmbPeran = new JComboBox<>(new String[]{"admin", "petugas", "pemilik"});
    JTable tabel = new JTable();

    public framePengguna() {
        setTitle("Form Data Pengguna - db_peternakan");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridLayout(5, 2, 8, 8));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        panelInput.add(new JLabel("ID Pengguna:"));
        panelInput.add(txtId);
        panelInput.add(new JLabel("Nama Lengkap:"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Username:"));
        panelInput.add(txtUsername);
        panelInput.add(new JLabel("Password:"));
        panelInput.add(txtPassword);
        panelInput.add(new JLabel("Peran:"));
        panelInput.add(cmbPeran);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnClear = new JButton("Clear");

        JPanel panelTombol = new JPanel();
        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnClear);

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        add(panelAtas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        tampilData();

        btnSimpan.addActionListener(e -> {
            crud.simpanPengguna(
                Integer.parseInt(txtId.getText()),
                txtNama.getText(),
                txtUsername.getText(),
                txtPassword.getText(),
                cmbPeran.getSelectedItem().toString()
            );
            tampilData();
            bersih();
        });

        btnUbah.addActionListener(e -> {
            String[] field = {"nama", "username", "password", "peran"};
            String[] value = {
                txtNama.getText(),
                txtUsername.getText(),
                txtPassword.getText(),
                cmbPeran.getSelectedItem().toString()
            };
            crud.ubahDinamis("pengguna", "id_pengguna", txtId.getText(), field, value);
            tampilData();
            bersih();
        });

        btnHapus.addActionListener(e -> {
            crud.hapusDinamis("pengguna", "id_pengguna", txtId.getText());
            tampilData();
            bersih();
        });

        btnClear.addActionListener(e -> bersih());

        tabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int baris = tabel.getSelectedRow();
                txtId.setText(tabel.getValueAt(baris, 0).toString());
                txtNama.setText(tabel.getValueAt(baris, 1).toString());
                txtUsername.setText(tabel.getValueAt(baris, 2).toString());
                txtPassword.setText(tabel.getValueAt(baris, 3).toString());
                cmbPeran.setSelectedItem(tabel.getValueAt(baris, 4).toString());
            }
        });
    }

    public void tampilData() {
        crud.tampilTabel(tabel, "SELECT * FROM pengguna");
    }

    public void bersih() {
        txtId.setText("");
        txtNama.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
    }
}