public class Main {
    public static void main(String[] args) {
        // 1. Membuat objek
        Anggota anggota1 = new Anggota("A001", "Pranata Putrandana");
        Buku buku1 = new Buku("B001", "Belajar React Native", 2021, "123-23", "Petani Kode");
        Majalah majalah1 = new Majalah("M001", "Fashion 2005", 2023, "Oktober", "Gramedia");
        
        Rak rak1 = new Rak(1);

        // 2. Mendemonstrasikan relasi Composition
        rak1.tambahBahanPustaka(buku1);
        rak1.tambahBahanPustaka(majalah1);
        rak1.tampilkanIsiRak();
        System.out.println();
        
        // 3. Mendemonstrasikan Polimorfisme (dengan Override)
        System.out.println("--- Demo Polimorfisme & Override ---");
        BahanPustaka item = rak1.cariBahanPustaka("Dasar-Dasar PBO");
        if (item != null) {
            System.out.println(item.getInfo()); // Memanggil getInfo() milik Buku
        }
        System.out.println();

        // 4. Mendemonstrasikan relasi Aggregation
        System.out.println("--- Demo Agregasi (Peminjaman) ---");
        Peminjaman pinjam1 = new Peminjaman("P01", anggota1, buku1);
        pinjam1.infoPeminjaman();
        // Anggota dan Buku tetap ada meskipun objek Peminjaman tidak digunakan lagi.
        System.out.println("\nNama Anggota: " + anggota1.getNama());
        System.out.println();
        
        // 5. Mendemonstrasikan Overloading
        System.out.println("--- Demo Overloading ---");
        BahanPustaka hasilCari1 = rak1.cariBahanPustaka("Fashion 2005");
        System.out.println("Hasil cari (nama): " + (hasilCari1 != null ? hasilCari1.getJudul() : "Tidak ketemu"));
        
        BahanPustaka hasilCari2 = rak1.cariBahanPustaka("Fashion 2005", 2023);
        System.out.println("Hasil cari (nama+tahun): " + (hasilCari2 != null ? hasilCari2.getJudul() : "Tidak ketemu"));
    }
}