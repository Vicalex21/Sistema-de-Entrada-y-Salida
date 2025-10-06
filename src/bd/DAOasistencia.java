package bd;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Sesion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import model.Asistencia;

/**
 * DAOasistencia
 * Se encarga de manejar los registros de asistencia de los usuarios.
 * Incluye registrar entradas/salidas, verificar si ya se registró hoy
 * y obtener reportes de inasistencias.
 */
public class DAOasistencia {
    private Conexion oConexion;

    /**
     * Constructor: crea la conexión con la base de datos.
     */
    public DAOasistencia() throws SQLException {
        oConexion = new Conexion(
                "localhost",
                "sistema_asistencia",
                "root",
                "" // password
        );
    }

    /**
     * Registra la asistencia del usuario actual en la tabla `registros_asistencia`.
     * 
     * @param tipoRegistro "entrada" o "salida"
     */
    public void registrarAsistencia(String tipoRegistro) {
        String sql = "INSERT INTO registros_asistencia (usuario_id, tipo_registro, fecha_hora) VALUES (?, ?, CURRENT_TIMESTAMP)";
        Connection con = oConexion.getConnection();
        PreparedStatement ps = null;
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Sesion.usuarioActual.getId_usuario());
            ps.setString(2, tipoRegistro);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro de " + tipoRegistro + " exitoso");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar asistencia: " + e.getMessage());
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar PreparedStatement: " + ex.getMessage());
            }
        }
    }

    /**
     * Verifica si el usuario ya registró un tipo de asistencia hoy.
     *
     * @param tipoRegistro "entrada" o "salida"
     * @return true si ya existe un registro hoy
     */
    public boolean yaRegistradoHoy(String tipoRegistro) {
        String sql = "SELECT COUNT(*) FROM registros_asistencia " +
                     "WHERE usuario_id = ? AND tipo_registro = ? " +
                     "AND DATE(fecha_hora) = CURDATE()";
        Connection con = oConexion.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Sesion.usuarioActual.getId_usuario());
            ps.setString(2, tipoRegistro);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al verificar asistencia: " + e.getMessage());
            throw new RuntimeException("Error al verificar asistencia", e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar recursos: " + ex.getMessage());
            }
        }
        return false;
    }

    /**
     * Obtiene un reporte de inasistencias desde la vista/reporte `reporte_inasistencias`.
     *
     * @return lista de filas (cada fila es un Object[])
     */
    
    //Tabla Inasistencia
   
    public List<Asistencia> ListadoInasistencias() throws SQLException {
        List<Asistencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM reporte_inasistencias";

        try (Connection con = oConexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Asistencia ina = new Asistencia();
                ina.setId_Us(rs.getInt("id_usuario"));
                ina.setNombre(rs.getString("nombre"));
                ina.setApellido(rs.getString("apellido"));
                ina.setFecha(rs.getDate("fecha"));
                lista.add(ina);
            }
        }
        return lista;
    }
    
    
    //Tabla Atrasos
    
    public List<Asistencia> ListadoAtrasos() throws SQLException {
        List<Asistencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM reporte_atrasos";

        try (Connection con = oConexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Asistencia atraso = new Asistencia();
                atraso.setId_Us(rs.getInt("id_usuario"));
                atraso.setNombre(rs.getString("nombre"));
                atraso.setApellido(rs.getString("apellido"));
                atraso.setFecha(rs.getDate("fecha"));
                atraso.setFecha_hora(rs.getTimestamp("fecha_hora"));
                lista.add(atraso);
            }
        }
        return lista;
    }
    
    //Tabla Salidas Tempranas
    
    public List<Asistencia> ListadoSalidas() throws SQLException {
        List<Asistencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM reporte_salidas_anticipadas";

        try (Connection con = oConexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Asistencia salida = new Asistencia();
                salida.setId_Us(rs.getInt("id_usuario"));
                salida.setNombre(rs.getString("nombre"));
                salida.setApellido(rs.getString("apellido"));
                salida.setFecha(rs.getDate("fecha"));
                salida.setFecha_hora(rs.getTimestamp("fecha_hora"));
                lista.add(salida);
            }
        }
        return lista;
    }
    
}
