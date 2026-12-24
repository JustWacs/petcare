package petcare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import petcare.config.KoneksiDB;
import petcare.model.Volunteer;

/** Akses tabel volunteer. */
public class VolunteerDao {

    public List<Volunteer> semua() throws SQLException {
        return ambil("SELECT * FROM volunteer ORDER BY id_volunteer");
    }

    public List<Volunteer> cari(String kata, int kolom) throws SQLException {
        String pola = "%" + kata + "%";
        if (kolom == 1) {
            return ambil("SELECT * FROM volunteer WHERE id_volunteer LIKE ? ORDER BY id_volunteer", pola);
        }
        if (kolom == 2) {
            return ambil("SELECT * FROM volunteer WHERE nama LIKE ? ORDER BY id_volunteer", pola);
        }
        return ambil("SELECT * FROM volunteer WHERE nama LIKE ? OR id_volunteer LIKE ? ORDER BY id_volunteer", pola, pola);
    }

    private List<Volunteer> ambil(String sql, String... params) throws SQLException {
        List<Volunteer> hasil = new ArrayList<>();
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Volunteer data = new Volunteer(
                            rs.getString("id_volunteer"),
                            rs.getString("nama"),
                            rs.getString("no_tlp"),
                            rs.getString("alamat"),
                            rs.getString("area_tugas"),
                            rs.getString("shift_hari"),
                            rs.getInt("jam_kontribusi"));
                    data.setDicatatOleh(rs.getString("dicatat_oleh"));
                    hasil.add(data);
                }
            }
        }
        return hasil;
    }

    public void simpan(Volunteer v) throws SQLException {
        String sql = "INSERT INTO volunteer (id_volunteer, nama, no_tlp, alamat, area_tugas,"
                + " shift_hari, jam_kontribusi, dicatat_oleh) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getIdVolunteer());
            ps.setString(2, v.getNama());
            ps.setString(3, v.getNoTlp());
            ps.setString(4, v.getAlamat());
            ps.setString(5, v.getAreaTugas());
            ps.setString(6, v.getShiftHari());
            ps.setInt(7, v.getJamKontribusi());
            ps.setString(8, v.getDicatatOleh());
            ps.executeUpdate();
        }
    }

    public void ubah(Volunteer v) throws SQLException {
        String sql = "UPDATE volunteer SET nama = ?, no_tlp = ?, alamat = ?, area_tugas = ?,"
                + " shift_hari = ?, jam_kontribusi = ? WHERE id_volunteer = ?";
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getNama());
            ps.setString(2, v.getNoTlp());
            ps.setString(3, v.getAlamat());
            ps.setString(4, v.getAreaTugas());
            ps.setString(5, v.getShiftHari());
            ps.setInt(6, v.getJamKontribusi());
            ps.setString(7, v.getIdVolunteer());
            ps.executeUpdate();
        }
    }

    public void hapus(String id) throws SQLException {
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM volunteer WHERE id_volunteer = ?")) {
            ps.setString(1, id);
            ps.executeUpdate();
        }
    }

    public String idBerikutnya() throws SQLException {
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement("SELECT MAX(id_volunteer) FROM volunteer");
                ResultSet rs = ps.executeQuery()) {
            int nomor = 0;
            if (rs.next() && rs.getString(1) != null) {
                String terakhir = rs.getString(1);
                nomor = Integer.parseInt(terakhir.substring(terakhir.indexOf('-') + 1));
            }
            return String.format("VOL-%03d", nomor + 1);
        }
    }
}
