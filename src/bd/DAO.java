/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bd;

import java.sql.SQLException;

/**
 *
 * @author User M4
 */

public class DAO {

    private Conexion oConexion;
  
    /*
     constructor de DAO
     Genera la conexion entregando los datos
     */
    public DAO() throws SQLException {
        oConexion = new Conexion(
                "localhost",
                "sistema_asistencia",
                "root",
                ""//pass
        );
    }
}
