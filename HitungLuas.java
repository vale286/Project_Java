package praktikum;

public class HitungLuas {
    
    void HitungLuasPersegi() {
    int sisi = 5;
    int luas = sisi * sisi;
    System.out.println("Luas persegi dengan sisi " + sisi + " adalah: " + luas);
}

public static void main(String[] args) {
    
    HitungLuas hitung = new HitungLuas();
    hitung.HitungLuasPersegi();
  }
}