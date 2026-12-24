package petcare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import petcare.config.KoneksiDB;

/** Akses tabel tb_user. */
public class UserDao {

    /**
     * @return nama lengkap bila username dan password cocok, null bila tidak.
     */
    public String login(String username, String password) throws SQLException {
        String sql = "SELECT nama_lengkap FROM tb_user WHERE username = ? AND password = ?";
        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("nama_lengkap") : null;
            }
        }
    }
}
