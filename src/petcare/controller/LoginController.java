package petcare.controller;

import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import petcare.dao.UserDao;
import petcare.view.MainFrame;

/** Alur login: validasi isian, cek ke database, buka frame utama. */
public class LoginController {

    private final JFrame frame;
    private final JButton btnMasuk;
    private final JTextField txtPengguna;
    private final JPasswordField pwdSandi;
    private final JLabel lblError;
    private final UserDao dao = new UserDao();

    public LoginController(JFrame frame, JButton btnMasuk, JTextField txtPengguna,
            JPasswordField pwdSandi, JLabel lblError) {
        this.frame = frame;
        this.btnMasuk = btnMasuk;
        this.txtPengguna = txtPengguna;
        this.pwdSandi = pwdSandi;
        this.lblError = lblError;

        frame.getRootPane().setDefaultButton(btnMasuk);
        btnMasuk.addActionListener(e -> masuk());
    }

    public void masuk() {
        String username = txtPengguna.getText().trim();
        String password = new String(pwdSandi.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Nama pengguna dan password wajib diisi.");
            return;
        }

        try {
            String nama = dao.login(username, password);
            if (nama == null) {
                lblError.setText("Nama pengguna atau password salah.");
                pwdSandi.setText("");
                return;
            }
            lblError.setText("");
            new MainFrame(nama, username).setVisible(true);
            frame.dispose();
        } catch (SQLException ex) {
            lblError.setText("Gagal terhubung ke database.");
            JOptionPane.showMessageDialog(frame,
                    "Koneksi database gagal:\n" + ex.getMessage(),
                    "Error koneksi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
