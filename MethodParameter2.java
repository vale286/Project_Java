package praktikum;

public class MethodParameter2 {
    int hour, minute, second;

    // Method untuk mengatur durasi
    public void duration(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    // Method untuk menampilkan informasi durasi
    public void info() {
        System.out.println("Total waktu: " + hour + " jam " + minute + " menit " + second + " detik");
    }

    public static void main(String args[]) {
        // Membuat objek dari kelas MethodParameter2
        MethodParameter2 mp = new MethodParameter2();
        mp.duration(1, 30, 50); // Mengatur durasi
        mp.info(); // Menampilkan informasi
    }
}
