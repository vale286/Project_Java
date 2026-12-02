package praktikum;

import praktikum.AccessModifier;

public class Main {
    public static void main(String[] args) {
        // Membuat objek dari AccessModifier
        AccessModifier contoh = new AccessModifier();

        // Mengakses publicVar 
        System.out.println("PublicVar: " + contoh.publicVar);

        // Mengakses defaultVar (default modifier)
        System.out.println("DefaultVar: " + contoh.defaultVar);

        // Mengakses protectedVar melalui subclass
        SubClass sub = new SubClass();
        sub.tampilkanProtectedVar();

        // Mengakses privateVar melalui method public
        contoh.tampilkanPrivateVar();
    }
}
