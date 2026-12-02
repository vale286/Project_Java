package praktikum3;

// Class Mahasiswa dengan Constructor Default
class Mahasiswa {
    String nama;
    String nim;
    String alamat;

    // Constructor default
    Mahasiswa() {
        nama = "Baptista Yohana Vallen";
        nim = "1232002032";
        alamat = "Jl. Menteng Atas Barat";

        // Menampilkan isi variabel
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Alamat: " + alamat);
    }
}

// Class Main untuk menjalankan program
public class MahasiswaConstructor {
    public static void main(String[] args) {
        // Membuat objek dari Mahasiswa
        Mahasiswa mhs = new Mahasiswa();
    }
}



