package app;

import org.junit.Test;
import static org.junit.Assert.*;
import javax.swing.SwingUtilities;

/**
 * Pruebas de integración ligera para la ventana EliminarUsuario.
 * 
 * Estas pruebas no interactúan con la base de datos ni verifican
 * la interfaz visual completa, solo se asegura que la ventana
 * se pueda instanciar correctamente y ejecutar su flujo inicial
 * sin lanzar excepciones.
 * 
 * Propósito:
 * - Comprobar que la clase EliminarUsuario se inicializa sin errores.
 * - Garantizar que la ventana puede crearse en el hilo correcto
 *   (EDT de Swing) para evitar problemas de concurrencia.
 */
public class EliminarUsuarioIT {

    /**
     * Verifica que la ventana EliminarUsuario se pueda crear en el
     * Event Dispatch Thread (EDT) de Swing y que no sea null.
     * 
     * Uso de EDT:
     * - Swing requiere que todos los componentes gráficos se creen y manipulen
     *   en el hilo de eventos (EDT) para evitar inconsistencias visuales o errores.
     * 
     * Flujo:
     * 1. Se crea la ventana dentro de invokeAndWait para garantizar que se ejecute en EDT.
     * 2. Se comprueba que la ventana no sea null.
     * 3. Se cierra inmediatamente para no dejarla visible durante el test.
     */
    @Test
    public void testInstanciarVentanaEnEDT() throws Exception {
        final EliminarUsuario[] ventana = new EliminarUsuario[1];

        SwingUtilities.invokeAndWait(new Runnable() {
            @Override
            public void run() {
                ventana[0] = new EliminarUsuario();
                assertNotNull("La ventana no debe ser null", ventana[0]);
                ventana[0].dispose(); // Cerrar la ventana
            }
        });
    }

    /**
     * Simula la creación de la ventana como lo haría el método main.
     * 
     * Propósito:
     * - Verificar que se pueda instanciar la ventana sin errores en un contexto
     *   similar al que usaría la aplicación al arrancar.
     * - Evita que la ventana quede visible durante la ejecución del test.
     */
    @Test
    public void testCrearVentanaDesdeMainEquivalente() throws Exception {
        SwingUtilities.invokeAndWait(new Runnable() {
            @Override
            public void run() {
                EliminarUsuario v = new EliminarUsuario();
                v.dispose(); // Cerrar inmediatamente para no mostrarla
            }
        });
    }
}
