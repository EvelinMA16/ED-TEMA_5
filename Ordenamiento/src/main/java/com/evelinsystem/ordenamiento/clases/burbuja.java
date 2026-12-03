package com.evelinsystem.ordenamiento.clases;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class burbuja {

    private List<String> pasos = new ArrayList<>();

    public void ordenar(int[] numeros) {

        pasos.clear();

        // Create a copy of the original numbers
        int[] datos = numeros.clone();

        int contador = 1;

        pasos.add("Datos originales: " + Arrays.toString(datos));

        // Bubble Sort algorithm
        for (int i = 0; i < datos.length - 1; i++) {

            for (int j = 0; j < datos.length - 1 - i; j++) {

                // Compare adjacent numbers
                if (datos[j] > datos[j + 1]) {

                    // Swap numbers
                    int auxiliar = datos[j];
                    datos[j] = datos[j + 1];
                    datos[j + 1] = auxiliar;

                    // Save sorting steps
                    pasos.add("Paso " + contador + ": "
                            + Arrays.toString(datos));

                    contador++;
                }
            }
        }

        // Display final result
        pasos.add("Resultado final: " + Arrays.toString(datos));
    }

    // Return sorting steps
    public List<String> getPasos() {
        return pasos;
    }
}