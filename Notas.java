import java.util.*;

public class Notas {
    public static void main(String[] args) {
        Map<String, Integer> notas = new HashMap<>();

        notas.put("Ana", 9);
        notas.put("Juan", 4);
        notas.put("Luis", 7);
        notas.put("Maria", 10);

        for (String nombre : notas.keySet()) {
            
            int nota = notas.get(nombre);

            System.out.println("Alumno: " + nombre + " - Nota: " + nota);

        }
    }
}