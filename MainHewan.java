package praktikum;

public class MainHewan {
    public static void main(String[] args) {
        // Membuat objek dari kelas Hewan
        Hewan hewan1 = new Hewan("Harimau", 4, "Daging", "Karnivora");
        Hewan hewan2 = new Hewan("Kerbau", 4, "Rumput", "Herbivora");

        // Menampilkan informasi hewan
        System.out.println("Data hewan 1:");
        hewan1.tampilkanInfo();

        System.out.println("\nData hewan 2:");
        hewan2.tampilkanInfo();
    }
}
