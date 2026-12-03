package com.evelinsystem.ordenamiento.clases;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class mezcladirecta {

    // Sorts the data using the Direct Merge method
    public static List<String> ordenar(int[] datos) {
        // Stores the steps of the sorting process
        List<String> pasos = new ArrayList<>();

        // Checks if the array is null or empty
        if (datos == null || datos.length == 0) {
            pasos.add("No hay datos para ordenar.");
            return pasos;
        }
        // Creates a copy of the original array
        int[] arreglo = datos.clone();

        // Stores the number of elements in the array
        int n = arreglo.length;
        // Repeatedly increases the block size to merge the data
        for (int tam = 1; tam < n; tam *= 2) {

            // Displays the current block size
            pasos.add("PASADA CON BLOQUES DE TAMAÑO: " + tam);

            // Processes pairs of blocks
            for (int inicio = 0; inicio < n; inicio += 2 * tam) {

                // Calculates the middle and ending positions of the blocks
                int medio = Math.min(inicio + tam, n);
                int fin = Math.min(inicio + 2 * tam, n);

                // Skips the process if there is no second block
                if (medio >= fin) continue;
                // Creates two lists to store the blocks
                List<Integer> izquierda = new ArrayList<>();
                List<Integer> derecha = new ArrayList<>();
                // Copies the elements of the first block
                for (int i = inicio; i < medio; i++) {
                    izquierda.add(arreglo[i]);
                }
                // Copies the elements of the second block
                for (int i = medio; i < fin; i++) {
                    derecha.add(arreglo[i]);
                }
                // Displays both blocks before merging
                pasos.add("Bloque 1: " + izquierda);
                pasos.add("Bloque 2: " + derecha);
                // Initializes the indexes used to merge the blocks
                int i = 0, j = 0, k = inicio;
                // Compares the elements and merges them in ascending order
                while (i < izquierda.size() && j < derecha.size()) {
                    if (izquierda.get(i) <= derecha.get(j)) {
                        arreglo[k++] = izquierda.get(i++);
                    } else {
                        arreglo[k++] = derecha.get(j++);
                    }
                }

                // Copies the remaining elements from the first block
                while (i < izquierda.size()) {
                    arreglo[k++] = izquierda.get(i++);
                }
                // Copies the remaining elements from the second block
                while (j < derecha.size()) {
                    arreglo[k++] = derecha.get(j++);
                }
                // Displays the array after merging the blocks
                pasos.add("Intercalación: " +
                        Arrays.toString(arreglo));
            }
            // Displays the result of the current pass
            pasos.add("Resultado de la pasada: " +
                    Arrays.toString(arreglo));
        }
        // Displays the final sorted array
        pasos.add("RESULTADO FINAL: " + Arrays.toString(arreglo));
        // Returns all the steps of the sorting process
        return pasos;
    }
}