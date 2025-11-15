package SopaDeLetras;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Informatica {

    private List<String> lenguajeMarcas;
    private List<String> baseDatos;
    private List<String> entornoDesarrollo;
    private List<String> programacion;

    public Informatica() {
        lenguajeMarcas = List.of("HTML", "CSS", "JAVASCRIPT", "XML", "JSON", "ATRIBUTO", "SELECTOR", "ELEMENTO", "NAVEGADOR", "SEMANTICA", "ESTILOS", "SCRIPT", "DOCUMENTO", "ETIQUETA", "FRONTEND", "BACKEND", "FRAMEWORK", "LIBRERIA", "RESPONSIVE", "ACCESIBILIDAD");
        baseDatos = List.of("ENTIDAD", "SELECT", "UPDATE", "RELACION", "TRIGGERS", "CONSULTA", "TABLA", "COLUMNA", "PRIMARIA", "FORANEA", "INDICE", "MODELADO", "ESQUEMA", "NORMALIZACION", "TRANSACCION", "PROCEDIMIENTO", "ALMACENADO", "INTEGRIDAD", "REPLICACION", "SEGURIDAD");
        entornoDesarrollo = List.of("IDE", "COMPILADOR", "DEBUGGER", "VERSION", "CONTROL", "REPOSITORIO", "INTEGRACION", "DEPLOYMENT", "PLATAFORMA", "SERVIDOR", "CLIENTE", "API", "TESTING", "AUTOMATIZACION", "DEPENDENCIAS", "MAVEN", "GRADLE", "DOCKER", "VIRTUAL", "EMULADOR");
        programacion = List.of("VARIABLE", "FUNCION", "CLASE", "OBJETO", "METODO", "HERENCIA", "POLIMORFISMO", "INTERFAZ", "EXCEPCION", "BUCLE", "CONDICIONAL", "ALGORITMO", "ESTRUCTURA", "DATOS", "RECURSION", "CONCURRENCIA", "HILO", "PROCESO", "SINTAXIS", "SEMANTICA");

        // Filtrar palabras por longitud
        lenguajeMarcas = filterWords(lenguajeMarcas);
        baseDatos = filterWords(baseDatos);
        entornoDesarrollo = filterWords(entornoDesarrollo);
        programacion = filterWords(programacion);
    }

    private List<String> filterWords(List<String> words) {
        List<String> filtered = new ArrayList<>();
        for (String word : words) {
            if (word.length() >= 3 && word.length() <= 10) {
                filtered.add(word.toUpperCase()); // Aseguramos mayúsculas para consistencia
            }
        }
        return filtered;
    }

    public List<String> obtenerPalabrasAleatorias(List<String> listaPalabras) {
        if (listaPalabras.size() <= 5) {
            return new ArrayList<>(listaPalabras); // Devolver todas si no hay suficientes
        }
        List<String> seleccionadas = new ArrayList<>();
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < listaPalabras.size(); i++) {
            indices.add(i);
        }
        Collections.shuffle(indices); // Mezclar los índices aleatoriamente

        for (int i = 0; i < 5; i++) {
            seleccionadas.add(listaPalabras.get(indices.get(i)));
        }
        return seleccionadas;
    }

    public List<String> informatica1() {
        return obtenerPalabrasAleatorias(lenguajeMarcas);
    }

    public List<String> informatica2() {
        return obtenerPalabrasAleatorias(baseDatos);
    }

    public List<String> informatica3() {
        return obtenerPalabrasAleatorias(entornoDesarrollo);
    }

    public List<String> informatica4() {
        return obtenerPalabrasAleatorias(programacion);
    }
}