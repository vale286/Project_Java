package praktikum;

public class Hewan {
    private String namaHewan;
    private int jumlahKaki;
    private String makanan;
    private String tipeHewan;

    // Konstruktor untuk mengisi atribut
    public Hewan(String namaHewan, int jumlahKaki, String makanan, String tipeHewan) {
        this.namaHewan = namaHewan;
        this.jumlahKaki = jumlahKaki;
        this.makanan = makanan;
        this.tipeHewan = tipeHewan;
    }

    // Method untuk menampilkan informasi hewan
    public void tampilkanInfo() {
        System.out.println("Nama hewan: " + namaHewan);
        System.out.println("Jumlah kaki: " + jumlahKaki);
        System.out.println("Makanan: " + makanan);
        System.out.println("Tipe hewan: " + tipeHewan);
    }
}
