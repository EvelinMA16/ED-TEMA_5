package com.evelinsystem.ordenamiento.clases;

public class shellsort {

    // Performs the Shell Sort algorithm
    public String ordenar(int[] array) {

        StringBuilder resultado = new StringBuilder();
        // Create a copy of the original numbers
        int[] datos = array.clone();
        // Show the original data
        resultado.append("DATOS ORIGINALES\n");
        resultado.append(fila(datos));
        resultado.append("\n\n");
        // Calculate the first gap
        int gap = datos.length / 2;
        // Continue until the gap becomes zero
        while (gap > 0) {
            resultado.append("GAP = ").append(gap).append("\n");
            // Show the groups created by the current gap
            resultado.append("COLUMNAS:\n");
            resultado.append(mostrarColumnas(datos, gap));
            resultado.append("\n");
            // Perform insertion sort using the current gap
            for (int i = gap; i < datos.length; i++) {
                int temp = datos[i];
                int j = i;
                // Move larger elements to the right
                while (j >= gap && datos[j - gap] > temp) {

                    datos[j] = datos[j - gap];

                    j -= gap;
                }
                // Insert the value in its correct position
                datos[j] = temp;
            }
            // Show the result of the current gap
            resultado.append("RESULTADO DEL GAP ")
                    .append(gap).append(":\n");
            resultado.append(fila(datos));
            resultado.append("\n\n");
            // Reduce the gap
            gap = gap / 2;
        }
        // Show the final result
        resultado.append("RESULTADO FINAL\n");
        resultado.append(fila(datos));
        return resultado.toString();
    }
    // Creates an aligned row with the array values
    private String fila(int[] array) {
        StringBuilder texto = new StringBuilder();
        for (int numero : array) {
            texto.append(String.format("%-6d", numero));
        }

        return texto.toString();
    }
    // Shows the elements grouped according to the current gap
    private String mostrarColumnas(int[] array, int gap) {
        StringBuilder texto = new StringBuilder();
        for (int inicio = 0; inicio < gap; inicio++) {
            for (int posicion = inicio;
                 posicion < array.length;
                 posicion += gap) {
                texto.append(String.format("%-6d", array[posicion]));
            }
            texto.append("\n");
        }
        return texto.toString();
    }
}