package petcare.model;

import java.util.Locale;

/** Relawan yang membantu operasional harian shelter. */
public class Volunteer extends Person implements OperasionalShelter {

    private static final double INSENTIF_PER_JAM = 10_000;

    private String idVolunteer;
    private String areaTugas;
    private String shiftHari;
    private int jamKontribusi;

    public Volunteer() {
    }

    public Volunteer(String idVolunteer, String nama, String noTlp, String alamat,
            String areaTugas, String shiftHari, int jamKontribusi) {
        super(nama, noTlp, alamat);
        this.idVolunteer = idVolunteer;
        this.areaTugas = areaTugas;
        this.shiftHari = shiftHari;
        this.jamKontribusi = jamKontribusi;
    }

    public String getIdVolunteer() {
        return idVolunteer;
    }

    public void setIdVolunteer(String idVolunteer) {
        this.idVolunteer = idVolunteer;
    }

    public String getAreaTugas() {
        return areaTugas;
    }

    public void setAreaTugas(String areaTugas) {
        this.areaTugas = areaTugas;
    }

    public String getShiftHari() {
        return shiftHari;
    }

    public void setShiftHari(String shiftHari) {
        this.shiftHari = shiftHari;
    }

    public int getJamKontribusi() {
        return jamKontribusi;
    }

    public void setJamKontribusi(int jamKontribusi) {
        this.jamKontribusi = jamKontribusi;
    }

    public double hitungInsentif() {
        return jamKontribusi * INSENTIF_PER_JAM;
    }

    public String catatJadwalMakan() {
        return "Mencatat pemberian makan pada shift " + shiftHari + ".";
    }

    public String lakukanGrooming() {
        return "Melakukan grooming hewan di area " + areaTugas + ".";
    }

    public String updateKebersihan() {
        return "Memperbarui laporan kebersihan kandang.";
    }

    @Override
    public double hitungBiayaAtauInsentif() {
        return hitungInsentif();
    }

    @Override
    public String getBiodata() {
        return String.format(Locale.forLanguageTag("id-ID"),
                "ID Volunteer : %s%n"
                + "Nama         : %s%n"
                + "No. Tlp      : %s%n"
                + "Alamat       : %s%n"
                + "Area Tugas   : %s%n"
                + "Shift        : %s%n"
                + "Jam Kontribusi : %d jam%n"
                + "Insentif     : Rp %,.0f",
                idVolunteer, getNama(), getNoTlp(), getAlamat(),
                areaTugas, shiftHari, jamKontribusi, hitungInsentif());
    }

    @Override
    public String tampilkanTugas() {
        return "Bertugas di area " + areaTugas + " pada shift " + shiftHari + ".";
    }

    @Override
    public boolean cekStatusAktif() {
        return jamKontribusi > 0;
    }
}
