/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bd;

import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author User M4
 */
public class Conexion {
    private Connection con;
    public Statement sen;
    public ResultSet rs;
    
    public Conexion(String server, String bd, String user, String pass) throws SQLException {
        if (con == null || con.isClosed()) {
            MysqlDataSource mysql = new MysqlDataSource();
            mysql.setServerName(server);
            mysql.setDatabaseName(bd);
            mysql.setUser(user);
            mysql.setPassword(pass);
            con = mysql.getConnection();
        }
    }
    // Método para obtener la conexión actual
    public Connection getConnection() {
        return con;
    }
    
    //Esto es metodo para cerrar la conexion de forma segura al terminar de usar la clase
    public void cerrarConexion() throws SQLException {
        if (con != null && !con.isClosed()) {
            con.close();
        }
    }
    
    /**
    @param sql - Puede ser un Delete, Update o Insert 
     * @throws java.sql.SQLException 
    */
    public void ejecutar(String sql) throws SQLException{
        sen = con.createStatement();
        sen.executeUpdate(sql);
        sen.close();
    }
    
    
    /**
    
    @param select consulta select
    @return un opbjeto del Tipo ResultSet
    @throws SQLException 
    */
    public ResultSet ejecutarSelect(String select) throws SQLException{
        sen = con.createStatement();
        rs = sen.executeQuery(select);
        return rs;
    }
}
