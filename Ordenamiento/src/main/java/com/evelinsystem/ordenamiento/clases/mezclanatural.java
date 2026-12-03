package com.evelinsystem.ordenamiento.clases;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class mezclanatural {

    // Sorts the data using the Natural Merge method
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

        // Displays the original data
        pasos.add("DATOS ORIGINALES: " +
                Arrays.toString(arreglo));
        // Initializes the pass counter
        int pasada = 1;
        // Repeats the process until the array is completely sorted
        while (true) {
            // Stores the natural sequences found
            List<List<Integer>> bloques = new ArrayList<>();
            // Creates a list for the current sequence
            List<Integer> bloque = new ArrayList<>();
            // Adds the first element to the current sequence
            bloque.add(arreglo[0]);
            // Identifies the natural sequences in the array
            for (int i = 1; i < arreglo.length; i++) {
                // Checks if the current element maintains ascending order
                if (arreglo[i] >= arreglo[i - 1]) {
                    bloque.add(arreglo[i]);
                } else {
                    // Stores the completed sequence
                    bloques.add(bloque);
                    // Creates a new sequence
                    bloque = new ArrayList<>();
                    // Adds the current element to the new sequence
                    bloque.add(arreglo[i]);
                }
            }
            // Adds the last sequence to the list
            bloques.add(bloque);

            // Displays the current pass
            pasos.add("PASADA " + pasada);
            pasos.add("Secuencias naturales encontradas:");

            // Displays each natural sequence
            for (int i = 0; i < bloques.size(); i++) {
                pasos.add("Bloque " + (i + 1) + ": " +
                        bloques.get(i));
            }

            // Stops the process if only one sequence remains
            if (bloques.size() == 1) {
                break;
            }
            // Creates a list to store the merged sequences
            List<Integer> resultado = new ArrayList<>();
            // Merges the natural sequences in pairs
            for (int i = 0; i < bloques.size(); i += 2) {
                // Adds the remaining sequence if there is no pair
                if (i + 1 >= bloques.size()) {
                    resultado.addAll(bloques.get(i));
                } else {
                    // Merges two sequences in ascending order
                    resultado.addAll(
                            mezclar(bloques.get(i), bloques.get(i + 1))
                    );
                }
            }
            // Copies the merged result back into the array
            for (int i = 0; i < resultado.size(); i++) {
                arreglo[i] = resultado.get(i);
            }
            // Displays the result of the current combination
            pasos.add("Combinación de secuencias: " +
                    Arrays.toString(arreglo));
            // Increases the pass counter
            pasada++;
        }
        // Displays the final sorted array
        pasos.add("RESULTADO FINAL: " +
                Arrays.toString(arreglo));
        // Returns all the steps of the sorting process
        return pasos;
    }
    // Merges two lists in ascending order
    private static List<Integer> mezclar(
            List<Integer> a, List<Integer> b) {
        // Stores the merged elements
        List<Integer> resultado = new ArrayList<>();
        // Initializes the indexes of both lists
        int i = 0, j = 0;
        // Compares the elements and adds the smallest one
        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) {
                resultado.add(a.get(i++));
            } else {
                resultado.add(b.get(j++));
            }
        }
        // Adds the remaining elements from the first list
        while (i < a.size()) {
            resultado.add(a.get(i++));
        }
        // Adds the remaining elements from the second list
        while (j < b.size()) {
            resultado.add(b.get(j++));
        }
        // Returns the merged list
        return resultado;
    }
}