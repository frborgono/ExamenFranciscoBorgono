module cl.examen.examenfranciscoborgono {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.examen.examenfranciscoborgono to javafx.fxml;
    exports cl.examen.examenfranciscoborgono;
    exports cl.examen.examenfranciscoborgono.controller;
    opens cl.examen.examenfranciscoborgono.controller to javafx.fxml;
    opens cl.examen.examenfranciscoborgono.model to javafx.base;
}