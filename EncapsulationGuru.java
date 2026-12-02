package praktikum3;

// Class Guru
class Guru {
    private String nama;
    private String nip;
    private String mataPelajaran;

    // Menggunakan Getter dan Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }
    
    

    public String getMataPelajaran() {
        return mataPelajaran;
    }

    public void setMataPelajaran(String mataPelajaran) {
        this.mataPelajaran = mataPelajaran;
    }
}

// Class turunan dari Guru
class KepalaSekolah extends Guru {
    private int tahunJabatan;

    // Getter dan Setter
    public int getTahunJabatan() {
        return tahunJabatan;
    }

    public void setTahunJabatan(int tahunJabatan) {
        this.tahunJabatan = tahunJabatan;
    }
}

// Class Main untuk menjalankan program
public class EncapsulationGuru {
    public static void main(String[] args) {
        // Membuat 3 objek KepalaSekolah
        KepalaSekolah ks1 = new KepalaSekolah();
        ks1.setNama("Pak Kenny");
        ks1.setNip("001");
        ks1.setMataPelajaran("Jaringan");
        ks1.setTahunJabatan(3);

        KepalaSekolah ks2 = new KepalaSekolah();
        ks2.setNama("Ibu Dita");
        ks2.setNip("002");
        ks2.setMataPelajaran("Informasi Proses Bisnis");
        ks2.setTahunJabatan(4);

        KepalaSekolah ks3 = new KepalaSekolah();
        ks3.setNama("Pak Dimas");
        ks3.setNip("003");
        ks3.setMataPelajaran("Data dan Algoritma");
        ks3.setTahunJabatan(3);

        // Menampilkan data ketiga kepala sekolah
        tampilkanInfo(ks1);
        tampilkanInfo(ks2);
        tampilkanInfo(ks3);

        // Mengubah tahun jabatan menjadi 4 untuk ks1
        ks1.setTahunJabatan(4);
        System.out.println("\nTahun Jabatan Diubah:");
        tampilkanInfo(ks1);
    }

    // Fungsi untuk Menampilkan Informasi
    public static void tampilkanInfo(KepalaSekolah ks) {
        System.out.println("\nNama: " + ks.getNama());
        System.out.println("NIP: " + ks.getNip());
        System.out.println("Mata Pelajaran: " + ks.getMataPelajaran());
        System.out.println("Tahun Jabatan: " + ks.getTahunJabatan());
    }
}
