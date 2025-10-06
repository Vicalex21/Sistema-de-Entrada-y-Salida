package app;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Prueba de integración para la ventana ModificarUsuario.
 * 
 * Esta prueba verifica que la ventana de modificación de usuarios
 * se pueda crear correctamente sin lanzar excepciones.
 * 
 * Propósito:
 * - Comprobar que la clase ModificarUsuario se inicializa correctamente.
 * - Asegurar que la interfaz gráfica se puede instanciar.
 * 
 * No interactúa con la base de datos ni realiza cambios en la aplicación.
 */
public class ModificarUsuarioIT {

    /**
     * Verifica que la ventana ModificarUsuario se cree sin errores.
     * 
     * Flujo de la prueba:
     * 1. Intentamos crear una instancia de la ventana ModificarUsuario.
     * 2. Si ocurre una excepción, el test falla y muestra el mensaje de error.
     * 3. Finalmente, se comprueba que la ventana no sea null, es decir,
     *    que se haya creado correctamente.
     */
    @Test
    public void testVentanaCreada() {
        ModificarUsuario ventana = null;
        try {
            // Intentamos crear la ventana
            ventana = new ModificarUsuario();
        } catch (Exception e) {
            // Si falla, mostramos por qué falló
            fail("No se pudo crear la ventana: " + e.getMessage());
        }
        
        // Verificamos que la ventana se haya creado correctamente
        assertNotNull("La ventana debe existir", ventana);
    }
}
