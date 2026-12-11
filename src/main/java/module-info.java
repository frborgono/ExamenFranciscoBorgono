module cl.examen.examenfranciscoborgono {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.examen.examenfranciscoborgono to javafx.fxml;
    exports cl.examen.examenfranciscoborgono;
}