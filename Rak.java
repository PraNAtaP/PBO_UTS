import java.util.ArrayList;
import java.util.List;

public class Rak {
    private int nomorRak;
    private List<BahanPustaka> daftarBahanPustaka;

    // Konstruktor berparameter
    public Rak(int nomorRak) {
        this.nomorRak = nomorRak;
        this.daftarBahanPustaka = new ArrayList<>(); // Composition
    }

    public void tambahBahanPustaka(BahanPustaka bp) {
        this.daftarBahanPustaka.add(bp);
    }
    
    public void tampilkanIsiRak() {
        System.out.println("Isi Rak Nomor " + this.nomorRak + ":");
        for (BahanPustaka bp : daftarBahanPustaka) {
            System.out.println("- " + bp.getJudul());
        }
    }

    // Method Overloading #1
    public BahanPustaka cariBahanPustaka(String judul) {
        for (BahanPustaka bp : daftarBahanPustaka) {
            if (bp.getJudul().equalsIgnoreCase(judul)) {
                return bp;
            }
        }
        return null;
    }

    // Method Overloading #2 (beda signature)
    public BahanPustaka cariBahanPustaka(String judul, int tahunTerbit) {
        for (BahanPustaka bp : daftarBahanPustaka) {
            if (bp.getJudul().equalsIgnoreCase(judul) && bp.getTahunTerbit() == tahunTerbit) {
                return bp;
            }
        }
        return null;
    }
}