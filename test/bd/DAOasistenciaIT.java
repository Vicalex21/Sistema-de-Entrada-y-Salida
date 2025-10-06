package bd;

import java.util.List;
import model.Asistencia;
import model.Sesion;
import model.usuario;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas de integración para DAOasistencia.
 * 
 * Se validan los siguientes aspectos:
 *  - Que se pueda registrar asistencia (entrada/salida).
 *  - Que el método yaRegistradoHoy funcione.
 *  - Que los reportes (inasistencias, atrasos, salidas) devuelvan listas válidas.
 */
public class DAOasistenciaIT {

    /**
     * Antes de cada test se debe simular un usuario en sesión.
     */
    private void setUsuarioSesion() {
        usuario u = new usuario();
        u.setId_usuario(1); // ⚠️ Usa un ID válido existente en tu BD
        Sesion.usuarioActual = u;
    }

    @Test
    public void testRegistrarAsistenciaEntrada() throws Exception {
        setUsuarioSesion();
        DAOasistencia dao = new DAOasistencia();

        dao.registrarAsistencia("entrada");
        boolean registrado = dao.yaRegistradoHoy("entrada");

        assertTrue("El usuario debería estar registrado como entrada hoy", registrado);
    }

    @Test
    public void testRegistrarAsistenciaSalida() throws Exception {
        setUsuarioSesion();
        DAOasistencia dao = new DAOasistencia();

        dao.registrarAsistencia("salida");
        boolean registrado = dao.yaRegistradoHoy("salida");

        assertTrue("El usuario debería estar registrado como salida hoy", registrado);
    }

    @Test
    public void testListadoInasistencias() throws Exception {
        setUsuarioSesion();
        DAOasistencia dao = new DAOasistencia();

        List<Asistencia> lista = dao.ListadoInasistencias();

        assertNotNull("La lista de inasistencias no debe ser null", lista);
        assertTrue("La lista debe ser una instancia de List", lista instanceof List);
    }

    @Test
    public void testListadoAtrasos() throws Exception {
        setUsuarioSesion();
        DAOasistencia dao = new DAOasistencia();

        List<Asistencia> lista = dao.ListadoAtrasos();

        assertNotNull("La lista de atrasos no debe ser null", lista);
        assertTrue("La lista debe ser una instancia de List", lista instanceof List);
    }

    @Test
    public void testListadoSalidas() throws Exception {
        setUsuarioSesion();
        DAOasistencia dao = new DAOasistencia();

        List<Asistencia> lista = dao.ListadoSalidas();

        assertNotNull("La lista de salidas anticipadas no debe ser null", lista);
        assertTrue("La lista debe ser una instancia de List", lista instanceof List);
    }
}
