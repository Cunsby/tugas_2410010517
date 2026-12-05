package tugas_2410010517;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class frameKesehatan extends JFrame {
    dbCRUD crud = new dbCRUD();
    JTextField txtIdLaporan = new JTextField();
    JTextField txtIdTernak = new JTextField();
    JTextField txtIdPengguna = new JTextField();
    JTextField txtTanggal = new JTextField("2026-12-05");
    JTextField txtDiagnosa = new JTextField();
    JTextField txtPenanganan = new JTextField();
    JTable tabel = new JTable();

    public frameKesehatan() {
        setTitle("Form Laporan Kesehatan - db_peternakan");
        setSize(720, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridLayout(6, 2, 8, 8));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        panelInput.add(new JLabel("ID Laporan:"));
        panelInput.add(txtIdLaporan);
        panelInput.add(new JLabel("ID Ternak (FK):"));
        panelInput.add(txtIdTernak);
        panelInput.add(new JLabel("ID Pengguna/Petugas (FK):"));
        panelInput.add(txtIdPengguna);
        panelInput.add(new JLabel("Tanggal Periksa (YYYY-MM-DD):"));
        panelInput.add(txtTanggal);
        panelInput.add(new JLabel("Diagnosa:"));
        panelInput.add(txtDiagnosa);
        panelInput.add(new JLabel("Penanganan:"));
        panelInput.add(txtPenanganan);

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
            crud.simpanLaporanKesehatan(
                Integer.parseInt(txtIdLaporan.getText()),
                Integer.parseInt(txtIdTernak.getText()),
                Integer.parseInt(txtIdPengguna.getText()),
                txtTanggal.getText(),
                txtDiagnosa.getText(),
                txtPenanganan.getText()
            );
            tampilData();
            bersih();
        });

        btnUbah.addActionListener(e -> {
            String[] field = {"id_ternak", "id_pengguna", "tanggal_periksa", "diagnosa", "penanganan"};
            String[] value = {
                txtIdTernak.getText(),
                txtIdPengguna.getText(),
                txtTanggal.getText(),
                txtDiagnosa.getText(),
                txtPenanganan.getText()
            };
            crud.ubahDinamis("laporan_kesehatan", "id_laporan", txtIdLaporan.getText(), field, value);
            tampilData();
            bersih();
        });

        btnHapus.addActionListener(e -> {
            crud.hapusDinamis("laporan_kesehatan", "id_laporan", txtIdLaporan.getText());
            tampilData();
            bersih();
        });

        btnClear.addActionListener(e -> bersih());

        tabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int baris = tabel.getSelectedRow();
                txtIdLaporan.setText(tabel.getValueAt(baris, 0).toString());
                txtIdTernak.setText(tabel.getValueAt(baris, 1).toString());
                txtIdPengguna.setText(tabel.getValueAt(baris, 2).toString());
                txtTanggal.setText(tabel.getValueAt(baris, 3).toString());
                txtDiagnosa.setText(tabel.getValueAt(baris, 4).toString());
                txtPenanganan.setText(tabel.getValueAt(baris, 5).toString());
            }
        });
    }

    public void tampilData() {
        crud.tampilTabel(tabel, "SELECT * FROM laporan_kesehatan");
    }

    public void bersih() {
        txtIdLaporan.setText("");
        txtIdTernak.setText("");
        txtIdPengguna.setText("");
        txtTanggal.setText("2026-12-05");
        txtDiagnosa.setText("");
        txtPenanganan.setText("");
    }
}   