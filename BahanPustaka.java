public abstract class BahanPustaka {
    private String idBahanPustaka;
    private String judul;
    private int tahunTerbit;

    // Konstruktor berparameter
    public BahanPustaka(String idBahanPustaka, String judul, int tahunTerbit) {
        this.idBahanPustaka = idBahanPustaka;
        this.judul = judul;
        this.tahunTerbit = tahunTerbit;
    }

    // Getter
    public String getIdBahanPustaka() {
        return idBahanPustaka;
    }

    public String getJudul() {
        return judul;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    // Abstract method untuk di-override
    public abstract String getInfo();
}