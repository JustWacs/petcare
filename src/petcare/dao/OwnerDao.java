package petcare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import petcare.config.KoneksiDB;
import petcare.model.PetOwner;

/** Akses tabel pet_owner. */
public class OwnerDao {

    public List<PetOwner> semua() throws SQLException {
        return ambil("SELECT * FROM pet_owner ORDER BY id_owner");
    }

    public List<PetOwner> cari(String kata, int kolom) throws SQLException {
        String pola = "%" + kata + "%";
        if (kolom == 1) {
            return ambil("SELECT * FROM pet_owner WHERE id_owner LIKE ? ORDER BY id_owner", pola);
        }
        if (kolom == 2) {
            return ambil("SELECT * FROM pet_owner WHERE nama LIKE ? ORDER BY id_owner", pola);
        }
        return ambil("SELECT * FROM pet_owner WHERE nama LIKE ? OR id_owner LIKE ? ORDER BY id_owner", pola, pola);
    }

    private List<PetOwner> ambil(String sql, String... params) throws SQLException {
        List<PetOwner> hasil = new ArrayList<>();
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PetOwner data = new PetOwner(
                            rs.getString("id_owner"),
                            rs.getString("nama"),
                            rs.getString("no_tlp"),
                            rs.getString("alamat"),
                            rs.getString("nama_hewan"),
                            rs.getString("jenis_hewan"),
                            rs.getInt("durasi_titip"));
                    data.setDicatatOleh(rs.getString("dicatat_oleh"));
                    hasil.add(data);
                }
            }
        }
        return hasil;
    }

    public void simpan(PetOwner o) throws SQLException {
        String sql = "INSERT INTO pet_owner (id_owner, nama, no_tlp, alamat, nama_hewan, jenis_hewan, durasi_titip, dicatat_oleh)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.getIdOwner());
            ps.setString(2, o.getNama());
            ps.setString(3, o.getNoTlp());
            ps.setString(4, o.getAlamat());
            ps.setString(5, o.getNamaHewan());
            ps.setString(6, o.getJenisHewan());
            ps.setInt(7, o.getDurasiTitip());
            ps.setString(8, o.getDicatatOleh());
            ps.executeUpdate();
        }
    }

    public void ubah(PetOwner o) throws SQLException {
        String sql = "UPDATE pet_owner SET nama = ?, no_tlp = ?, alamat = ?, nama_hewan = ?,"
                + " jenis_hewan = ?, durasi_titip = ? WHERE id_owner = ?";
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.getNama());
            ps.setString(2, o.getNoTlp());
            ps.setString(3, o.getAlamat());
            ps.setString(4, o.getNamaHewan());
            ps.setString(5, o.getJenisHewan());
            ps.setInt(6, o.getDurasiTitip());
            ps.setString(7, o.getIdOwner());
            ps.executeUpdate();
        }
    }

    public void hapus(String id) throws SQLException {
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM pet_owner WHERE id_owner = ?")) {
            ps.setString(1, id);
            ps.executeUpdate();
        }
    }

    public String idBerikutnya() throws SQLException {
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement("SELECT MAX(id_owner) FROM pet_owner");
                ResultSet rs = ps.executeQuery()) {
            int nomor = 0;
            if (rs.next() && rs.getString(1) != null) {
                String terakhir = rs.getString(1);
                nomor = Integer.parseInt(terakhir.substring(terakhir.indexOf('-') + 1));
            }
            return String.format("OWN-%03d", nomor + 1);
        }
    }
}
