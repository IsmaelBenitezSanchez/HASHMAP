import java.util.*;

public class Restaurante {
    public static void main(String[] args) {
        HashMap<String, Double> menu = new HashMap<>();

        menu.put("Hamburguesa", 5.50);
        menu.put("Patatas", 2.00);
        menu.put("Refresco", 1.50);
        
        double total = 0;

        // PIDE HAMBURGUESA
        total = total + menu.get("Hamburgesa");
        
        // PIDE REFRESCO
        total = total + menu.get("Refresco");
        
        System.out.println("La cuenta final es: " + total);

        // HACIENDO DESCUENTO DE 1€
        total = total - 1.00;
        System.out.println("Precio con el descuento de 1€; " + total);
    }
}