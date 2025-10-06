package app;

import org.junit.Test;
import static org.junit.Assert.*;
import javax.swing.SwingUtilities;

/**
 * Pruebas "ligeras" para la ventana CrearUsuario.
 *
 * Estas pruebas no verifican la apariencia visual ni la interacción con la base de datos.
 * Solo se aseguran de que la ventana se pueda instanciar correctamente y ejecutar
 * su flujo inicial sin lanzar excepciones.
 * 
 * Propósito:
 * - Confirmar que la clase CrearUsuario se puede inicializar.
 * - Garantizar que se cree en el hilo correcto de Swing (EDT) para evitar errores
 *   de concurrencia en componentes gráficos.
 */
public class CrearUsuarioIT {

    /**
     * Verifica que la ventana CrearUsuario se pueda crear en el
     * Event Dispatch Thread (EDT) de Swing y que no sea null.
     *
     * Flujo:
     * 1. Se crea la ventana dentro de invokeAndWait para asegurarse de ejecutarla en EDT.
     * 2. Se comprueba que la ventana no sea null.
     * 3. Se cierra inmediatamente para no mostrarla durante el test.
     */
    @Test
    public void testInstanciarVentanaEnEDT() throws Exception {
        final CrearUsuario[] ventana = new CrearUsuario[1];

        SwingUtilities.invokeAndWait(new Runnable() {
            @Override
            public void run() {
                ventana[0] = new CrearUsuario();
                assertNotNull("La ventana no debe ser null", ventana[0]);
                ventana[0].dispose(); // Cerrar la ventana inmediatamente
            }
        });
    }

    /**
     * Simula la ejecución del main de CrearUsuario sin mostrar la ventana.
     *
     * Propósito:
     * - Verificar que el flujo de inicialización que haría main funcione correctamente.
     * - Evita que la ventana quede visible durante la prueba.
     */
    @Test
    public void testMainSinMostrarVentana() throws Exception {
        SwingUtilities.invokeAndWait(new Runnable() {
            @Override
            public void run() {
                CrearUsuario ventana = new CrearUsuario();
                assertNotNull("Ventana creada en main no debe ser null", ventana);
                ventana.dispose(); // Cerrar la ventana inmediatamente
            }
        });
    }
}
