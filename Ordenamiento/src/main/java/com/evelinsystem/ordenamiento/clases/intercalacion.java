package com.evelinsystem.ordenamiento.clases;

import java.util.ArrayList;
import java.util.List;

public class intercalacion {

    // Sorts the data using the Intercalation method
    public static List<String> ordenar(int[] datos) {

        // Stores the steps of the sorting process
        List<String> pasos = new ArrayList<>();

        // Checks if the array is null or empty
        if (datos == null || datos.length == 0) {
            pasos.add("No hay datos para ordenar.");
            return pasos;
        }

        // Calculates the middle position to divide the data
        int mitad = (datos.length + 1) / 2;

        // Creates two lists to store the divided data
        List<Integer> izquierda = new ArrayList<>();
        List<Integer> derecha = new ArrayList<>();

        // Divides the data into two files
        for (int i = 0; i < datos.length; i++) {
            if (i < mitad) {
                izquierda.add(datos[i]);
            } else {
                derecha.add(datos[i]);
            }
        }

        // Displays the original division of the data
        pasos.add("División de los datos:");
        pasos.add("Archivo 1: " + izquierda);
        pasos.add("Archivo 2: " + derecha);

        // Sorts the elements of the first file in ascending order
        izquierda.sort(Integer::compareTo);

        // Sorts the elements of the second file in ascending order
        derecha.sort(Integer::compareTo);

        // Displays the sorted files
        pasos.add("Ordenamiento del archivo 1: " + izquierda);
        pasos.add("Ordenamiento del archivo 2: " + derecha);

        // Creates a list to store the final sorted result
        List<Integer> resultado = new ArrayList<>();

        // Initializes the indexes for both files
        int i = 0, j = 0;

        // Compares the elements of both files and merges them in order
        while (i < izquierda.size() && j < derecha.size()) {
            if (izquierda.get(i) <= derecha.get(j)) {
                resultado.add(izquierda.get(i++));
            } else {
                resultado.add(derecha.get(j++));
            }
        }

        // Adds the remaining elements from the first file
        while (i < izquierda.size()) {
            resultado.add(izquierda.get(i++));
        }

        // Adds the remaining elements from the second file
        while (j < derecha.size()) {
            resultado.add(derecha.get(j++));
        }

        // Displays the intercalation process and the final result
        pasos.add("Intercalación de los archivos:");
        pasos.add("Resultado final: " + resultado);

        // Returns the list containing all sorting steps
        return pasos;
    }
}