package SopaDeLetras;

import javax.swing.*;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class Principal {

    private InterfaceGrafica interfaz;
    private Informatica logicaInformatica;
    private Ingles logicaIngles;
    private Personalizado personalizado;
    private ColocarPalabras colocarPalabras;
    private List<String> palabras;
    public Principal() {
        interfaz = new InterfaceGrafica();
        interfaz.setVisible(true);
        interfaz.getPalabrasTextArea().setVisible(false);
        palabras = new ArrayList<>();
        logicaInformatica = new Informatica();
        logicaIngles = new Ingles();
        personalizado = new Personalizado();
        colocarPalabras = new ColocarPalabras();

        // Inicializar el tablero en blanco al inicio
        limpiarTablero();

        interfaz.getBtnIniciarJuego().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<String> palabras = null;
                limpiarTablero();
               
             
                if (interfaz.getPersonalizadoRadioButton().isSelected()) {
                    palabras = personalizado.palabras();
                } else if (interfaz.getInformaticaRadioButton().isSelected()) {
                    palabras = obtenerPalabrasInformatica(); // Llamada al método para palabras de informática
                } else if (interfaz.getInglesRadioButton().isSelected()) {
                    palabras = obtenerPalabrasIngles(); // Llamada al método para palabras de inglés
                }

                if (palabras != null && !palabras.isEmpty()) {
                    // Limpiar el tablero antes de una nueva partida
                    limpiarTablero();
                    StringBuilder palabrasTexto = new StringBuilder();
                    for (String palabra : palabras) {
                        palabrasTexto.append(palabra).append("\n");
                    }
                    interfaz.getPalabrasTextArea().setText(palabrasTexto.toString());
                    colocarPalabras.ponerPalabras(interfaz.getBotonesTablero(), palabras);
                    interfaz.setPalabrasParaEncontrar(palabras); // Pasar las palabras a InterfaceGrafica
                } else if (!interfaz.getPersonalizadoRadioButton().isSelected()) {
                    JOptionPane.showMessageDialog(null, "Por favor, selecciona una opción o un tema.");
                }
            }
        });

        // ActionListener para el siRadioButton
        interfaz.getSiRadioButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                interfaz.getPalabrasTextArea().setVisible(true);
            }
        });

        // ActionListener para el noRadioButton
        interfaz.getNoRadioButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                interfaz.getPalabrasTextArea().setVisible(false);
            }
        });
    }

    private List<String> obtenerPalabrasInformatica() {
        String temaSeleccionado = (String) interfaz.getcomboBox1().getSelectedItem();
       
        if (temaSeleccionado != null) {
            switch (temaSeleccionado) {
                case "Lenguaje de Marcas":
                    palabras = logicaInformatica.informatica1();
                    break;
                case "Base de Datos":
                    palabras = logicaInformatica.informatica2();
                    break;
                case "Entorno de Desarrollo":
                    palabras = logicaInformatica.informatica3();
                    break;
                case "Programación":
                    palabras = logicaInformatica.informatica4();
                    break;
            }
        }
        return palabras;
    }

    private List<String> obtenerPalabrasIngles() {
        String temaSeleccionado = (String) interfaz.getcomboBox2().getSelectedItem();
        
        if (temaSeleccionado != null) {
            switch (temaSeleccionado) {
                case "Cuerpo humano":
                    palabras = logicaIngles.ingles1();
                    break;
                case "Cosas de casa":
                    palabras = logicaIngles.ingles2();
                    break;
                case "Partes de una ciudad":
                    palabras = logicaIngles.ingles3();
                    break;
                case "Informática":
                    palabras = logicaIngles.ingles4();
                    break;
            }
        }
        return palabras;
    }

    private void limpiarTablero() {
        JButton[][] botones = interfaz.getBotonesTablero();
        if (botones != null) {
            Color colorOriginal = new JButton().getBackground(); // Obtener el color por defecto de un nuevo botón
            for (int i = 0; i < botones.length; i++) {
                for (int j = 0; j < botones[0].length; j++) {
                    botones[i][j].setText("");
                    botones[i][j].setBackground(colorOriginal); // Restablecer al color por defecto
                }
            }
        }
        interfaz.getPalabrasTextArea().setText("");
        interfaz.getPalabrasEncontradas().clear(); // Limpiar la lista de palabras encontradas
        interfaz.getPalabrasEncontradasTextArea().setText(""); // Limpiar el área de texto de palabras encontradas
    }
    public List<String> getPalabras(){
    	return palabras;
    }

    public static void main(String[] args) {
        new Principal();
    }
}
    