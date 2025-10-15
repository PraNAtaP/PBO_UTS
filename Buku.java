public class Buku extends BahanPustaka {
    private String isbn;
    private String penulis;

    // Konstruktor berparameter
    public Buku(String idBahanPustaka, String judul, int tahunTerbit, String isbn, String penulis) {
        super(idBahanPustaka, judul, tahunTerbit);
        this.isbn = isbn;
        this.penulis = penulis;
    }

    // Getter
    public String getIsbn() {
        return isbn;
    }

    public String getPenulis() {
        return penulis;
    }

    // Method Overriding
    @Override
    public String getInfo() {
        return String.format("Buku: %s\nPenulis: %s\nISBN: %s\nTahun: %d", 
                super.getJudul(), this.penulis, this.isbn, super.getTahunTerbit());
    }
}