package cl.examen.examenfranciscoborgono.dao;

import cl.examen.examenfranciscoborgono.model.Planta;

import java.io.IOException;
import java.util.List;

public interface PlantaDAO {
    List<Planta> obtenerTodos()throws IOException;
    void insertar(Planta planta) throws IOException;
    void actualizar(Planta planta) throws IOException;
    void eliminar(String codigo) throws IOException;

}
