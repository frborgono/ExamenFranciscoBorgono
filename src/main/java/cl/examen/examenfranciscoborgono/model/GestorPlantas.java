package cl.examen.examenfranciscoborgono.model;

import java.util.ArrayList;
import java.util.List;

public class GestorPlantas {
    private final List<Planta> plantas = new ArrayList<>();

    public void registrar(Planta planta){
        plantas.add(planta);

    }

    public List<Planta> buscarPorCodigo(String codigo) {
        List <Planta> resultados = new ArrayList<>();

        for (Planta p : plantas){
            if(p.getCodigo().contains(codigo)){
                resultados.add(p);
            }
        }
        return resultados;
    }

    public List<Planta> getPlantas() {
        return plantas;
    }

    public void eliminar(Planta planta){
        plantas.remove(planta);
    }
}
