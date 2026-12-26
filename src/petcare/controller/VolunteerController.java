package petcare.controller;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import petcare.dao.VolunteerDao;
import petcare.model.Volunteer;

/** Alur CRUD untuk tab Volunteer. */
public class VolunteerController extends CrudController<Volunteer> {

    private static final String[] KOLOM = {"ID", "Nama", "No. Tlp", "Alamat", "Area Tugas", "Shift", "Jam"};

    private final VolunteerDao dao = new VolunteerDao();
    private final String dicatatOleh;
    private final JTextField txtId;
    private final JTextField txtNama;
    private final JTextField txtNoTlp;
    private final JTextField txtAlamat;
    private final JTextField txtArea;
    private final JComboBox<String> cmbShift;
    private final JTextField txtJam;

    public VolunteerController(JTextField txtId, JTextField txtNama, JTextField txtNoTlp,
            JTextField txtAlamat, JTextField txtArea, JComboBox<String> cmbShift,
            JTextField txtJam, JComboBox<String> cmbFilter, JTable tabel, JLabel pesan,
            String dicatatOleh) {
        super(tabel, pesan, cmbFilter, KOLOM);
        this.dicatatOleh = dicatatOleh;
        this.txtId = txtId;
        this.txtNama = txtNama;
        this.txtNoTlp = txtNoTlp;
        this.txtAlamat = txtAlamat;
        this.txtArea = txtArea;
        this.cmbShift = cmbShift;
        this.txtJam = txtJam;
    }

    public void simpan() {
        Volunteer data = bacaForm();
        if (data == null) {
            return;
        }
        try {
            data.setIdVolunteer(dao.idBerikutnya());
            data.setDicatatOleh(dicatatOleh);
            dao.simpan(data);
            muat();
            kosongkanForm();
            pesan("Data " + data.getIdVolunteer() + " tersimpan.");
        } catch (SQLException ex) {
            gagal("Gagal menyimpan data", ex);
        }
    }

    public void ubah() {
        Volunteer lama = dataTerpilih();
        if (lama == null) {
            pesan("Pilih dulu baris yang akan diubah.");
            return;
        }
        Volunteer baru = bacaForm();
        if (baru == null) {
            return;
        }
        baru.setIdVolunteer(lama.getIdVolunteer());
        try {
            dao.ubah(baru);
            muat();
            pesan("Data " + lama.getIdVolunteer() + " diperbarui.");
        } catch (SQLException ex) {
            gagal("Gagal mengubah data", ex);
        }
    }

    @Override
    protected List<Volunteer> ambilSemua() throws SQLException {
        return dao.semua();
    }

    @Override
    protected List<Volunteer> ambilCari(String kata, int kolom) throws SQLException {
        return dao.cari(kata, kolom);
    }

    @Override
    protected Object[] keBaris(Volunteer data) {
        return new Object[]{
            data.getIdVolunteer(), data.getNama(), data.getNoTlp(), data.getAlamat(),
            data.getAreaTugas(), data.getShiftHari(), data.getJamKontribusi()};
    }

    @Override
    protected String idDari(Volunteer data) {
        return data.getIdVolunteer();
    }

    @Override
    protected void hapusData(String id) throws SQLException {
        dao.hapus(id);
    }

    @Override
    protected void isiForm(Volunteer data) {
        txtId.setText(data.getIdVolunteer());
        txtNama.setText(data.getNama());
        txtNoTlp.setText(data.getNoTlp());
        txtAlamat.setText(data.getAlamat());
        txtArea.setText(data.getAreaTugas());
        cmbShift.setSelectedItem(data.getShiftHari());
        txtJam.setText(String.valueOf(data.getJamKontribusi()));
        pesan("Baris " + data.getIdVolunteer() + " dipilih. Ubah isian lalu klik Ubah.");
    }

    @Override
    protected void kosongkanForm() {
        txtId.setText("");
        txtNama.setText("");
        txtNoTlp.setText("");
        txtAlamat.setText("");
        txtArea.setText("");
        cmbShift.setSelectedIndex(0);
        txtJam.setText("");
    }

    @Override
    protected String teksBiodata(Volunteer data) {
        return data.getBiodata()
                + "\n\n" + data.catatJadwalMakan()
                + "\n" + data.lakukanGrooming()
                + "\n" + data.updateKebersihan();
    }

    private Volunteer bacaForm() {
        Volunteer data = new Volunteer();
        data.setNama(txtNama.getText().trim());
        if (!data.login()) {
            pesan("Nama wajib diisi.");
            return null;
        }
        Integer jam = angka(txtJam.getText(), "Jam kontribusi");
        if (jam == null) {
            return null;
        }
        if (jam <= 0) {
            pesan("Jam kontribusi harus lebih dari 0.");
            return null;
        }
        data.setNoTlp(txtNoTlp.getText().trim());
        data.setAlamat(txtAlamat.getText().trim());
        data.setAreaTugas(txtArea.getText().trim());
        data.setShiftHari(String.valueOf(cmbShift.getSelectedItem()));
        data.setJamKontribusi(jam);
        return data;
    }
}
