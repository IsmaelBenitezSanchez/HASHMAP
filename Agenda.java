
import java.util.*;

public class Agenda {

    public static void main(String[] args) {
        HashMap<String, String> contactos = new HashMap<>();

        contactos.put("Pedro", "123456");
        contactos.put("Ana", "456789");
        contactos.put("Sofia", "753951");

        String numeroPedro = contactos.get("Pedro");
        System.out.println("El número de Pedro es: " + numeroPedro);

        String numeroBatman = contactos.get("Batman");

        if (numeroBatman == null) {
            System.out.println("No tienes el número de Batman.");
        } else {
            System.out.println("El número de Batman es: " + numeroBatman);
        }

        contactos.remove("Ana");
        System.out.println("Agenda final: " + contactos);
    }
}
