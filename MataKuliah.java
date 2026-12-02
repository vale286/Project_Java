package praktikum3;

public class MataKuliah {
    protected String namaMataKuliah;

    public MataKuliah(String namaMataKuliah) {
        this.namaMataKuliah = namaMataKuliah;
    }

    protected void tampilkanInfo() {
        System.out.println("Mata Kuliah:");
        System.out.println("Nama Mata Kuliah: " + namaMataKuliah);
    }
}

