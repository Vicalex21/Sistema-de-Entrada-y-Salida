package model;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Clase de pruebas unitarias para la clase "usuario".
 * 
 * Se prueban los métodos getters y setters de la clase para asegurarse
 * de que los valores se asignen y se obtengan correctamente.
 * 
 * Cada método @Test valida un atributo específico.
 * 
 * Autor: Vicente
 */
public class usuarioIT {

    public usuarioIT() {
    }

    @BeforeClass
    public static void setUpClass() {
        // Método ejecutado una vez antes de todas las pruebas de la clase.
        // Útil para inicializar recursos compartidos.
    }

    @AfterClass
    public static void tearDownClass() {
        // Método ejecutado una vez después de todas las pruebas de la clase.
        // Útil para liberar recursos compartidos.
    }

    @Before
    public void setUp() {
        // Método ejecutado antes de cada prueba.
        // Útil para inicializar variables necesarias.
    }

    @After
    public void tearDown() {
        // Método ejecutado después de cada prueba.
        // Útil para limpiar o reiniciar el estado de las variables.
    }

    @Test
    public void testSetAndGetId_usuario() {
        // Prueba que el setter y getter del ID del usuario funcionen correctamente
        usuario instance = new usuario();
        int valorEsperado = 123;
        instance.setId_usuario(valorEsperado);
        assertEquals("El ID del usuario debería ser igual al valor esperado", valorEsperado, instance.getId_usuario());
    }

    @Test
    public void testSetAndGetNombre() {
        // Prueba el setter y getter del nombre
        usuario instance = new usuario();
        String valorEsperado = "Vicente";
        instance.setNombre(valorEsperado);
        assertEquals("El nombre del usuario debería ser igual al valor esperado", valorEsperado, instance.getNombre());
    }

    @Test
    public void testSetAndGetApellido() {
        // Prueba el setter y getter del apellido
        usuario instance = new usuario();
        String valorEsperado = "Muñoz";
        instance.setApellido(valorEsperado);
        assertEquals("El apellido del usuario debería ser igual al valor esperado", valorEsperado, instance.getApellido());
    }

    @Test
    public void testSetAndGetEmail() {
        // Prueba el setter y getter del email
        usuario instance = new usuario();
        String valorEsperado = "vicente@mail.com";
        instance.setEmail(valorEsperado);
        assertEquals("El email del usuario debería ser igual al valor esperado", valorEsperado, instance.getEmail());
    }

    @Test
    public void testSetAndGetPass() {
        // Prueba el setter y getter de la contraseña
        usuario instance = new usuario();
        String valorEsperado = "12345";
        instance.setPass(valorEsperado);
        assertEquals("La contraseña del usuario debería ser igual al valor esperado", valorEsperado, instance.getPass());
    }

    @Test
    public void testSetAndIsAdmin() {
        // Prueba el setter y getter del atributo admin (boolean)
        usuario instance = new usuario();
        instance.setAdmin(true);
        assertTrue("El usuario debería ser admin", instance.isAdmin());

        instance.setAdmin(false);
        assertFalse("El usuario no debería ser admin", instance.isAdmin());
    }

    @Test
    public void testSetAndIsActivo() {
        // Prueba el setter y getter del atributo activo (boolean)
        usuario instance = new usuario();
        instance.setActivo(true);
        assertTrue("El usuario debería estar activo", instance.isActivo());

        instance.setActivo(false);
        assertFalse("El usuario debería estar inactivo", instance.isActivo());
    }
}
