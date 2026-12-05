package tugas_2410010517;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class frameKandang extends JFrame {
    dbCRUD crud = new dbCRUD();
    JTextField txtId = new JTextField();
    JTextField txtNama = new JTextField();
    JTextField txtKapasitas = new JTextField();
    JTextField txtLokasi = new JTextField();
    JTable tabel = new JTable();

    public frameKandang() {
        setTitle("Form Data Kandang - db_peternakan");
        setSize(650, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridLayout(5, 2, 8, 8));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        panelInput.add(new JLabel("ID Kandang:"));
        panelInput.add(txtId);
        panelInput.add(new JLabel("Nama Kandang:"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Kapasitas:"));
        panelInput.add(txtKapasitas);
        panelInput.add(new JLabel("Lokasi:"));
        panelInput.add(txtLokasi);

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
            crud.simpanKandang(
                Integer.parseInt(txtId.getText()),
                txtNama.getText(),
                Integer.parseInt(txtKapasitas.getText()),
                txtLokasi.getText()
            );
            tampilData();
            bersih();
        });

        btnUbah.addActionListener(e -> {
            String[] field = {"nama_kandang", "kapasitas", "lokasi"};
            String[] value = {txtNama.getText(), txtKapasitas.getText(), txtLokasi.getText()};
            crud.ubahDinamis("kandang", "id_kandang", txtId.getText(), field, value);
            tampilData();
            bersih();
        });

        btnHapus.addActionListener(e -> {
            crud.hapusDinamis("kandang", "id_kandang", txtId.getText());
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
                txtKapasitas.setText(tabel.getValueAt(baris, 2).toString());
                txtLokasi.setText(tabel.getValueAt(baris, 3).toString());
            }
        });
    }

    public void tampilData() {
        crud.tampilTabel(tabel, "SELECT * FROM kandang");
    }

    public void bersih() {
        txtId.setText("");
        txtNama.setText("");
        txtKapasitas.setText("");
        txtLokasi.setText("");
    }
}