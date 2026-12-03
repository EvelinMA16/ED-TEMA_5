package com.evelinsystem.ordenamiento.clases;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class quicksort {

    // Stores the steps of the sorting process
    private List<String> pasos = new ArrayList<>();
    // Executes the QuickSort algorithm
    public void ordenar(int[] numeros) {
        // Clears the previous sorting steps
        pasos.clear();
        // Creates a copy of the original numbers
        int[] datos = numeros.clone();
        // Displays the original data
        pasos.add("DATOS ORIGINALES: " + Arrays.toString(datos));
        // Starts the QuickSort algorithm
        quickSort(datos, 0, datos.length - 1);
        // Displays the final sorted result
        pasos.add("RESULTADO FINAL: " + Arrays.toString(datos));
    }
    // Applies QuickSort recursively
    private void quickSort(int[] datos, int inicio, int fin) {
        // Checks if the section contains more than one element
        if (inicio < fin) {
            // Divides the array and obtains the pivot position
            int pivote = particion(datos, inicio, fin);
            // Sorts the elements on the left side of the pivot
            quickSort(datos, inicio, pivote - 1);
            // Sorts the elements on the right side of the pivot
            quickSort(datos, pivote + 1, fin);
        }
    }
    // Divides the array using a pivot
    private int particion(int[] datos, int inicio, int fin) {
        // Selects the last element as the pivot
        int pivote = datos[fin];
        // Initializes the index for smaller elements
        int i = inicio - 1;
        // Creates lists to store smaller and greater elements
        List<Integer> menores = new ArrayList<>();
        List<Integer> mayores = new ArrayList<>();

        // Identifies the smaller and greater numbers
        for (int j = inicio; j < fin; j++) {

            if (datos[j] <= pivote) {
                menores.add(datos[j]);
            } else {
                mayores.add(datos[j]);
            }
        }
        // Displays the pivot and its groups
        pasos.add("PIVOTE: " + pivote);
        pasos.add("MENORES O IGUALES: " + menores);
        pasos.add("MAYORES: " + mayores);
        // Compares the elements with the pivot
        for (int j = inicio; j < fin; j++) {
            if (datos[j] <= pivote) {
                // Moves the index of smaller elements
                i++;
                // Swaps the current element with the element at index i
                int auxiliar = datos[i];
                datos[i] = datos[j];
                datos[j] = auxiliar;
            }
        }
        // Places the pivot in its correct position
        int auxiliar = datos[i + 1];

        datos[i + 1] = datos[fin];
        datos[fin] = auxiliar;
        // Displays the result of the partition
        pasos.add("RESULTADO DE LA PARTICIÓN: "
                + Arrays.toString(datos));
        // Returns the final position of the pivot
        return i + 1;
    }
    // Returns the steps of the sorting process
    public List<String> getPasos() {
        return pasos;
    }
}