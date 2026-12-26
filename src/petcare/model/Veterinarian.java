package petcare.model;

import java.util.Locale;

/** Dokter hewan yang bertugas di shelter. */
public class Veterinarian extends Person implements OperasionalShelter {

    private String noSip;
    private String spesialisasi;
    private String jadwalKlinik;
    private double tarifKonsultasi;

    public Veterinarian() {
    }

    public Veterinarian(String noSip, String nama, String noTlp, String alamat,
            String spesialisasi, String jadwalKlinik, double tarifKonsultasi) {
        super(nama, noTlp, alamat);
        this.noSip = noSip;
        this.spesialisasi = spesialisasi;
        this.jadwalKlinik = jadwalKlinik;
        this.tarifKonsultasi = tarifKonsultasi;
    }

    public String getNoSip() {
        return noSip;
    }

    public void setNoSip(String noSip) {
        this.noSip = noSip;
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    public void setSpesialisasi(String spesialisasi) {
        this.spesialisasi = spesialisasi;
    }

    public String getJadwalKlinik() {
        return jadwalKlinik;
    }

    public void setJadwalKlinik(String jadwalKlinik) {
        this.jadwalKlinik = jadwalKlinik;
    }

    public double getTarifKonsultasi() {
        return tarifKonsultasi;
    }

    public void setTarifKonsultasi(double tarifKonsultasi) {
        this.tarifKonsultasi = tarifKonsultasi;
    }

    @Override
    public double hitungBiayaAtauInsentif() {
        return tarifKonsultasi;
    }

    public String periksaHewan() {
        return "Melakukan pemeriksaan kesehatan hewan pada jadwal " + jadwalKlinik + ".";
    }

    public String beriResepObat() {
        return "Memberikan resep obat untuk kasus " + spesialisasi + ".";
    }

    public String validasiAdopsi() {
        return "Memvalidasi kelayakan adopsi hewan.";
    }

    @Override
    public String getBiodata() {
        return String.format(Locale.forLanguageTag("id-ID"),
                "No. SIP      : %s%n"
                + "Nama         : %s%n"
                + "No. Tlp      : %s%n"
                + "Alamat       : %s%n"
                + "Spesialisasi : %s%n"
                + "Jadwal       : %s%n"
                + "Tarif        : Rp %,.0f",
                noSip, getNama(), getNoTlp(), getAlamat(),
                spesialisasi, jadwalKlinik, tarifKonsultasi);
    }

    @Override
    public String tampilkanTugas() {
        return "Memeriksa hewan dan menangani kasus " + spesialisasi
                + " setiap " + jadwalKlinik + ".";
    }

    @Override
    public boolean cekStatusAktif() {
        return noSip != null && !noSip.isBlank();
    }
}
