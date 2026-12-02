package praktikum3;

import java.util.Scanner;
        
public class MainMhs {
    public static void main(String[] args) {
        Scanner input;
        input = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String namaMahasiswa = input.nextLine();
        System.out.print("Masukkan NIM mahasiswa: ");
        String nimMahasiswa = input.nextLine();

        System.out.print("Masukkan nama dosen: ");
        String namaDosen = input.nextLine();

        System.out.print("Masukkan nama mata kuliah: ");
        String namaMatkul = input.nextLine();

        Mahasiswa mhs;
        mhs = new Mahasiswa(namaMahasiswa, nimMahasiswa);
        Dosen dosen = new Dosen(namaDosen);
        MataKuliah mk = new MataKuliah(namaMatkul);

        System.out.println("\n===Informasi Mahasiswa===");
        mhs.tampilkanInfo();
        System.out.println();
        dosen.tampilkanInfo();
        System.out.println();
        mk.tampilkanInfo();

        input.close();
    }
}
