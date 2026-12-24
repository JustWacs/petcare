package petcare.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import petcare.model.OperasionalShelter;
import petcare.view.TabelModel;

/**
 * Kerangka operasi CRUD yang sama untuk ketiga entitas: muat, cari, hapus,
 * tampilkan biodata, dan pesan status. Subclass mengisi detail form dan SQL.
 */
public abstract class CrudController<T extends OperasionalShelter> {

    protected final JTable tabel;
    protected final JLabel lblPesan;
    protected final JComboBox<String> cmbFilter;
    protected final TabelModel model;
    protected List<T> daftar = new ArrayList<>();
    private Runnable saatDataBerubah;

    protected CrudController(JTable tabel, JLabel lblPesan, JComboBox<String> cmbFilter, String[] kolom) {
        this.tabel = tabel;
        this.lblPesan = lblPesan;
        this.cmbFilter = cmbFilter;
        this.model = new TabelModel(kolom);

        tabel.setModel(model);
        tabel.setAutoCreateRowSorter(true);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                T data = dataTerpilih();
                if (data != null) {
                    isiForm(data);
                }
            }
        });
    }

    /** Dipanggil setiap kali isi tabel selesai dimuat ulang. */
    public void setSaatDataBerubah(Runnable aksi) {
        this.saatDataBerubah = aksi;
    }

    public void muat() {
        muat("");
    }

    public void muat(String kata) {
        try {
            boolean kosong = kata == null || kata.isBlank();
            daftar = kosong ? ambilSemua() : ambilCari(kata.trim(), indeksFilter());
            model.setRowCount(0);
            for (T data : daftar) {
                model.addRow(keBaris(data));
            }
            pesan(kosong
                    ? "Menampilkan " + daftar.size() + " data."
                    : "Ditemukan " + daftar.size() + " data untuk \"" + kata.trim() + "\".");
            if (saatDataBerubah != null) {
                saatDataBerubah.run();
            }
        } catch (SQLException ex) {
            gagal("Gagal memuat data", ex);
        }
    }

    public void bersih() {
        tabel.clearSelection();
        kosongkanForm();
        pesan("Form dikosongkan. ID baru diisi otomatis saat disimpan.");
    }

    public void hapus() {
        T data = dataTerpilih();
        if (data == null) {
            pesan("Pilih dulu baris yang akan dihapus.");
            return;
        }
        String id = idDari(data);
        int jawab = JOptionPane.showConfirmDialog(tabel,
                "Hapus data " + id + "?", "Konfirmasi hapus",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            hapusData(id);
            muat();
            kosongkanForm();
            pesan("Data " + id + " dihapus.");
        } catch (SQLException ex) {
            gagal("Gagal menghapus data", ex);
        }
    }

    public void biodata() {
        T data = dataTerpilih();
        if (data == null) {
            pesan("Pilih dulu baris yang ingin dilihat.");
            return;
        }
        String status = data.cekStatusAktif() ? "aktif" : "tidak aktif";
        JOptionPane.showMessageDialog(tabel,
                teksBiodata(data) + "\n\nTugas  : " + data.tampilkanTugas() + "\nStatus : " + status,
                "Biodata", JOptionPane.INFORMATION_MESSAGE);
    }

    public int jumlah() {
        return daftar.size();
    }

    /** Data hasil pemuatan terakhir, dipakai untuk ringkasan lintas entitas. */
    public List<T> data() {
        return daftar;
    }

    protected T dataTerpilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            return null;
        }
        int barisModel = tabel.convertRowIndexToModel(baris);
        return barisModel >= 0 && barisModel < daftar.size() ? daftar.get(barisModel) : null;
    }

    protected int indeksFilter() {
        return cmbFilter == null ? 0 : cmbFilter.getSelectedIndex();
    }

    protected void pesan(String teks) {
        lblPesan.setText(teks);
    }

    protected void gagal(String judul, SQLException ex) {
        pesan(judul + ".");
        JOptionPane.showMessageDialog(tabel, judul + ":\n" + ex.getMessage(),
                "Error database", JOptionPane.ERROR_MESSAGE);
    }

    protected Integer angka(String teks, String namaField) {
        try {
            return Integer.parseInt(teks.trim());
        } catch (NumberFormatException ex) {
            pesan(namaField + " harus berupa angka.");
            return null;
        }
    }

    protected Double desimal(String teks, String namaField) {
        try {
            return Double.parseDouble(teks.trim());
        } catch (NumberFormatException ex) {
            pesan(namaField + " harus berupa angka.");
            return null;
        }
    }

    protected String wajib(String teks, String namaField) {
        String nilai = teks == null ? "" : teks.trim();
        if (nilai.isEmpty()) {
            pesan(namaField + " wajib diisi.");
            return null;
        }
        return nilai;
    }

    protected abstract List<T> ambilSemua() throws SQLException;

    protected abstract List<T> ambilCari(String kata, int kolom) throws SQLException;

    protected abstract Object[] keBaris(T data);

    protected abstract String idDari(T data);

    protected abstract void hapusData(String id) throws SQLException;

    protected abstract void isiForm(T data);

    protected abstract void kosongkanForm();

    protected abstract String teksBiodata(T data);
}
