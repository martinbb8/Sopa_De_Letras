package SopaDeLetras;

import javax.swing.*;
import java.util.List;
import java.util.Random;

public class ColocarPalabras {

    private Random random = new Random();
    private char[] letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZÑ".toCharArray();

    public void ponerPalabras(JButton[][] tablero, List<String> palabras) {
        for (String palabra : palabras) {
            colocarPalabra(tablero, palabra.toUpperCase()); // Aseguramos mayúsculas
        }
        rellenarSopa(tablero);
    }

    private void colocarPalabra(JButton[][] tablero, String palabra) {
        boolean colocada = false;
        int intentos = 0;
        while (!colocada && intentos < 1000) { // Intentamos colocar la palabra varias veces
            intentos++;
            int filaInicio = random.nextInt(tablero.length);
            int columnaInicio = random.nextInt(tablero[0].length);
           // boolean invertida = random.nextInt(100) < 25;
            int orientacion = random.nextInt(100);
            int deltaFila = 0;
            int deltaColumna = 0;

            if (orientacion < 35) { // Horizontal
                deltaColumna = 1;
            } else if (orientacion < 70) { // Vertical
                deltaFila = 1;
            } else { // Diagonal
                deltaFila = 1;
                deltaColumna = 1;
            }

           // if (invertida) {
             //   palabra = new StringBuilder(palabra).reverse().toString();
            //}

            if (puedeColocar(tablero, palabra, filaInicio, columnaInicio, deltaFila, deltaColumna)) {
                colocar(tablero, palabra, filaInicio, columnaInicio, deltaFila, deltaColumna);
                colocada = true;
            }
        }
        if (!colocada) {
            System.err.println("No se pudo colocar la palabra: " + palabra);
        }
    }

    private boolean puedeColocar(JButton[][] tablero, String palabra, int fila, int columna, int deltaFila, int deltaColumna) {
        for (int i = 0; i < palabra.length(); i++) {
            int nuevaFila = fila + i * deltaFila;
            int nuevaColumna = columna + i * deltaColumna;

            if (nuevaFila < 0 || nuevaFila >= tablero.length || nuevaColumna < 0 || nuevaColumna >= tablero[0].length) {
                return false; // Fuera de límites
            }

            if (tablero[nuevaFila][nuevaColumna].getText().length() > 0 &&
                !tablero[nuevaFila][nuevaColumna].getText().equals(String.valueOf(palabra.charAt(i)))) {
                return false; // Conflicto de letras
            }
        }
        return true;
    }

    private void colocar(JButton[][] tablero, String palabra, int fila, int columna, int deltaFila, int deltaColumna) {
        for (int i = 0; i < palabra.length(); i++) {
            int nuevaFila = fila + i * deltaFila;
            int nuevaColumna = columna + i * deltaColumna;
            tablero[nuevaFila][nuevaColumna].setText(String.valueOf(palabra.charAt(i)));
        }
    }

    public void rellenarSopa(JButton[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j].getText().isEmpty()) {
                    tablero[i][j].setText(String.valueOf(letras[random.nextInt(letras.length)]));
                }
            }
        }
    }
}