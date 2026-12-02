package praktikum;

public class methodParameter {
    
    String nama;
    public String setNama (String nama) {
        return this.nama = nama;
    }
    
    public static void main(String args[]) {
        // TODO code application logic here
        
        methodParameter mp = new methodParameter();
        mp.setNama("Vallen");
        System.out.println(mp.nama);
    }
}
