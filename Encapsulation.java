package praktikum3;

public class Encapsulation {
    private String nama;
    private int usia;
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public int getUsia() {
        return usia;
    }
    
    public void setUsia(int Usia) {
        this.usia = Usia;
    }
    
    public static void main(String args[]) {
        Encapsulation en = new Encapsulation();
        en.setNama("Vallen");
        en.setUsia(19);
        
        System.out.println("nama: " + en.getNama());
        System.out.println("usia: " + en.getUsia());
    }
    
}
