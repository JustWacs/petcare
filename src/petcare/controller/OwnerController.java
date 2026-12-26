package petcare.controller;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import petcare.dao.OwnerDao;
import petcare.model.PetOwner;

/** Alur CRUD untuk tab Pet Owner. */
public class OwnerController extends CrudController<PetOwner> {

    private static final String[] KOLOM = {"ID", "Nama", "No. Tlp", "Hewan", "Jenis", "Durasi"};

    private final OwnerDao dao = new OwnerDao();
    private final String dicatatOleh;
    private final JTextField txtId;
    private final JTextField txtNama;
    private final JTextField txtNoTlp;
    private final JTextField txtAlamat;
    private final JTextField txtHewan;
    private final JComboBox<String> cmbJenis;
    private final JTextField txtDurasi;

    public OwnerController(JTextField txtId, JTextField txtNama, JTextField txtNoTlp,
            JTextField txtAlamat, JTextField txtHewan, JComboBox<String> cmbJenis,
            JTextField txtDurasi, JComboBox<String> cmbFilter, JTable tabel, JLabel pesan,
            String dicatatOleh) {
        super(tabel, pesan, cmbFilter, KOLOM);
        this.dicatatOleh = dicatatOleh;
        this.txtId = txtId;
        this.txtNama = txtNama;
        this.txtNoTlp = txtNoTlp;
        this.txtAlamat = txtAlamat;
        this.txtHewan = txtHewan;
        this.cmbJenis = cmbJenis;
        this.txtDurasi = txtDurasi;
    }

    public void simpan() {
        PetOwner data = bacaForm();
        if (data == null) {
            return;
        }
        try {
            data.setIdOwner(dao.idBerikutnya());
            data.setDicatatOleh(dicatatOleh);
            dao.simpan(data);
            muat();
            kosongkanForm();
            pesan("Data " + data.getIdOwner() + " tersimpan.");
        } catch (SQLException ex) {
            gagal("Gagal menyimpan data", ex);
        }
    }

    public void ubah() {
        PetOwner lama = dataTerpilih();
        if (lama == null) {
            pesan("Pilih dulu baris yang akan diubah.");
            return;
        }
        PetOwner baru = bacaForm();
        if (baru == null) {
            return;
        }
        baru.setIdOwner(lama.getIdOwner());
        try {
            dao.ubah(baru);
            muat();
            pesan("Data " + lama.getIdOwner() + " diperbarui.");
        } catch (SQLException ex) {
            gagal("Gagal mengubah data", ex);
        }
    }

    @Override
    protected List<PetOwner> ambilSemua() throws SQLException {
        return dao.semua();
    }

    @Override
    protected List<PetOwner> ambilCari(String kata, int kolom) throws SQLException {
        return dao.cari(kata, kolom);
    }

    @Override
    protected Object[] keBaris(PetOwner data) {
        return new Object[]{
            data.getIdOwner(), data.getNama(), data.getNoTlp(),
            data.getNamaHewan(), data.getJenisHewan(), data.getDurasiTitip() + " hari"};
    }

    @Override
    protected String idDari(PetOwner data) {
        return data.getIdOwner();
    }

    @Override
    protected void hapusData(String id) throws SQLException {
        dao.hapus(id);
    }

    @Override
    protected void isiForm(PetOwner data) {
        txtId.setText(data.getIdOwner());
        txtNama.setText(data.getNama());
        txtNoTlp.setText(data.getNoTlp());
        txtAlamat.setText(data.getAlamat());
        txtHewan.setText(data.getNamaHewan());
        cmbJenis.setSelectedItem(data.getJenisHewan());
        txtDurasi.setText(String.valueOf(data.getDurasiTitip()));
        pesan("Baris " + data.getIdOwner() + " dipilih. Ubah isian lalu klik Ubah.");
    }

    @Override
    protected void kosongkanForm() {
        txtId.setText("");
        txtNama.setText("");
        txtNoTlp.setText("");
        txtAlamat.setText("");
        txtHewan.setText("");
        cmbJenis.setSelectedIndex(0);
        txtDurasi.setText("");
    }

    @Override
    protected String teksBiodata(PetOwner data) {
        return data.getBiodata()
                + "\n\n" + data.titipHewan()
                + "\n" + data.cekStatusHewan();
    }

    private PetOwner bacaForm() {
        PetOwner data = new PetOwner();
        data.setNama(txtNama.getText().trim());
        if (!data.login()) {
            pesan("Nama wajib diisi.");
            return null;
        }
        Integer durasi = angka(txtDurasi.getText(), "Durasi titip");
        if (durasi == null) {
            return null;
        }
        if (durasi <= 0) {
            pesan("Durasi titip harus lebih dari 0 hari.");
            return null;
        }
        data.setNoTlp(txtNoTlp.getText().trim());
        data.setAlamat(txtAlamat.getText().trim());
        data.setNamaHewan(txtHewan.getText().trim());
        data.setJenisHewan(String.valueOf(cmbJenis.getSelectedItem()));
        data.setDurasiTitip(durasi);
        return data;
    }
}
