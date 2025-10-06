package app;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.sql.SQLException;
import model.Sesion;

public class loginIT {

    @Before
    public void limpiarSesion() {
        // Reinicia la sesión antes de cada test
        Sesion.usuarioActual = null;
    }

    @Test
    public void testAutenticarUsuario_credencialesValidas() throws SQLException {
        login log = new login();
        String correo = "Correo2@hotmail.com";
        String clave = "MNB";

        boolean resultado = log.autenticarUsuario(correo, clave);

        assertTrue("Las credenciales deberían ser válidas", resultado);
        assertNotNull("Sesion.usuarioActual no debería ser null", Sesion.usuarioActual);
        assertEquals("El correo del usuario debe coincidir", correo, Sesion.usuarioActual.getEmail());
    }

    @Test
    public void testAutenticarUsuario_credencialesInvalidas() throws SQLException {
        login log = new login();
        String correo = "correo_invalido@test.com";
        String clave = "123";

        boolean resultado = log.autenticarUsuario(correo, clave);

        assertFalse("Las credenciales son inválidas, debería retornar false", resultado);
        assertNull("Sesion.usuarioActual debería ser null", Sesion.usuarioActual);
    }

    @Test
    public void testAutenticarUsuario_usuarioDesactivado() throws SQLException {
        login log = new login();
        String correo = "usuario_desactivado@test.com";
        String clave = "clave1w23";

        boolean resultado = log.autenticarUsuario(correo, clave);

        assertFalse("El usuario está desactivado, debería retornar false", resultado);
        assertNull("Sesion.usuarioActual debería ser null", Sesion.usuarioActual);
    }
}
