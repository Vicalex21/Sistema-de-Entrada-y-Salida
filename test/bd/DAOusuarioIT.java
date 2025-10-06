package bd;

import model.usuario;
import org.junit.Test;
import static org.junit.Assert.*;
import java.sql.Connection;

/**
 * Pruebas de integración para la clase DAOusuario.
 * 
 * Este test verifica que un usuario puede:
 *  - Registrarse correctamente en la BD.
 *  - Recuperarse por sus credenciales.
 *  - Y al final no dejar datos persistidos (gracias al rollback).
 */
public class DAOusuarioIT {

    @Test
    public void testRegistrarYObtenerUsuario() throws Exception {
        DAOusuario dao = new DAOusuario();
        Connection con = dao.getConexion().getConnection();

        // Deshabilitamos auto-commit para poder revertir (rollback) al final
        con.setAutoCommit(false);

        try {
            // 🔹 Crear usuario de prueba
            usuario u = new usuario();
            u.setNombre("TestNombre");
            u.setApellido("TestApellido");

            // ⚠️ ESTA ES LA LÍNEA CRÍTICA:
            // Si el test vuelve a fallar por "Duplicate entry en email",
            // aquí debes cambiar el correo a uno nuevo o dinámico.
            // Ejemplo fijo:
            // u.setEmail("test2@correo.com");
            // Ejemplo dinámico (nunca choca):
            u.setEmail("test" + System.currentTimeMillis() + "@correo.com");

            u.setPass("1234");
            u.setAdmin(false);
            u.setActivo(true);

            // 🔹 Registrar en la BD usando la conexión transaccional
            dao.RegistrarU(con, u);

            // 🔹 Verificar que lo podemos recuperar
            usuario buscado = dao.obtenerUsuarioPorCredenciales(con, u.getEmail(), "1234");

            assertNotNull("El usuario debe existir en la BD", buscado);
            assertEquals("TestNombre", buscado.getNombre());
            assertEquals("TestApellido", buscado.getApellido());

            // 🔹 Deshacer los cambios (el usuario NO queda guardado en la BD)
            con.rollback();

        } finally {
            // 🔹 Volvemos al modo normal
            con.setAutoCommit(true);
            con.close();
        }
    }
}
