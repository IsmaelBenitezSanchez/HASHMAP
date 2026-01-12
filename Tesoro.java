import java.util.*;
public class Tesoro {
    public static void main(String[] args) {
        HashMap<String, String> mapaPirata = new HashMap<>();
        mapaPirata.put("Playa", "Torre");
        mapaPirata.put("Torre", "Montaña");
        mapaPirata.put("Montaña", "Cueva");
        mapaPirata.put("Cueva", "Tesoro");

        String lugarActual = "Playa";

        // containsKey hace como buscador
        while (mapaPirata.containsKey(lugarActual)) { 
            lugarActual = mapaPirata.get(lugarActual);
            System.out.println("Has llegado a: " + lugarActual);

            if (lugarActual.equals("Tesoro")){
                System.out.println("Has llegado al tesoro");
            }
        }
    }
}
