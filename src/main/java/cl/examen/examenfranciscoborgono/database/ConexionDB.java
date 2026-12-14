package cl.examen.examenfranciscoborgono.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/vivero_examen";
    private static final String USUARIO = "root";
    private static final String CLAVE = "root";

    public static Connection abrir() throws SQLException{
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }

}
