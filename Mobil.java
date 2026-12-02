package praktikum;

public class Mobil {
    
    int kecepatan;
    void setKecepatan(int k) {
        
        kecepatan = k;
    }
    
    void tampilkanKecepatan() {
        
        System.out.println("Kecepatan mobil : " + kecepatan + "km/jam");
    }
    
    public static void main(String args[]) {
        
        Mobil m = new Mobil();
        m.setKecepatan(80);
        m.tampilkanKecepatan();
    }
    
}
