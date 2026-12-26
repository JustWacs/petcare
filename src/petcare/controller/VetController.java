package petcare.controller;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import petcare.dao.VetDao;
import petcare.model.Veterinarian;

/** Alur CRUD untuk tab Dokter Hewan. */
public class VetController extends CrudController<Veterinarian> {

    private static final String[] KOLOM = {"SIP", "Nama", "No. Tlp", "Alamat", "Spesialis", "Jadwal", "Tarif"};

    private final VetDao dao = new VetDao();
    private final String dicatatOleh;
    private final JTextField txtId;
    private final JTextField txtNama;
    private final JTextField txtNoTlp;
    private final JTextField txtAlamat;
    private final JTextField txtSpesialis;
    private final JComboBox<String> cmbJadwal;
    private final JTextField txtTarif;

    public VetController(JTextField txtId, JTextField txtNama, JTextField txtNoTlp,
            JTextField txtAlamat, JTextField txtSpesialis, JComboBox<String> cmbJadwal,
            JTextField txtTarif, JComboBox<String> cmbFilter, JTable tabel, JLabel pesan,
            String dicatatOleh) {
        super(tabel, pesan, cmbFilter, KOLOM);
        this.dicatatOleh = dicatatOleh;
        this.txtId = txtId;
        this.txtNama = txtNama;
        this.txtNoTlp = txtNoTlp;
        this.txtAlamat = txtAlamat;
        this.txtSpesialis = txtSpesialis;
        this.cmbJadwal = cmbJadwal;
        this.txtTarif = txtTarif;
    }

    public void simpan() {
        Veterinarian data = bacaForm();
        if (data == null) {
            return;
        }
        try {
            data.setNoSip(dao.idBerikutnya());
            data.setDicatatOleh(dicatatOleh);
            dao.simpan(data);
            muat();
            kosongkanForm();
            pesan("Data " + data.getNoSip() + " tersimpan.");
        } catch (SQLException ex) {
            gagal("Gagal menyimpan data", ex);
        }
    }

    public void ubah() {
        Veterinarian lama = dataTerpilih();
        if (lama == null) {
            pesan("Pilih dulu baris yang akan diubah.");
            return;
        }
        Veterinarian baru = bacaForm();
        if (baru == null) {
            return;
        }
        baru.setNoSip(lama.getNoSip());
        try {
            dao.ubah(baru);
            muat();
            pesan("Data " + lama.getNoSip() + " diperbarui.");
        } catch (SQLException ex) {
            gagal("Gagal mengubah data", ex);
        }
    }

    @Override
    protected List<Veterinarian> ambilSemua() throws SQLException {
        return dao.semua();
    }

    @Override
    protected List<Veterinarian> ambilCari(String kata, int kolom) throws SQLException {
        return dao.cari(kata, kolom);
    }

    @Override
    protected Object[] keBaris(Veterinarian data) {
        return new Object[]{
            data.getNoSip(), data.getNama(), data.getNoTlp(), data.getAlamat(),
            data.getSpesialisasi(), data.getJadwalKlinik(), data.getTarifKonsultasi()};
    }

    @Override
    protected String idDari(Veterinarian data) {
        return data.getNoSip();
    }

    @Override
    protected void hapusData(String id) throws SQLException {
        dao.hapus(id);
    }

    @Override
    protected void isiForm(Veterinarian data) {
        txtId.setText(data.getNoSip());
        txtNama.setText(data.getNama());
        txtNoTlp.setText(data.getNoTlp());
        txtAlamat.setText(data.getAlamat());
        txtSpesialis.setText(data.getSpesialisasi());
        cmbJadwal.setSelectedItem(data.getJadwalKlinik());
        txtTarif.setText(String.valueOf(data.getTarifKonsultasi()));
        pesan("Baris " + data.getNoSip() + " dipilih. Ubah isian lalu klik Ubah.");
    }

    @Override
    protected void kosongkanForm() {
        txtId.setText("");
        txtNama.setText("");
        txtNoTlp.setText("");
        txtAlamat.setText("");
        txtSpesialis.setText("");
        cmbJadwal.setSelectedIndex(0);
        txtTarif.setText("");
    }

    @Override
    protected String teksBiodata(Veterinarian data) {
        return data.getBiodata()
                + "\n\n" + data.periksaHewan()
                + "\n" + data.beriResepObat()
                + "\n" + data.validasiAdopsi();
    }

    private Veterinarian bacaForm() {
        Veterinarian data = new Veterinarian();
        data.setNama(txtNama.getText().trim());
        if (!data.login()) {
            pesan("Nama wajib diisi.");
            return null;
        }
        Double tarif = desimal(txtTarif.getText(), "Tarif konsultasi");
        if (tarif == null) {
            return null;
        }
        if (tarif < 0) {
            pesan("Tarif konsultasi tidak boleh negatif.");
            return null;
        }
        data.setNoTlp(txtNoTlp.getText().trim());
        data.setAlamat(txtAlamat.getText().trim());
        data.setSpesialisasi(txtSpesialis.getText().trim());
        data.setJadwalKlinik(String.valueOf(cmbJadwal.getSelectedItem()));
        data.setTarifKonsultasi(tarif);
        return data;
    }
}
