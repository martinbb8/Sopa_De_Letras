package SopaDeLetras;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Personalizado {

    public List<String> palabras() {
        List<String> palabrasLista = new ArrayList<>();
        String palabra;
        for (int i = 0; i < 5; i++) {
            palabra = JOptionPane.showInputDialog("Introduce una palabra:");
            if (palabra == null && palabrasLista.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Introduce al menos una palabra válida o te dejaré en bucle infinito");
                i--;
                continue;
            }
            if (palabra == null) { // Usuario cancela
                break;
            }
            palabra = palabra.trim(); // Eliminar espacios en blanco
            if (palabra.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No puedes introducir palabras vacias");
                i--;
                continue;
            }
            if (palabra.length() < 3 || palabra.length() > 10) {
                JOptionPane.showMessageDialog(null, "Entrada no válida. La palabra debe tener al menos 3 letras y un máximo de 10");
                i--; // Decrementar para repetir la entrada
                continue;
            }
            if (palabra.matches("^[a-zA-ZñÑ]+$")) { // Verificar solo letras
                palabrasLista.add(palabra.toUpperCase());
            } else {
                JOptionPane.showMessageDialog(null, "Entrada no válida. Ingresa solo letras sin acentos.");
                i--; // Restar uno al contador para repetir la entrada
            }
          
        }
        
        
        return palabrasLista;
    }
}
