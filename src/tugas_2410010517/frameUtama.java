package tugas_2410010517;

import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class frameUtama extends JFrame {

    public frameUtama() {
        setTitle("Sistem Informasi Peternakan - 2410010517");
        setSize(420, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));

        JLabel lblJudul = new JLabel("MENU UTAMA DB_PETERNAKAN", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));

        JButton btnKandang = new JButton("1. Data Kandang");
        JButton btnTernak = new JButton("2. Data Ternak");
        JButton btnPengguna = new JButton("3. Data Pengguna");
        JButton btnPakan = new JButton("4. Pencatatan Pakan");
        JButton btnKesehatan = new JButton("5. Laporan Kesehatan");

        add(lblJudul);
        add(btnKandang);
        add(btnTernak);
        add(btnPengguna);
        add(btnPakan);
        add(btnKesehatan);

        btnKandang.addActionListener(e -> new frameKandang().setVisible(true));
        btnTernak.addActionListener(e -> new frameTernak().setVisible(true));
        btnPengguna.addActionListener(e -> new framePengguna().setVisible(true));
        btnPakan.addActionListener(e -> new framePakan().setVisible(true));
        btnKesehatan.addActionListener(e -> new frameKesehatan().setVisible(true));
    }
}