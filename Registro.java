import java.util.*;
public class Registro {
    public static void main(String[] args) {
        HashMap<String, String> registro = new HashMap<>();
        registro.put("Ismael", "12345");
        registro.put("Jose", "789456");

        System.out.println("Usuarios conectados: " + registro);

        String usuarioNuevo = "admin";

        if (registro.containsKey("admin")){
            System.out.println("El nombre " + usuarioNuevo + " ya existe");
        } else {
            registro.put(usuarioNuevo, "753954");
        }

        String usuarioNuevo1 = "Lucia";

        if (registro.containsKey("Lucia")) {
            System.out.println("El nombre " + usuarioNuevo1 + " ya existe");
        } else {
            registro.put(usuarioNuevo1, "987512");
        }
        System.out.println("Toda la base de datos: " + registro);
    }
}
