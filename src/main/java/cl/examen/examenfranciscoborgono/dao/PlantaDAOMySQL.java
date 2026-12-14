package cl.examen.examenfranciscoborgono.dao;

import cl.examen.examenfranciscoborgono.database.ConexionDB;
import cl.examen.examenfranciscoborgono.model.Arbusto;
import cl.examen.examenfranciscoborgono.model.Flor;
import cl.examen.examenfranciscoborgono.model.Planta;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlantaDAOMySQL implements PlantaDAO {
    private static final String SELECT_TODOS = "SELECT id, tipo, nombre, stock, de_temporada, color, necesita_transporte,ubicacion, peso FROM planta ORDER BY id";
    private static final String BORRAR = "DELETE FROM planta WHERE id = ?";
    private static final String INSERTAR = "INSERT INTO planta (tipo, nombre, stock, de_temporada,color, necesita_transporte,ubicacion, peso) VALUES (?,?,?,?,?,?,?,?)";
    private static final String ACTUALIZAR ="UPDATE planta SET tipo =?, nombre=?, stock =?, de_temporada=?, color=?, necesita_transporte=?,ubicacion=?, peso=? WHERE id =?";

    private Planta aPlanta(ResultSet fila) throws SQLException{
        String registro = fila.getString("tipo");
        if(registro.equals("Flor")){
            return new Flor(
                    fila.getString("id"),
                    fila.getString("nombre"),
                    fila.getInt("stock"),
                    fila.getBoolean("de_temporada"),
                    fila.getString("color")
            );
        }
        if(registro.equals("Arbusto")){
            Arbusto arbusto = new Arbusto(
                    fila.getString("id"),
                    fila.getString("nombre"),
                    fila.getInt("stock"),
                    fila.getString("ubicacion"),
                    fila.getInt("peso")
            );
            if (fila.getBoolean("necesita_transporte")){
                arbusto.activarTransporte();
            }
            return arbusto;
        }
        throw new IllegalArgumentException("Tipo de Planta desconocido.");
    }



    private void asignarParametros(PreparedStatement sentencia, Planta planta) throws SQLException{
        sentencia.setString(1,planta.getTipo());
        sentencia.setString(2,planta.getNombre());
        sentencia.setInt(3,planta.getStock());
        if(planta instanceof Flor flor){
            sentencia.setBoolean(4,flor.isDeTemporada());
            sentencia.setString(5,flor.getColor());
            sentencia.setBoolean(6,false);
            sentencia.setNull(7,Types.VARCHAR);
            sentencia.setNull(8,Types.DOUBLE);
        }else if (planta instanceof Arbusto arbusto){
            sentencia.setBoolean(4,false);
            sentencia.setNull(5,Types.VARCHAR);
            sentencia.setBoolean(6,arbusto.requiereTransporte());
            sentencia.setString(7,arbusto.getUbicacion());
            sentencia.setDouble(8,arbusto.getPeso());
        } else {
            throw new IllegalArgumentException("tipo de planta desconocido");
        }
    }

    @Override
    public List<Planta> obtenerTodos() throws IOException {
        List<Planta> plantas = new ArrayList<>();
        try(
                Connection connection = ConexionDB.abrir();
                PreparedStatement sentencia = connection.prepareStatement(SELECT_TODOS);
                ResultSet filas = sentencia.executeQuery()){
            while (filas.next()){
                plantas.add(aPlanta(filas));
            }
        } catch (SQLException e) {
            throw new IOException("Error no se puede leer de la base de datos "+ e.getMessage());
        }
        return plantas;

    }

    @Override
    public void insertar(Planta planta) throws IOException {
        try(Connection connection = ConexionDB.abrir();
            PreparedStatement sentencia = connection.prepareStatement(INSERTAR, Statement.RETURN_GENERATED_KEYS)){
            asignarParametros(sentencia, planta);
            sentencia.executeUpdate();
            try(ResultSet claves = sentencia.getGeneratedKeys()){
                if(claves.next()){
                    planta.setCodigo(claves.getString(1));
                }
            }
        }catch (SQLException e){
            throw new IOException("No se pudo insertrar la planta." + e.getMessage());
        }
    }

    @Override
    public void actualizar(Planta planta) throws IOException {
        try (Connection connection = ConexionDB.abrir();
        PreparedStatement sentencia = connection.prepareStatement(ACTUALIZAR)){
            asignarParametros(sentencia,planta);
            sentencia.setString(9,planta.getCodigo());
            if(sentencia.executeUpdate() == 0){
                throw new IOException("No existe una planta con el id: "+ planta.getCodigo());
            }
        } catch (SQLException e) {
            throw new IOException("No se pudo guradar cambios: "+ e.getMessage());
        }



    }

    @Override
    public void eliminar(String codigo) throws IOException {
        try(Connection connection = ConexionDB.abrir();
            PreparedStatement sentencia = connection.prepareStatement(BORRAR) ){

            sentencia.setString(1,codigo);
            sentencia.executeUpdate();
        } catch (SQLException e){
            throw new IOException("no se pudo eliminar la planta: "+codigo+" Por: "+e.getMessage());
        }

    }
}
