import java.util.*;
public class Traductor {
    public static void main(String[] args) {
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("A1", "H");
        diccionario.put("B2", "O");
        diccionario.put("C3", "L");
        diccionario.put("D4", "A");

        List<String> mensajeOculto = new ArrayList<>();
        mensajeOculto.add("A1");
        mensajeOculto.add("B2");
        mensajeOculto.add("C3");
        mensajeOculto.add("D4");

        for (String codigo : mensajeOculto){
            String letra = diccionario.get(codigo);
            System.out.println(letra);
        }
    }
}
