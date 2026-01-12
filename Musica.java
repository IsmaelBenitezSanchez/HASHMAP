import java.util.*;
public class Musica {
    public static void main(String[] args) {
        List<String> playlist = new ArrayList<>();

        playlist.add("Despacito");
        playlist.add("Gasolina");
        playlist.add("Imagine");

        System.out.println("Lista completa de canciones: " + playlist);

        playlist.remove("Despacito");

        int total = playlist.size();

        System.out.println("El total de las canciones es: " + total);

        System.out.println("La primera de la lista es: " + playlist.get(0));

        playlist.add(1, "Thriller");

        System.out.println("La lista final es: " + playlist);
    }
}
