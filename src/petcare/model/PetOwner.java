package petcare.model;

import java.util.Locale;

/** Pemilik hewan yang menitipkan hewan di shelter. */
public class PetOwner extends Person implements OperasionalShelter {

    private static final double TARIF_PER_HARI = 50_000;

    private String idOwner;
    private String namaHewan;
    private String jenisHewan;
    private int durasiTitip;

    public PetOwner() {
    }

    public PetOwner(String idOwner, String nama, String noTlp, String alamat,
            String namaHewan, String jenisHewan, int durasiTitip) {
        super(nama, noTlp, alamat);
        this.idOwner = idOwner;
        this.namaHewan = namaHewan;
        this.jenisHewan = jenisHewan;
        this.durasiTitip = durasiTitip;
    }

    public String getIdOwner() {
        return idOwner;
    }

    public void setIdOwner(String idOwner) {
        this.idOwner = idOwner;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public void setNamaHewan(String namaHewan) {
        this.namaHewan = namaHewan;
    }

    public String getJenisHewan() {
        return jenisHewan;
    }

    public void setJenisHewan(String jenisHewan) {
        this.jenisHewan = jenisHewan;
    }

    public int getDurasiTitip() {
        return durasiTitip;
    }

    public void setDurasiTitip(int durasiTitip) {
        this.durasiTitip = durasiTitip;
    }

    public double hitungBiayaTitip() {
        return durasiTitip * TARIF_PER_HARI;
    }

    /** Aksi menitipkan hewan, teksnya ditampilkan pada dialog Biodata. */
    public String titipHewan() {
        return "Menitipkan " + namaHewan + " (" + jenisHewan + ") selama "
                + durasiTitip + " hari.";
    }

    /** Status titipan berdasarkan durasi. */
    public String cekStatusHewan() {
        return durasiTitip > 0 ? "Titipan aktif" : "Titipan selesai";
    }

    @Override
    public double hitungBiayaAtauInsentif() {
        return hitungBiayaTitip();
    }

    @Override
    public String getBiodata() {
        return String.format(Locale.forLanguageTag("id-ID"),
                "ID Owner     : %s%n"
                + "Nama         : %s%n"
                + "No. Tlp      : %s%n"
                + "Alamat       : %s%n"
                + "Nama Hewan   : %s%n"
                + "Jenis Hewan  : %s%n"
                + "Durasi Titip : %d hari%n"
                + "Biaya Titip  : Rp %,.0f",
                idOwner, getNama(), getNoTlp(), getAlamat(),
                namaHewan, jenisHewan, durasiTitip, hitungBiayaTitip());
    }

    @Override
    public String tampilkanTugas() {
        return "Menitipkan " + namaHewan + " (" + jenisHewan + ") selama "
                + durasiTitip + " hari.";
    }

    @Override
    public boolean cekStatusAktif() {
        return durasiTitip > 0;
    }
}
