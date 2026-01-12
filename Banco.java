import java.util.*;
public class Banco {
    public static void main(String[] args) {
        
    HashMap <String, Double> cuentas = new HashMap<>();

    cuentas.put("Juan", 100.0);
    System.out.println("Saldo inicial: " + cuentas.get("Juan"));

    double saldoActual = cuentas.get("Juan");
    double ingresarDinero = saldoActual + 500.0;

    cuentas.put("Juan", ingresarDinero);
    
    cuentas.put("Juan", cuentas.get("Juan") - 60);

    System.out.println("Saldo final es de: " + cuentas.get("Juan"));
    }
}
