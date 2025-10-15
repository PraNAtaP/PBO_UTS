public class Majalah extends BahanPustaka {
    private String edisi;
    private String penerbit;

    // Konstruktor berparameter
    public Majalah(String idBahanPustaka, String judul, int tahunTerbit, String edisi, String penerbit) {
        super(idBahanPustaka, judul, tahunTerbit);
        this.edisi = edisi;
        this.penerbit = penerbit;
    }
    
    // Getter
    public String getEdisi() {
        return edisi;
    }

    public String getPenerbit() {
        return penerbit;
    }

    // Method Overriding
    @Override
    public String getInfo() {
        return String.format("Majalah: %s\nPenerbit: %s\nEdisi: %s\nTahun: %d", 
                super.getJudul(), this.penerbit, this.edisi, super.getTahunTerbit());
    }
}