package SopaDeLetras;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Ingles {

    private List<String> cuerpoHumano;
    private List<String> cosasCasa;
    private List<String> partesCiudad;
    private List<String> informatica;
 

    public Ingles() {
        cuerpoHumano = List.of("HAND", "HEAD", "FOOT", "ARM", "LEG", "NOSE", "EAR", "MOUTH", "EYE", "FINGER", "TOE", "HAIR", "NECK", "BACK", "CHEST", "STOMACH", "SHOULDER", "ELBOW", "KNEE", "WRIST");
        cosasCasa = List.of("TABLE", "CHAIR", "DOOR", "WINDOW", "BED", "SOFA", "LAMP", "PHONE", "CLOCK", "KNIFE", "FORK", "SPOON", "PLATE", "CUP", "BOOK", "PICTURE", "RADIO", "COMPUTER", "KEY", "WALLET");
        partesCiudad = List.of("STREET", "AVENUE", "PARK", "SQUARE", "BRIDGE", "BUILDING", "CHURCH", "SCHOOL", "HOSPITAL", "MARKET", "THEATER", "MUSEUM", "LIBRARY", "STADIUM", "OFFICE", "FACTORY", "POLICE", "STATION", "AIRPORT", "PORT");
        informatica = List.of("MOUSE", "KEYBOARD", "SCREEN", "PRINTER", "SERVER", "ROUTER", "MODEM", "SOFTWARE", "HARDWARE", "NETWORK", "INTERNET", "WEBSITE", "BROWSER", "EMAIL", "FOLDER", "FILE", "PROGRAM", "SYSTEM", "UPDATE", "DRIVER");

        // Filtrar palabras por longitud
        cuerpoHumano = filterWords(cuerpoHumano);
        cosasCasa = filterWords(cosasCasa);
        partesCiudad = filterWords(partesCiudad);
        informatica = filterWords(informatica);
    }

    private List<String> filterWords(List<String> words) {
        List<String> filtered = new ArrayList<>();
        for (String word : words) {
            if (word.length() >= 3 && word.length() <= 10) {
                filtered.add(word.toUpperCase());
            }
        }
        return filtered;
    }

    public List<String> obtenerPalabrasAleatorias(List<String> listaPalabras) {
        if (listaPalabras.size() <= 5) {
            return new ArrayList<>(listaPalabras);
        }
        List<String> seleccionadas = new ArrayList<>();
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < listaPalabras.size(); i++) {
            indices.add(i);
        }
        Collections.shuffle(indices);

        for (int i = 0; i < 5; i++) {
            seleccionadas.add(listaPalabras.get(indices.get(i)));
        }
        return seleccionadas;
    }

    public List<String> ingles1() {
        return obtenerPalabrasAleatorias(cuerpoHumano);
    }

    public List<String> ingles2() {
        return obtenerPalabrasAleatorias(cosasCasa);
    }

    public List<String> ingles3() {
        return obtenerPalabrasAleatorias(partesCiudad);
    }

    public List<String> ingles4() {
        return obtenerPalabrasAleatorias(informatica);
    }
}