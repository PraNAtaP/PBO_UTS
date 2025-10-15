import java.time.LocalDate;

public class Peminjaman {
    private String idPinjam;
    private LocalDate tanggalPinjam;
    private LocalDate tanggalKembali;
    private Anggota peminjam; // Aggregation
    private BahanPustaka itemDipinjam; // Aggregation

    // Konstruktor berparameter
    public Peminjaman(String idPinjam, Anggota peminjam, BahanPustaka itemDipinjam) {
        this.idPinjam = idPinjam;
        this.peminjam = peminjam;
        this.itemDipinjam = itemDipinjam;
        this.tanggalPinjam = LocalDate.now();
        this.tanggalKembali = null; // Awalnya null
    }

    // Setter
    public void setTanggalKembali(LocalDate tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public void infoPeminjaman() {
        System.out.println("===== Detail Peminjaman =====");
        System.out.println("ID Pinjam: " + idPinjam);
        System.out.println("Peminjam: " + peminjam.getNama());
        System.out.println("Item: " + itemDipinjam.getJudul());
        System.out.println("Tanggal Pinjam: " + tanggalPinjam);
        System.out.println("Status: " + (tanggalKembali == null ? "Masih Dipinjam" : "Sudah Kembali"));
    }
}