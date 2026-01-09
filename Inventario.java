import java.util.*;

public class Inventario {
    public static void main(String[] args) {
        HashMap<String, Double> productos = new HashMap<>();

        productos.put("Manzana", 0.50);
        productos.put("Pera", 0.80);
        productos.put("Leche", 2.50);

        // BUSCAR EL PRECIO DE LA LECHE
        System.out.println("El precio de la leche es: " + productos.get("Leche"));

        // ELIMINAR PERA
        productos.remove("Pera");
        
        // COMPROBAR QUE NO ESTA PERA
        boolean existePera = productos.containsKey("Pera");
        
        if (existePera) {
            System.out.println("Hay peras.");
        } else {
            System.out.println("No hay peras.");
        }
        
        System.out.println("Inventario final: " + productos);
    }
}