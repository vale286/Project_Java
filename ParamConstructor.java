package praktikum3;

public class ParamConstructor {
    String nama;
    int nim, semester;

    public ParamConstructor(String nama, int nim, int semester) {
        this.nama = nama;
        this.nim = nim;
        this.semester = semester;
    }
    
    public void info() {
        System.out.println("nama: " + nama + "\nnim: " + nim + "\nsemester: " + semester);
    }
    
    public static void main(String args[]) {
        ParamConstructor pc = new ParamConstructor("Vallen", 1232002032, 4);
        pc.info();
    }
    
}
