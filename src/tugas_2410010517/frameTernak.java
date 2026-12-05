package tugas_2410010517;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class frameTernak extends JFrame {
    dbCRUD crud = new dbCRUD();
    JTextField txtIdTernak = new JTextField();
    JTextField txtIdKandang = new JTextField();
    JTextField txtJenisTernak = new JTextField();
    JComboBox<String> cmbKelamin = new JComboBox<>(new String[]{"Jantan", "Betina"});
    JTextField txtTanggalMasuk = new JTextField("2026-12-05");
    JTextField txtStatus = new JTextField("Sehat");
    JTable tabel = new JTable();

    public frameTernak() {
        setTitle("Form Data Ternak - db_peternakan");
        setSize(700, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridLayout(6, 2, 8, 8));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        panelInput.add(new JLabel("ID Ternak:"));
        panelInput.add(txtIdTernak);
        panelInput.add(new JLabel("ID Kandang (FK):"));
        panelInput.add(txtIdKandang);
        panelInput.add(new JLabel("Jenis Ternak:"));
        panelInput.add(txtJenisTernak);
        panelInput.add(new JLabel("Jenis Kelamin:"));
        panelInput.add(cmbKelamin);
        panelInput.add(new JLabel("Tanggal Masuk (YYYY-MM-DD):"));
        panelInput.add(txtTanggalMasuk);
        panelInput.add(new JLabel("Status Kesehatan:"));
        panelInput.add(txtStatus);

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
            crud.simpanTernak(
                Integer.parseInt(txtIdTernak.getText()),
                Integer.parseInt(txtIdKandang.getText()),
                txtJenisTernak.getText(),
                cmbKelamin.getSelectedItem().toString(),
                txtTanggalMasuk.getText(),
                txtStatus.getText()
            );
            tampilData();
            bersih();
        });

        btnUbah.addActionListener(e -> {
            String[] field = {"id_kandang", "jenis_ternak", "jenis_kelamin", "tanggal_masuk", "status_kesehatan"};
            String[] value = {
                txtIdKandang.getText(),
                txtJenisTernak.getText(),
                cmbKelamin.getSelectedItem().toString(),
                txtTanggalMasuk.getText(),
                txtStatus.getText()
            };
            crud.ubahDinamis("data_ternak", "id_ternak", txtIdTernak.getText(), field, value);
            tampilData();
            bersih();
        });

        btnHapus.addActionListener(e -> {
            crud.hapusDinamis("data_ternak", "id_ternak", txtIdTernak.getText());
            tampilData();
            bersih();
        });

        btnClear.addActionListener(e -> bersih());

        tabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int baris = tabel.getSelectedRow();
                txtIdTernak.setText(tabel.getValueAt(baris, 0).toString());
                txtIdKandang.setText(tabel.getValueAt(baris, 1).toString());
                txtJenisTernak.setText(tabel.getValueAt(baris, 2).toString());
                cmbKelamin.setSelectedItem(tabel.getValueAt(baris, 3).toString());
                txtTanggalMasuk.setText(tabel.getValueAt(baris, 4).toString());
                txtStatus.setText(tabel.getValueAt(baris, 5).toString());
            }
        });
    }

    public void tampilData() {
        crud.tampilTabel(tabel, "SELECT * FROM data_ternak");
    }

    public void bersih() {
        txtIdTernak.setText("");
        txtIdKandang.setText("");
        txtJenisTernak.setText("");
        txtTanggalMasuk.setText("2026-12-05");
        txtStatus.setText("Sehat");
    }
}