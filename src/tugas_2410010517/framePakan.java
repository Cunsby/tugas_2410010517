package tugas_2410010517;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class framePakan extends JFrame {
    dbCRUD crud = new dbCRUD();
    JTextField txtIdPakan = new JTextField();
    JTextField txtIdKandang = new JTextField();
    JTextField txtTanggal = new JTextField("2026-12-05");
    JTextField txtJenisPakan = new JTextField();
    JTextField txtJumlahKg = new JTextField();
    JTable tabel = new JTable();

    public framePakan() {
        setTitle("Form Pencatatan Pakan - db_peternakan");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridLayout(5, 2, 8, 8));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        panelInput.add(new JLabel("ID Pakan:"));
        panelInput.add(txtIdPakan);
        panelInput.add(new JLabel("ID Kandang (FK):"));
        panelInput.add(txtIdKandang);
        panelInput.add(new JLabel("Tanggal (YYYY-MM-DD):"));
        panelInput.add(txtTanggal);
        panelInput.add(new JLabel("Jenis Pakan:"));
        panelInput.add(txtJenisPakan);
        panelInput.add(new JLabel("Jumlah (Kg):"));
        panelInput.add(txtJumlahKg);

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
            crud.simpanPakan(
                Integer.parseInt(txtIdPakan.getText()),
                Integer.parseInt(txtIdKandang.getText()),
                txtTanggal.getText(),
                txtJenisPakan.getText(),
                Double.parseDouble(txtJumlahKg.getText())
            );
            tampilData();
            bersih();
        });

        btnUbah.addActionListener(e -> {
            String[] field = {"id_kandang", "tanggal", "jenis_pakan", "jumlah_kg"};
            String[] value = {
                txtIdKandang.getText(),
                txtTanggal.getText(),
                txtJenisPakan.getText(),
                txtJumlahKg.getText()
            };
            crud.ubahDinamis("pencatatan_pakan", "id_pakan", txtIdPakan.getText(), field, value);
            tampilData();
            bersih();
        });

        btnHapus.addActionListener(e -> {
            crud.hapusDinamis("pencatatan_pakan", "id_pakan", txtIdPakan.getText());
            tampilData();
            bersih();
        });

        btnClear.addActionListener(e -> bersih());

        tabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int baris = tabel.getSelectedRow();
                txtIdPakan.setText(tabel.getValueAt(baris, 0).toString());
                txtIdKandang.setText(tabel.getValueAt(baris, 1).toString());
                txtTanggal.setText(tabel.getValueAt(baris, 2).toString());
                txtJenisPakan.setText(tabel.getValueAt(baris, 3).toString());
                txtJumlahKg.setText(tabel.getValueAt(baris, 4).toString());
            }
        });
    }

    public void tampilData() {
        crud.tampilTabel(tabel, "SELECT * FROM pencatatan_pakan");
    }

    public void bersih() {
        txtIdPakan.setText("");
        txtIdKandang.setText("");
        txtTanggal.setText("2026-12-05");
        txtJenisPakan.setText("");
        txtJumlahKg.setText("");
    }
}