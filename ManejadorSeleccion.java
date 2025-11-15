package SopaDeLetras;

import javax.swing.*;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.util.List;

public class ManejadorSeleccion implements ActionListener {

    private JButton[][] tablero;
    private List<String> palabrasParaEncontrar;
    private List<String> palabrasEncontradas;
    private JTextArea palabrasEncontradasTextArea;
    private JButton primerBotonClicado;
    private Color colorOriginalPrimerBoton; // Para guardar el color original


    public ManejadorSeleccion(JButton[][] tablero, List<String> palabrasParaEncontrar, List<String> palabrasEncontradas, JTextArea palabrasEncontradasTextArea) {
        this.tablero = tablero;
        this.palabrasParaEncontrar = palabrasParaEncontrar;
        this.palabrasEncontradas = palabrasEncontradas;
        this.palabrasEncontradasTextArea = palabrasEncontradasTextArea;
        this.primerBotonClicado = null;
        this.colorOriginalPrimerBoton = null;
       
    }
     
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton botonClicado = (JButton) e.getSource();

        if (primerBotonClicado == null) {
            // Primer clic: registrar el botón
            primerBotonClicado = botonClicado;
            colorOriginalPrimerBoton = primerBotonClicado.getBackground(); // Guardar el color original
            primerBotonClicado.setBackground(Color.YELLOW);
        } else {
            // Segundo clic: procesar la selección
            String palabraSeleccionada = obtenerPalabraSeleccionada(primerBotonClicado, botonClicado);
            if (palabraSeleccionada != null) {
                // Aquí iría la lógica para validar la palabra
            	 boolean palabraCorrecta = true;
                palabraCorrecta = validarPalabra(palabraSeleccionada);

                if (palabraCorrecta) {
                    marcarPalabraEncontrada(primerBotonClicado, botonClicado);
                    if (!palabrasEncontradas.contains(palabraSeleccionada)) { // Evitar duplicados
                        palabrasEncontradas.add(palabraSeleccionada);
                        actualizarAreaPalabrasEncontradas();
                        if (palabrasEncontradas.size() == palabrasParaEncontrar.size()) {
                            JOptionPane.showMessageDialog(null, "¡Enhorabuena, has encontrado todas las palabras!", "¡Victoria!", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "¡Palabra incorrecta!", "Error", JOptionPane.ERROR_MESSAGE);
                    resetearColorPrimerBoton(); // Resetear el color solo en caso de error

                }
            } else {
                resetearColorPrimerBoton();
            }
            // Resetear para la siguiente selección
            primerBotonClicado = null;
            colorOriginalPrimerBoton = null;
        }
    }

    private void resetearColorPrimerBoton() {
        if (primerBotonClicado != null) {
            primerBotonClicado.setBackground(colorOriginalPrimerBoton);
        }
    }

    private String obtenerPalabraSeleccionada(JButton inicio, JButton fin) {
        int filaInicio = -1, columnaInicio = -1;
        int filaFin = -1, columnaFin = -1;

        // Obtener las coordenadas de los botones
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j] == inicio) {
                    filaInicio = i;
                    columnaInicio = j;
                }
                if (tablero[i][j] == fin) {
                    filaFin = i;
                    columnaFin = j;
                }
            }
        }

        if (filaInicio == -1 || columnaInicio == -1 || filaFin == -1 || columnaFin == -1) {
            return null; // Alguno de los botones no se encontró (error)
        }

        // Determinar la dirección y extraer la palabra
        StringBuilder palabra = new StringBuilder();
        int deltaFila = Integer.compare(filaFin, filaInicio);
        int deltaColumna = Integer.compare(columnaFin, columnaInicio);

        if (Math.abs(filaFin - filaInicio) == Math.abs(columnaFin - columnaInicio) || filaFin == filaInicio || columnaFin == columnaInicio) {
            // Es horizontal, vertical o diagonal
            int filaActual = filaInicio;
            int columnaActual = columnaInicio;
            while (true) {
                if (filaActual < 0 || filaActual >= tablero.length || columnaActual < 0 || columnaActual >= tablero[0].length) {
                    return null; // Se salió del tablero (error en la selección)
                }
                palabra.append(tablero[filaActual][columnaActual].getText());
                if (filaActual == filaFin && columnaActual == columnaFin) {
                    break;
                }
                filaActual += deltaFila;
                columnaActual += deltaColumna;
            }
            return palabra.toString();
        } else {
            return null; // No es una línea recta (horizontal, vertical o diagonal)
        }
    }
    // Nuevo método para resetear el estado del manejador
    public void resetearEstado() {
        primerBotonClicado = null;
        colorOriginalPrimerBoton = null;
    }

    private boolean validarPalabra(String palabra) {
        return palabrasParaEncontrar.contains(palabra);
    }

    private void marcarPalabraEncontrada(JButton inicio, JButton fin) {
        int filaInicio = -1, columnaInicio = -1;
        int filaFin = -1, columnaFin = -1;

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j] == inicio) {
                    filaInicio = i;
                    columnaInicio = j;
                }
                if (tablero[i][j] == fin) {
                    filaFin = i;
                    columnaFin = j;
                }
            }
        }

        int deltaFila = Integer.compare(filaFin, filaInicio);
        int deltaColumna = Integer.compare(columnaFin, columnaInicio);

        int filaActual = filaInicio;
        int columnaActual = columnaInicio;
        while (true) {
            tablero[filaActual][columnaActual].setBackground(Color.GREEN);
            if (filaActual == filaFin && columnaActual == columnaFin) {
                break;
            }
            filaActual += deltaFila;
            columnaActual += deltaColumna;
        }
    }

    private void actualizarAreaPalabrasEncontradas() {
        StringBuilder texto = new StringBuilder();
        for (String palabra : palabrasEncontradas) {
            texto.append(palabra).append("\n");
        }
        this.palabrasEncontradasTextArea.setText(texto.toString());
    }
}