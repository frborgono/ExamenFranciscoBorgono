package cl.examen.examenfranciscoborgono.repository;

import cl.examen.examenfranciscoborgono.dao.PlantaDAO;
import cl.examen.examenfranciscoborgono.model.GestorPlantas;
import cl.examen.examenfranciscoborgono.model.Planta;

import java.io.IOException;
import java.util.List;

public class PlantaRepository {
    private final PlantaDAO dao;
    private final GestorPlantas gestorPlantas = new GestorPlantas();

    public PlantaRepository (PlantaDAO dao) throws IOException{
        this.dao= dao;
        for(Planta planta: dao.obtenerTodos() ){
            gestorPlantas.registrar(planta);
        }
    }

    public void registrar (Planta planta) throws IOException{
        dao.insertar(planta);
        gestorPlantas.registrar(planta);
    }

    public void eliminar(Planta planta) throws IOException{
        dao.eliminar(planta.getCodigo());
        gestorPlantas.eliminar(planta);
    }


    public List<Planta> getPlanta(){
        return gestorPlantas.getPlantas();
    }

    public List<Planta> buscarPorCodigo (String codigo){
        return gestorPlantas.buscarPorCodigo(codigo);
    }


}
