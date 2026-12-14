package cl.examen.examenfranciscoborgono.controller;

import cl.examen.examenfranciscoborgono.model.Arbusto;
import cl.examen.examenfranciscoborgono.model.Flor;
import cl.examen.examenfranciscoborgono.model.Planta;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DetalleController {
    @FXML private Label lblNombre;
    @FXML private Label lblDatos;

    public void mostrar(Planta planta) {
        lblNombre.setText(planta.getNombre());
        String datos = "Codigo: " + planta.getCodigo()
                + "\nTipo: " + planta.getTipo()
                + "\nStock: " + planta.getStock()
                + "\nPrecio: $" + Math.round(planta.calcularCosto());
        if (planta instanceof Flor flor) {
            datos += "\nColor: " + flor.getColor()
                    + "\nDe temporada: " + siNo(flor.isDeTemporada());
        } else if (planta instanceof Arbusto arbusto) {
            datos += "\nUbicacion: " + arbusto.getUbicacion()
                    + "\nPeso: " + arbusto.getPeso() + " kg"
                    + "\nNecesita transporte: " + siNo(arbusto.requiereTransporte());
        }
        lblDatos.setText(datos);
    }

    private String siNo(boolean valor) {
        return valor ? "Si" : "No";
    }

    @FXML
    private void cerrar() {
        ((Stage) lblNombre.getScene().getWindow()).close();
    }
}
