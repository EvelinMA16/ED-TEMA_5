module com.evelinsystem.ordenamiento {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.evelinsystem.ordenamiento to javafx.fxml;
    exports com.evelinsystem.ordenamiento;
    exports com.evelinsystem.ordenamiento.controller;
    opens com.evelinsystem.ordenamiento.controller to javafx.fxml;
}