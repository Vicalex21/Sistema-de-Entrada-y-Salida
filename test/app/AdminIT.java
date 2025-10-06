package app;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas unitarias e integración ligera para la clase Admin.
 *
 * Propósito:
 * - Verificar que el frame Admin se pueda crear correctamente.
 * - Comprobar que el label muestre el nombre del usuario logueado.
 * - Testear que el método main se ejecute sin lanzar excepciones.
 *
 * Nota:
 * - Se simula un usuario en Sesion para que el frame Admin tenga datos.
 * - No se prueban interacciones gráficas, solo instanciación y texto.
 */
public class AdminIT {

    public AdminIT() {
    }

    @BeforeClass
    public static void setUpClass() {
        // Se ejecuta una vez antes de todos los tests
    }

    @AfterClass
    public static void tearDownClass() {
        // Se ejecuta una vez después de todos los tests
    }

    @Before
    public void setUp() {
        // Se ejecuta antes de cada test
    }

    @After
    public void tearDown() {
        // Se ejecuta después de cada test
        model.Sesion.usuarioActual = null; // Limpiar sesión
    }

    /**
     * Verifica que el frame Admin se cree correctamente y el label
     * muestre el nombre del usuario actual.
     */
    @Test
    public void testCrearAdminFrame() {
        // Simular un usuario logueado
        model.usuario prueba = new model.usuario();
        prueba.setNombre("AdminTest");
        model.Sesion.usuarioActual = prueba;

        // Crear el frame Admin
        Admin admin = new Admin();

        // Verificar que el frame no sea null
        assertNotNull("El frame Admin debería crearse correctamente", admin);

        // Verificar que el label muestre el nombre correcto
        assertEquals("Bienvenido AdminTest", admin.getNombreAdminText());
    }

    /**
     * Test básico para que main se ejecute sin lanzar excepciones.
     */
    @Test
    public void testMain() {
        String[] args = null;
        Admin.main(args);
    }
}
