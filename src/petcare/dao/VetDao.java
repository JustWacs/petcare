package petcare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import petcare.config.KoneksiDB;
import petcare.model.Veterinarian;

/** Akses tabel veterinarian. */
public class VetDao {

    public List<Veterinarian> semua() throws SQLException {
        return ambil("SELECT * FROM veterinarian ORDER BY no_sip");
    }

    public List<Veterinarian> cari(String kata, int kolom) throws SQLException {
        String pola = "%" + kata + "%";
        if (kolom == 1) {
            return ambil("SELECT * FROM veterinarian WHERE no_sip LIKE ? ORDER BY no_sip", pola);
        }
        if (kolom == 2) {
            return ambil("SELECT * FROM veterinarian WHERE nama LIKE ? ORDER BY no_sip", pola);
        }
        return ambil("SELECT * FROM veterinarian WHERE nama LIKE ? OR no_sip LIKE ? ORDER BY no_sip", pola, pola);
    }

    private List<Veterinarian> ambil(String sql, String... params) throws SQLException {
        List<Veterinarian> hasil = new ArrayList<>();
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Veterinarian data = new Veterinarian(
                            rs.getString("no_sip"),
                            rs.getString("nama"),
                            rs.getString("no_tlp"),
                            rs.getString("alamat"),
                            rs.getString("spesialisasi"),
                            rs.getString("jadwal_klinik"),
                            rs.getDouble("tarif_konsultasi"));
                    data.setDicatatOleh(rs.getString("dicatat_oleh"));
                    hasil.add(data);
                }
            }
        }
        return hasil;
    }

    public void simpan(Veterinarian v) throws SQLException {
        String sql = "INSERT INTO veterinarian (no_sip, nama, no_tlp, alamat, spesialisasi,"
                + " jadwal_klinik, tarif_konsultasi, dicatat_oleh) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getNoSip());
            ps.setString(2, v.getNama());
            ps.setString(3, v.getNoTlp());
            ps.setString(4, v.getAlamat());
            ps.setString(5, v.getSpesialisasi());
            ps.setString(6, v.getJadwalKlinik());
            ps.setDouble(7, v.getTarifKonsultasi());
            ps.setString(8, v.getDicatatOleh());
            ps.executeUpdate();
        }
    }

    public void ubah(Veterinarian v) throws SQLException {
        String sql = "UPDATE veterinarian SET nama = ?, no_tlp = ?, alamat = ?, spesialisasi = ?,"
                + " jadwal_klinik = ?, tarif_konsultasi = ? WHERE no_sip = ?";
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getNama());
            ps.setString(2, v.getNoTlp());
            ps.setString(3, v.getAlamat());
            ps.setString(4, v.getSpesialisasi());
            ps.setString(5, v.getJadwalKlinik());
            ps.setDouble(6, v.getTarifKonsultasi());
            ps.setString(7, v.getNoSip());
            ps.executeUpdate();
        }
    }

    public void hapus(String noSip) throws SQLException {
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM veterinarian WHERE no_sip = ?")) {
            ps.setString(1, noSip);
            ps.executeUpdate();
        }
    }

    public String idBerikutnya() throws SQLException {
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement("SELECT MAX(no_sip) FROM veterinarian");
                ResultSet rs = ps.executeQuery()) {
            int nomor = 0;
            if (rs.next() && rs.getString(1) != null) {
                String terakhir = rs.getString(1);
                nomor = Integer.parseInt(terakhir.substring(terakhir.indexOf('-') + 1));
            }
            return String.format("SIP-%03d", nomor + 1);
        }
    }
}
