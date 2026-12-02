package praktikum;

public class Mahasiswa {
    // Static variable
    public static String jurusan = "Teknik Informatika";
    
    // Instance variable
    String nama;
    int umur;
 
    // Constructor
    Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Method untuk menampilkan informasi mahasiswa
    void tampilkanInfo() {
        System.out.println("Nama    : " + nama);
        System.out.println("Umur    : " + umur);
        System.out.println("Jurusan : " + jurusan);
        System.out.println();
    }

    public static void main(String[] args) {
        // Membuat objek Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Vallen", 20);
        Mahasiswa mhs2 = new Mahasiswa("Lala", 20);

        // Menampilkan informasi awal
        mhs1.tampilkanInfo();
        mhs2.tampilkanInfo();

        // Mengubah nilai variabel static jurusan
        Mahasiswa.jurusan = "Sistem Informasi";

        // Menampilkan kembali informasi setelah perubahan jurusan
        System.out.println("Setelah jurusan diubah:\n");
        mhs1.tampilkanInfo();
        mhs2.tampilkanInfo();
    }
}
