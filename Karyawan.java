package praktikum;

public class Karyawan {
    // Deklarasi variabel
    String nama;
    String jabatan;
    double gajipokok;
    double tunjangan;
    double jumlahGaji;

    // Method void untuk mengisi data karyawan
    public void buatData(String nama, String jabatan, double gajipokok, double tunjangan) {
        this.nama = nama;
        this.jabatan = jabatan;
        this.gajipokok = gajipokok;
        this.tunjangan = tunjangan;
    }

    // Method void untuk menghitung jumlah gaji
    public void hitungJumlahGaji() {
        jumlahGaji = gajipokok + tunjangan;
    }

    // Method return untuk mengembalikan jumlah gaji
    public double getJumlahGaji() {
        return jumlahGaji;
    }

    // Method untuk menampilkan data karyawan
    public void tampilkanData() {
        System.out.println("Nama Karyawan : " + nama);
        System.out.println("Jabatan       : " + jabatan);
        System.out.println("Gaji Pokok    : Rp " + gajipokok);
        System.out.println("Tunjangan     : Rp " + tunjangan);
        System.out.println("Jumlah Gaji   : Rp " + getJumlahGaji());
    }

    public static void main(String[] args) {
        // Membuat objek karyawan
        Karyawan karyawan1 = new Karyawan();
        
        // Mengisi data karyawan
        karyawan1.buatData("Baptista Yohana Vallen", "Data Engineer", 5000000, 1500000);
        
        // Menghitung jumlah gaji
        karyawan1.hitungJumlahGaji();
        
        // Menampilkan data karyawan
        karyawan1.tampilkanData();
    }
}


