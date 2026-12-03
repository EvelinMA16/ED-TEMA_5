package com.evelinsystem.ordenamiento.controller;

import com.evelinsystem.ordenamiento.clases.burbuja;
import com.evelinsystem.ordenamiento.clases.quicksort;
import com.evelinsystem.ordenamiento.clases.radix;
import com.evelinsystem.ordenamiento.clases.shellsort;
import com.evelinsystem.ordenamiento.clases.intercalacion;
import com.evelinsystem.ordenamiento.clases.mezcladirecta;
import com.evelinsystem.ordenamiento.clases.mezclanatural;

import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class BurbujaController {

    @FXML private TextField txtDatos;
    @FXML private ComboBox<String> cmbRango;

    @FXML private TextArea txtNumerosAgregados;
    @FXML private TextArea txtProcedimiento;
    @FXML private TextArea txtResultado;

    @FXML private Label lblTiempo;
    @FXML private Label lblMensaje;
    @FXML private Label lblCantidad;

    private List<Integer> numeros = new ArrayList<>();
    private String tipoIngreso = "";
    private boolean ejecutando = false;

    // Initialize the interface
    @FXML
    public void initialize() {

        cmbRango.setItems(FXCollections.observableArrayList(
                "1 - 10",
                "1 - 20",
                "1 - 50",
                "1 - 100"
        ));

        txtNumerosAgregados.setEditable(false);
        txtProcedimiento.setEditable(false);
        txtResultado.setEditable(false);

        lblTiempo.setText("0.000 ms");
        lblMensaje.setText("Esperando selección de método...");
        lblCantidad.setText("0");
    }

    // Add numbers manually
    @FXML
    private void agregarManual() {

        if (ejecutando) return;

        String entrada = txtDatos.getText().trim();

        if (entrada.isEmpty()) {
            mostrarAlerta("Ingrese solamente números enteros.");
            return;
        }

        if (tipoIngreso.equals("rango")) {
            mostrarAlerta("Presione Limpiar para cambiar el tipo de ingreso.");
            return;
        }

        String[] valores = entrada.split("[,\\s]+");

        if (numeros.size() + valores.length > 10) {
            mostrarAlerta("Solo puede ingresar un máximo de 10 números manualmente.");
            return;
        }

        List<Integer> nuevosNumeros = new ArrayList<>();

        try {

            for (String valor : valores) {
                nuevosNumeros.add(Integer.parseInt(valor));
            }

            numeros.addAll(nuevosNumeros);
            tipoIngreso = "manual";
            txtDatos.clear();
            actualizarNumeros();
        } catch (NumberFormatException e) {
            mostrarAlerta("Ingrese solamente números enteros.");
        }
    }

    // Generate numbers using a selected range
    @FXML
    private void agregarRango() {
        if (ejecutando) return;
        if (tipoIngreso.equals("manual")) {
            mostrarAlerta("Presione Limpiar para cambiar el tipo de ingreso.");
            return;
        }
        String seleccion = cmbRango.getValue();
        if (seleccion == null) {
            mostrarAlerta("Seleccione un rango.");
            return;
        }
        int limite = Integer.parseInt(
                seleccion.substring(seleccion.indexOf("-") + 1).trim()
        );
        numeros.clear();
        Random random = new Random();
        for (int i = 0; i < limite; i++) {
            numeros.add(random.nextInt(limite) + 1);
        }
        tipoIngreso = "rango";
        actualizarNumeros();
    }
    // Update the displayed numbers
    private void actualizarNumeros() {
        txtNumerosAgregados.setText(numeros.toString());
        lblCantidad.setText(String.valueOf(numeros.size()));
        txtProcedimiento.clear();
        txtResultado.clear();
        lblTiempo.setText("0.000 ms");
        lblMensaje.setText("Datos agregados correctamente.");
    }

    // Convert the list into an integer array
    private int[] convertirArreglo() {
        int[] datos = new int[numeros.size()];
        for (int i = 0; i < numeros.size(); i++) {
            datos[i] = numeros.get(i);
        }
        return datos;
    }
    // Validate the input data
    private boolean validarDatos() {
        if (numeros.isEmpty()) {
            mostrarAlerta("Primero debe ingresar los números.");
            return false;
        }
        if (ejecutando) {
            return false;
        }
        return true;
    }
    // Execute the selected sorting method
    private void ejecutarMetodo(
            String nombre,
            String tipoMetodo,
            Ordenador ordenador) {
        if (!validarDatos()) {
            return;
        }
        // Show the starting message in a popup window
        String mensaje;
        if (tipoMetodo.equals("interno")) {
            mensaje = "Iniciando método interno...";
        } else {
            mensaje = "Iniciando método externo...";
        }
        Alert alertaInicio = new Alert(Alert.AlertType.NONE);
        alertaInicio.setTitle("Método de ordenamiento");
        alertaInicio.setHeaderText("Proceso iniciado");
        alertaInicio.setContentText(mensaje);

        alertaInicio.getButtonTypes().setAll(ButtonType.OK);
        alertaInicio.showAndWait();
        int[] datos = convertirArreglo();
        ejecutando = true;
        lblMensaje.setText(mensaje);
        lblTiempo.setText("Procesando...");
        txtProcedimiento.clear();
        txtResultado.clear();
        long[] tiempos = new long[2];
        Task<String> tarea = new Task<>() {
            @Override
            protected String call() {
                tiempos[0] = System.nanoTime();
                String procedimiento = ordenador.ordenar(datos);
                tiempos[1] = System.nanoTime();
                return procedimiento;
            }
        };
        // Display the sorting results
        tarea.setOnSucceeded(event -> {
            double tiempo =
                    (tiempos[1] - tiempos[0]) / 1_000_000.0;
            txtProcedimiento.setText(tarea.getValue());
            txtResultado.setText(Arrays.toString(datos));
            lblTiempo.setText(
                    String.format("%.4f ms", tiempo)
            );
            lblCantidad.setText(String.valueOf(datos.length));
            lblMensaje.setText("Método terminado correctamente.");
            ejecutando = false;
        });
        // Handle execution errors
        tarea.setOnFailed(event -> {
            ejecutando = false;
            lblMensaje.setText("Error al ejecutar el método.");
            Throwable error = tarea.getException();
            mostrarAlerta(
                    error == null
                            ? "Ocurrió un error al ordenar los datos."
                            : "Error: " + error.getMessage()
            );
        });
        // Run the task in a background thread
        Thread hilo = new Thread(tarea);
        hilo.setDaemon(true);
        hilo.start();
    }
    // Bubble sort method
    @FXML
    private void ordenarBurbuja() {
        ejecutarMetodo("Burbuja", "interno", datos -> {
            burbuja metodo = new burbuja();
            metodo.ordenar(datos);
            return String.join("\n", metodo.getPasos());
        });
    }

    // QuickSort method
    @FXML
    private void ordenarQuickSort() {
        ejecutarMetodo("QuickSort", "interno", datos -> {
            quicksort metodo = new quicksort();
            metodo.ordenar(datos);
            return String.join("\n", metodo.getPasos());
        });
    }
    // Radix sort method
    @FXML
    private void ordenarRadix() {
        ejecutarMetodo("Radix Sort", "interno", datos -> {
            radix metodo = new radix();
            metodo.ordenar(datos);
            return String.join("\n", metodo.getPasos());
        });
    }
    // Shell sort method
    @FXML
    private void ordenarShell() {
        ejecutarMetodo("Shell Sort", "interno", datos -> {
            shellsort metodo = new shellsort();
            return metodo.ordenar(datos);
        });
    }
    // Intercalation method
    @FXML
    private void ordenarIntercalacion() {
        ejecutarMetodo("Intercalación", "externo", datos -> {
            List<String> pasos = intercalacion.ordenar(datos);
            return String.join("\n\n", pasos);
        });
    }
    // Direct merge method
    @FXML
    private void ordenarMezclaDirecta() {
        ejecutarMetodo("Mezcla Directa", "externo", datos -> {
            List<String> pasos = mezcladirecta.ordenar(datos);
            return String.join("\n\n", pasos);
        });
    }
    // Natural merge method
    @FXML
    private void ordenarMezclaNatural() {
        ejecutarMetodo("Mezcla Natural", "externo", datos -> {
            List<String> pasos = mezclanatural.ordenar(datos);
            return String.join("\n\n", pasos);
        });
    }
    // Clear all input and results
    @FXML
    private void limpiarDatos() {
        if (ejecutando) {
            return;
        }
        numeros.clear();
        tipoIngreso = "";
        txtDatos.clear();
        cmbRango.setValue(null);
        txtNumerosAgregados.clear();
        txtProcedimiento.clear();
        txtResultado.clear();
        lblTiempo.setText("0.000 ms");
        lblCantidad.setText("0");
        lblMensaje.setText("Esperando selección de método...");
    }
    // Display validation messages
    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Validación");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    // Return to the main menu
    @FXML
    private void Onregresar(ActionEvent event) {
        if (ejecutando) {
            return;
        }
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource(
                            "/com/evelinsystem/ordenamiento/menu-view.fxml"
                    )
            );
            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.show();
        } catch (IOException e) {
        }
    }
    // Functional interface for sorting methods
    @FunctionalInterface
    private interface Ordenador {

        String ordenar(int[] datos);
    }
}