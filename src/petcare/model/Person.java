package petcare.model;

/** Data dasar setiap orang di PetCare. */
public abstract class Person {

    private String nama;
    private String noTlp;
    private String alamat;
    private String dicatatOleh;

    public Person() {
    }

    public Person(String nama, String noTlp, String alamat) {
        this.nama = nama;
        this.noTlp = noTlp;
        this.alamat = alamat;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoTlp() {
        return noTlp;
    }

    public void setNoTlp(String noTlp) {
        this.noTlp = noTlp;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    /** Username petugas yang pertama kali mencatat data ini. */
    public String getDicatatOleh() {
        return dicatatOleh;
    }

    public void setDicatatOleh(String dicatatOleh) {
        this.dicatatOleh = dicatatOleh;
    }

    /** Identitas minimum terisi: nama tidak kosong. */
    public boolean login() {
        return nama != null && !nama.isBlank();
    }

    /** Biodata lengkap, isinya berbeda tiap subclass. */
    public abstract String getBiodata();

    /** Nilai rupiah: biaya untuk pemilik, insentif untuk petugas. */
    public abstract double hitungBiayaAtauInsentif();
}
