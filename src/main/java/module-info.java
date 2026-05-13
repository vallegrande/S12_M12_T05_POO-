module vallegrande.edu.pe.avancedeproyecto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    // Abrimos y exportamos las carpetas que SÍ tienen contenido
    opens vallegrande.edu.pe.controller to javafx.fxml;
    opens vallegrande.edu.pe.view to javafx.fxml;

    exports vallegrande.edu.pe.controller;
    exports vallegrande.edu.pe.model;
    exports vallegrande.edu.pe.view;
}