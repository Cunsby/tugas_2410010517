package tugas_2410010517;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class dbCRUD {
    private String jdbcURL = "jdbc:mysql://localhost:3306/db_peternakan";
    private String username = "root";
    private String password = "";

    public dbCRUD() {}

    // Koneksi Database
    public Connection getKoneksi() throws SQLException {
        try {
            Driver mysqldriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqldriver);
            return DriverManager.getConnection(jdbcURL, username, password);
        } catch (SQLException e) {
            System.err.println("Koneksi Gagal: " + e.toString());
            throw e;
        }
    }

    // Cek Duplikat Primary Key / Unique Key
    public boolean duplicateKey(String namaTabel, String primaryKey, String nilai) {
        boolean hasil = false;
        try {
            Statement sts = getKoneksi().createStatement();
            ResultSet rs = sts.executeQuery("SELECT * FROM " + namaTabel + " WHERE " + primaryKey + " = '" + nilai + "'");
            hasil = rs.next();
            rs.close();
            sts.close();
        } catch (Exception e) {
            System.err.println("Error Duplicate Key: " + e.toString());
        }
        return hasil;
    }

    // Method Ubah Dinamis untuk semua tabel
    public void ubahDinamis(String namaTabel, String primaryKey, String isiPrimary, String[] field, String[] value) {
        try {
            StringBuilder sql = new StringBuilder("UPDATE " + namaTabel + " SET ");
            for (int i = 0; i < field.length; i++) {
                sql.append(field[i]).append(" = ?");
                if (i < field.length - 1) {
                    sql.append(", ");
                }
            }
            sql.append(" WHERE ").append(primaryKey).append(" = ?");

            PreparedStatement ubah = getKoneksi().prepareStatement(sql.toString());
            for (int i = 0; i < value.length; i++) {
                ubah.setString(i + 1, value[i]);
            }
            ubah.setString(value.length + 1, isiPrimary);
            ubah.executeUpdate();
            ubah.close();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }

    // Method Hapus Dinamis untuk semua tabel
    public void hapusDinamis(String namaTabel, String primaryKey, String isiPrimary) {
        try {
            String sql = "DELETE FROM " + namaTabel + " WHERE " + primaryKey + " = ?";
            PreparedStatement hapus = getKoneksi().prepareStatement(sql);
            hapus.setString(1, isiPrimary);
            hapus.executeUpdate();
            hapus.close();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }

    // Method Tampil Data ke JTable secara otomatis
    public void tampilTabel(JTable tabel, String sql) {
        try {
            Statement sts = getKoneksi().createStatement();
            ResultSet rs = sts.executeQuery(sql);
            ResultSetMetaData meta = rs.getMetaData();
            int jumlahKolom = meta.getColumnCount();

            DefaultTableModel model = new DefaultTableModel();
            for (int i = 1; i <= jumlahKolom; i++) {
                model.addColumn(meta.getColumnName(i));
            }

            while (rs.next()) {
                Object[] baris = new Object[jumlahKolom];
                for (int i = 1; i <= jumlahKolom; i++) {
                    baris[i - 1] = rs.getObject(i);
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
            rs.close();
            sts.close();
        } catch (Exception e) {
            System.err.println("Error Tampil Tabel: " + e.toString());
        }
    }

    // 1. SIMPAN KANDANG
    public void simpanKandang(int idKandang, String namaKandang, int kapasitas, String lokasi) {
        try {
            if (duplicateKey("kandang", "id_kandang", String.valueOf(idKandang))) {
                JOptionPane.showMessageDialog(null, "ID Kandang sudah terdaftar!");
            } else {
                String sql = "INSERT INTO kandang (id_kandang, nama_kandang, kapasitas, lokasi) VALUES (?, ?, ?, ?)";
                PreparedStatement simpan = getKoneksi().prepareStatement(sql);
                simpan.setInt(1, idKandang);
                simpan.setString(2, namaKandang);
                simpan.setInt(3, kapasitas);
                simpan.setString(4, lokasi);
                simpan.executeUpdate();
                simpan.close();
                JOptionPane.showMessageDialog(null, "Data Kandang berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Kandang: " + e.getMessage());
        }
    }

    // 2. SIMPAN DATA_TERNAK
    public void simpanTernak(int idTernak, int idKandang, String jenisTernak, String jenisKelamin, String tanggalMasuk, String statusKesehatan) {
        try {
            if (duplicateKey("data_ternak", "id_ternak", String.valueOf(idTernak))) {
                JOptionPane.showMessageDialog(null, "ID Ternak sudah terdaftar!");
            } else {
                String sql = "INSERT INTO data_ternak (id_ternak, id_kandang, jenis_ternak, jenis_kelamin, tanggal_masuk, status_kesehatan) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement simpan = getKoneksi().prepareStatement(sql);
                simpan.setInt(1, idTernak);
                simpan.setInt(2, idKandang);
                simpan.setString(3, jenisTernak);
                simpan.setString(4, jenisKelamin);
                simpan.setString(5, tanggalMasuk);
                simpan.setString(6, statusKesehatan);
                simpan.executeUpdate();
                simpan.close();
                JOptionPane.showMessageDialog(null, "Data Ternak berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Ternak: " + e.getMessage());
        }
    }

    // 3. SIMPAN PENGGUNA
    public void simpanPengguna(int idPengguna, String nama, String username, String password, String peran) {
        try {
            if (duplicateKey("pengguna", "id_pengguna", String.valueOf(idPengguna))) {
                JOptionPane.showMessageDialog(null, "ID Pengguna sudah terdaftar!");
            } else if (duplicateKey("pengguna", "username", username)) {
                JOptionPane.showMessageDialog(null, "Username sudah digunakan!");
            } else {
                String sql = "INSERT INTO pengguna (id_pengguna, nama, username, password, peran) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement simpan = getKoneksi().prepareStatement(sql);
                simpan.setInt(1, idPengguna);
                simpan.setString(2, nama);
                simpan.setString(3, username);
                simpan.setString(4, password);
                simpan.setString(5, peran);
                simpan.executeUpdate();
                simpan.close();
                JOptionPane.showMessageDialog(null, "Data Pengguna berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Pengguna: " + e.getMessage());
        }
    }

    // 4. SIMPAN PENCATATAN_PAKAN
    public void simpanPakan(int idPakan, int idKandang, String tanggal, String jenisPakan, double jumlahKg) {
        try {
            if (duplicateKey("pencatatan_pakan", "id_pakan", String.valueOf(idPakan))) {
                JOptionPane.showMessageDialog(null, "ID Pakan sudah terdaftar!");
            } else {
                String sql = "INSERT INTO pencatatan_pakan (id_pakan, id_kandang, tanggal, jenis_pakan, jumlah_kg) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement simpan = getKoneksi().prepareStatement(sql);
                simpan.setInt(1, idPakan);
                simpan.setInt(2, idKandang);
                simpan.setString(3, tanggal);
                simpan.setString(4, jenisPakan);
                simpan.setDouble(5, jumlahKg);
                simpan.executeUpdate();
                simpan.close();
                JOptionPane.showMessageDialog(null, "Data Pakan berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Pakan: " + e.getMessage());
        }
    }

    // 5. SIMPAN LAPORAN_KESEHATAN
    public void simpanLaporanKesehatan(int idLaporan, int idTernak, int idPengguna, String tanggalPeriksa, String diagnosa, String penanganan) {
        try {
            if (duplicateKey("laporan_kesehatan", "id_laporan", String.valueOf(idLaporan))) {
                JOptionPane.showMessageDialog(null, "ID Laporan sudah terdaftar!");
            } else {
                String sql = "INSERT INTO laporan_kesehatan (id_laporan, id_ternak, id_pengguna, tanggal_periksa, diagnosa, penanganan) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement simpan = getKoneksi().prepareStatement(sql);
                simpan.setInt(1, idLaporan);
                simpan.setInt(2, idTernak);
                simpan.setInt(3, idPengguna);
                simpan.setString(4, tanggalPeriksa);
                simpan.setString(5, diagnosa);
                simpan.setString(6, penanganan);
                simpan.executeUpdate();
                simpan.close();
                JOptionPane.showMessageDialog(null, "Laporan Kesehatan berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Laporan: " + e.getMessage());
        }
    }
}