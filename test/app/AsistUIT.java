package app;

import bd.DAOasistencia;
import model.Sesion;
import model.usuario;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas de integración para la clase AsistU (asistencia de usuarios).
 *
 * Propósito:
 * - Verificar que un usuario pueda registrar su entrada y salida correctamente.
 * - Asegurar que la lógica de DAOasistencia funciona sin depender de la GUI.
 * 
 * Nota:
 * - Se simula un usuario en sesión para evitar NullPointerException.
 * - No se testea la interfaz gráfica, solo la funcionalidad de registro.
 */
public class AsistUIT {

    private DAOasistencia dao;

    /**
     * Antes de cada test, se crea un objeto DAO y se simula un usuario logueado.
     */
    @Before
    public void setUp() throws Exception {
        dao = new DAOasistencia();

        // Simular un usuario en sesión
        usuario u = new usuario();
        u.setId_usuario(1); // ID de prueba válido en tu BD
        u.setNombre("UsuarioTest");
        u.setApellido("Prueba");
        u.setEmail("testAsistencia@correo.com");
        u.setPass("1234");
        u.setActivo(true);
        u.setAdmin(false);

        Sesion.usuarioActual = u;
    }

    /**
     * Después de cada test, limpiar la sesión para no afectar otros tests.
     */
    @After
    public void tearDown() {
        Sesion.usuarioActual = null;
    }

    /**
     * Verifica que la entrada del usuario se registre correctamente en la BD.
     */
    @Test
    public void testMarcarEntrada() throws Exception {
        dao.registrarAsistencia("entrada");
        boolean yaMarcado = dao.yaRegistradoHoy("entrada");
        assertTrue("La entrada debería registrarse en la BD.", yaMarcado);
    }

    /**
     * Verifica que la salida del usuario se registre correctamente en la BD.
     */
    @Test
    public void testMarcarSalida() throws Exception {
        dao.registrarAsistencia("salida");
        boolean yaMarcado = dao.yaRegistradoHoy("salida");
        assertTrue("La salida debería registrarse en la BD.", yaMarcado);
    }
}
