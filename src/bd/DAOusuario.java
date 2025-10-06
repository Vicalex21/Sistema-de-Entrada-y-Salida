package bd;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DAOusuario {

    private Conexion oConexion;

    public DAOusuario() throws SQLException {
        oConexion = new Conexion(
                "localhost",
                "sistema_asistencia",
                "root",
                "" // password
        );
    }

    // --- LOGIN ---
    public boolean validarLogin(String correo, String password) {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND password = ?";
        try (Connection con = oConexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Error al validar login: " + e.getMessage());
            return false;
        }
    }

    // --- OBTENER USUARIO ---
    public usuario obtenerUsuarioPorCredenciales(String correo, String contraseña) {
        try (Connection con = oConexion.getConnection()) {
            return obtenerUsuarioPorCredenciales(con, correo, contraseña);
        } catch (SQLException e) {
            System.out.println("Error al obtener usuario: " + e.getMessage());
            return null;
        }
    }

    public usuario obtenerUsuarioPorCredenciales(Connection con, String correo, String contraseña) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND password = ? AND usuario_activo = 1";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, contraseña);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario u = new usuario();
                    u.setId_usuario(rs.getInt("id_usuario"));
                    u.setNombre(rs.getString("nombre"));
                    u.setApellido(rs.getString("apellido"));
                    u.setEmail(rs.getString("email"));
                    u.setAdmin(rs.getBoolean("admin"));
                    u.setActivo(rs.getBoolean("usuario_activo"));
                    return u;
                }
            }
        }
        return null;
    }

    // --- REGISTRAR USUARIO ---
    public void RegistrarU(usuario oUsuario) throws SQLException {
        try (Connection con = oConexion.getConnection()) {
            RegistrarU(con, oUsuario);
        }
    }

    public void RegistrarU(Connection con, usuario oUsuario) throws SQLException {
        String sql = "INSERT INTO usuarios (nombre,apellido,email,password,admin,usuario_activo) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, oUsuario.getNombre());
            ps.setString(2, oUsuario.getApellido());
            ps.setString(3, oUsuario.getEmail());
            ps.setString(4, oUsuario.getPass());
            ps.setBoolean(5, oUsuario.isAdmin());
            ps.setBoolean(6, oUsuario.isActivo());
            ps.executeUpdate();
        }
    }

    // --- BORRAR USUARIO ---
    public void BorrarU(usuario oUsuario) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        try (Connection con = oConexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, oUsuario.getId_usuario());
            ps.executeUpdate();
        }
    }

    // --- ACTUALIZAR USUARIO ---
    public void ActualizarU(usuario oUsuario, int filtro) throws SQLException {
        String sql = "UPDATE usuarios SET id_usuario=?, nombre=?, apellido=?, email=?, password=?, admin=?, usuario_activo=? WHERE id_usuario=?";
        try (Connection con = oConexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, oUsuario.getId_usuario());
            ps.setString(2, oUsuario.getNombre());
            ps.setString(3, oUsuario.getApellido());
            ps.setString(4, oUsuario.getEmail());
            ps.setString(5, oUsuario.getPass());
            ps.setBoolean(6, oUsuario.isAdmin());
            ps.setBoolean(7, oUsuario.isActivo());
            ps.setInt(8, filtro);
            ps.executeUpdate();
        }
    }

    // --- LISTADO DE USUARIOS ---
    public List<usuario> ListadoUsuarios() throws SQLException {
        ArrayList<usuario> ListaUsuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try (Connection con = oConexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                usuario oUsuario = new usuario();
                oUsuario.setId_usuario(rs.getInt("id_usuario"));
                oUsuario.setNombre(rs.getString("nombre"));
                oUsuario.setApellido(rs.getString("apellido"));
                oUsuario.setEmail(rs.getString("email"));
                oUsuario.setPass(rs.getString("password"));
                oUsuario.setAdmin(rs.getBoolean("admin"));
                oUsuario.setActivo(rs.getBoolean("usuario_activo"));
                ListaUsuarios.add(oUsuario);
            }
        }
        return ListaUsuarios;
    }

    // --- EXPONER CONEXIÓN PARA TESTS ---
    public Conexion getConexion() {
        return oConexion;
    }
    
    //Validacion de Correo
    public boolean existeEmail(String email) throws SQLException {
    Connection con = oConexion.getConnection();
    String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setString(1, email);
    ResultSet rs = ps.executeQuery();
    if (rs.next()) {
        return rs.getInt(1) > 0;
    }
    return false;
}
    
    //Validacion Usuario id
    public boolean existeId(int id) throws SQLException {
    Connection con = oConexion.getConnection();
    String sql = "SELECT COUNT(*) FROM usuarios WHERE id_usuario = ?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, id);
    ResultSet rs = ps.executeQuery();
    if (rs.next()) {
        return rs.getInt(1) > 0;
    }
    return false;
}
}
