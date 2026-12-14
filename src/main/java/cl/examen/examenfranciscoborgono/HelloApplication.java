package cl.examen.examenfranciscoborgono;

import cl.examen.examenfranciscoborgono.dao.PlantaDAOMySQL;
import cl.examen.examenfranciscoborgono.repository.PlantaRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static PlantaRepository repository;
    public static PlantaRepository getRepository(){
        return repository;
    }
    @Override
    public void start(Stage stage) throws IOException {
        repository = new PlantaRepository(new PlantaDAOMySQL());
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("vista-registro.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
