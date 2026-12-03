package com.evelinsystem.ordenamiento.clases;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class radix {

    private List<String> pasos = new ArrayList<>();

    // Execute Radix Sort algorithm
    public void ordenar(int[] numeros) {
        pasos.clear();
        // Create a copy of the original numbers
        int[] datos = numeros.clone();

        pasos.add("DATOS ORIGINALES: " + Arrays.toString(datos));

        if (datos.length == 0) {
            pasos.add("No hay datos para ordenar.");
            return;
        }
        // Validate non-negative numbers
        for (int numero : datos) {
            if (numero < 0) {
                pasos.add("Radix Sort no admite números negativos.");
                return;
            }
        }
        int mayor = datos[0];
        for (int numero : datos) {
            if (numero > mayor) {
                mayor = numero;
            }
        }
        // Process each digit position
        for (long posicion = 1; mayor / posicion > 0; posicion *= 10) {
            pasos.add("POSICIÓN: " + nombrePosicion(posicion));
            // Show the digit groups
            StringBuilder grupos = new StringBuilder();
            for (int digito = 0; digito <= 9; digito++) {
                List<Integer> grupo = new ArrayList<>();
                for (int numero : datos) {
                    int valor = (int) ((numero / posicion) % 10);
                    if (valor == digito) {
                        grupo.add(numero);
                    }
                }
                if (!grupo.isEmpty()) {
                    grupos.append("Dígito ")
                            .append(digito)
                            .append(": ")
                            .append(grupo)
                            .append("\n");
                }
            }
            pasos.add("GRUPOS:\n" + grupos);
            // Perform counting sort by digit
            int[] salida = new int[datos.length];
            int[] conteo = new int[10];

            for (int numero : datos) {
                int digito = (int) ((numero / posicion) % 10);
                conteo[digito]++;
            }
            for (int i = 1; i < 10; i++) {
                conteo[i] += conteo[i - 1];
            }
            for (int i = datos.length - 1; i >= 0; i--) {
                int digito = (int) ((datos[i] / posicion) % 10);
                salida[conteo[digito] - 1] = datos[i];
                conteo[digito]--;
            }
            // Copy sorted values
            System.arraycopy(salida, 0, datos, 0, datos.length);

            pasos.add("RESULTADO DE " + nombrePosicion(posicion)
                    + ": " + Arrays.toString(datos));

            if (posicion > Long.MAX_VALUE / 10) {
                break;
            }
        }
        pasos.add("RESULTADO FINAL: " + Arrays.toString(datos));
    }
    // Return the digit position name
    private String nombrePosicion(long posicion) {
        if (posicion == 1) {
            return "UNIDADES";
        } else if (posicion == 10) {
            return "DECENAS";
        } else if (posicion == 100) {
            return "CENTENAS";
        } else {
            return "POSICIÓN " + posicion;
        }
    }
    // Return sorting steps
    public List<String> getPasos() {
        return pasos;
    }
}