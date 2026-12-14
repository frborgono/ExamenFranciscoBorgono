
package cl.examen.examenfranciscoborgono.controller;

import cl.examen.examenfranciscoborgono.HelloApplication;
import cl.examen.examenfranciscoborgono.dao.PlantaDAO;
import cl.examen.examenfranciscoborgono.dao.PlantaDAOMySQL;
import cl.examen.examenfranciscoborgono.model.Arbusto;
import cl.examen.examenfranciscoborgono.model.Flor;
import cl.examen.examenfranciscoborgono.model.Planta;
import cl.examen.examenfranciscoborgono.repository.PlantaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class RegistroController {

    @FXML
    ComboBox<String> cbxTipo;
    @FXML
    TextField txtNombre;
    @FXML
    TextField txtStock;
    @FXML
    TitledPane tpFlor;
    @FXML
    CheckBox chkTemporada;
    @FXML
    TextField txtColor;
    @FXML
    TitledPane tpArbusto;
    @FXML
    ComboBox<String> cbxUbicacion;
    @FXML
    CheckBox chkTransporte;
    @FXML
    TextField txtKilos;
    @FXML
    TableView<Planta> tblTabla;
    @FXML
    TableColumn<Planta, Integer> clmCodigo;
    @FXML
    TableColumn<Planta, String> clmTipo;
    @FXML
    TableColumn<Planta, String> clmNombre;
    @FXML
    TableColumn<Planta, String> clmStock;
    @FXML
    TableColumn<Planta, String> clmPrecio;
    @FXML
    Button btnRegistrar;
    @FXML
    Button btnDetalle;
    @FXML
    Button btnEliminar;
    @FXML
    Label lblMensaje;


    private static final String TIPO_FLOR = "Flor";
    private static final String TIPO_ARBUSTO = "Arbusto";
    private final ObservableList<Planta> plantas = FXCollections.observableArrayList();
    private final PlantaRepository gestor = HelloApplication.getRepository();
    private final PlantaDAO dao = new PlantaDAOMySQL();

    private void configurarTabla() {
        clmTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        clmStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        clmCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        clmNombre.setCellValueFactory((new PropertyValueFactory<>("nombre")));
        clmPrecio.setCellValueFactory(fila -> new SimpleStringProperty("$" + Math.round(fila.getValue().calcularCosto())));
        tblTabla.setItems(plantas);
        tblTabla.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            btnDetalle.setDisable(seleccionado == null);
            btnEliminar.setDisable(seleccionado == null);
        });
    }

    private void mostarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }

    private void actualizarCamposPorTipo() {
        tpFlor.setDisable(!TIPO_FLOR.equals(cbxTipo.getValue()));
        tpArbusto.setDisable((!TIPO_ARBUSTO.equals(cbxTipo.getValue())));
    }

    @FXML
    public void initialize() {
        cbxTipo.getItems().addAll(TIPO_FLOR, TIPO_ARBUSTO);
        cbxUbicacion.getItems().addAll("Interior", "Exterior", "Invernadero");
        cbxTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
        actualizarCamposPorTipo();
        configurarTabla();
        plantas.setAll(gestor.getPlanta());


    }

    @FXML
    public void registrar() {
        try {
            Planta planta = crearPlanta();
            gestor.registrar(planta);
            plantas.add(planta);
            limpiarFormulario();
            mostarMensaje("Planta registrada: " + planta.getNombre());
        } catch (IOException e) {
            mostarMensaje("No se pudo registrar: " + e.getMessage());
        }
    }

    private Planta crearPlanta() {
        String tipo = cbxTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Seleccione un tipo");
        }
        String codigo = "0";
        String nombre = txtNombre.getText().trim();
        int stock = Integer.parseInt(txtStock.getText().trim());

        if (tipo.equals(TIPO_FLOR)) {
            return new Flor(codigo, nombre, stock, chkTemporada.isSelected(), txtColor.getText().trim());
        }
        double peso = Double.parseDouble(txtKilos.getText().trim());
        Arbusto arbusto = new Arbusto(codigo, nombre, stock, cbxUbicacion.getValue(), peso);
        if (chkTransporte.isSelected()) {
            arbusto.activarTransporte();
        }
        return arbusto;

    }
    @FXML
    public void verDetalle() {
        Planta seleccionada = tblTabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("vista-detalle.fxml"));
            Stage ventana = new Stage();
            ventana.setScene(new Scene(loader.load()));
            DetalleController detalle = loader.getController();
            detalle.mostrar(seleccionada);
            ventana.setTitle("Detalle de la planta");
            ventana.show();
        } catch (IOException e) {
            mostarMensaje("no se pudo abrir el detalle: " + e.getMessage());
        }
    }
    @FXML
    public void eliminar(){
        Planta seleccionada = tblTabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null){
            mostarMensaje("Debe seleccionar una planta de la lista.");
            return;
        }
        try {
            gestor.eliminar(seleccionada);
            plantas.remove(seleccionada);
            mostarMensaje("Planta eliminada.");
        } catch (IOException e){
            mostarMensaje("Error al eliminar la planta seleccionada: "+e.getMessage());

        }
    }

    private void limpiarFormulario(){
        cbxTipo.setValue(null);
        cbxUbicacion.setValue(null);
        txtNombre.clear();
        txtStock.clear();
        txtColor.clear();
        txtKilos.clear();
        chkTemporada.setSelected(false);
        chkTransporte.setSelected(false);
    }

}
