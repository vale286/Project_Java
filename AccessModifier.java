package praktikum;

public class AccessModifier {
    
    // public modifier
    public String publicVar = "Public Variable";
    
    // private modifier
    public String privateVar = "Private Variable";
    
    // protected modifier 
    protected String protectedVar = "Protected Variable";
    
    // Default modifier
    String defaultVar = "Default Variable";
    
    // method private
    public void tampilkanPrivateVar () {
        System.out.println("privateVar : " + privateVar);
    
    }
}

class SubClass extends AccessModifier {
    public void tampilkanProtectedVar() {
        // protected 
        System.out.println("ProtectedVar dari Subclass: " + protectedVar);
        
    }
}






