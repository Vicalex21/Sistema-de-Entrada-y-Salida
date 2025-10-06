package model;

import java.sql.Timestamp;
import java.util.Date;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Clase de pruebas unitarias para la clase "Asistencia".
 * 
 * Se prueban los métodos getters y setters de la clase para asegurarse
 * de que los valores se asignen y se obtengan correctamente.
 * 
 * Autor: Vicente
 */
public class AsistenciaIT {

    public AsistenciaIT() {
    }

    @BeforeClass
    public static void setUpClass() {
        // Se ejecuta una vez antes de todas las pruebas
    }

    @AfterClass
    public static void tearDownClass() {
        // Se ejecuta una vez después de todas las pruebas
    }

    @Before
    public void setUp() {
        // Se ejecuta antes de cada prueba
    }

    @After
    public void tearDown() {
        // Se ejecuta después de cada prueba
    }

    @Test
    public void testSetAndGetId_Us() {
        Asistencia instance = new Asistencia();
        int valorEsperado = 202;
        instance.setId_Us(valorEsperado);
        assertEquals("El ID de usuario debería ser igual al valor esperado", valorEsperado, instance.getId_Us());
    }

    @Test
    public void testSetAndGetNombre() {
        Asistencia instance = new Asistencia();
        String valorEsperado = "Vicente";
        instance.setNombre(valorEsperado);
        assertEquals("El nombre debería ser igual al valor esperado", valorEsperado, instance.getNombre());
    }

    @Test
    public void testSetAndGetApellido() {
        Asistencia instance = new Asistencia();
        String valorEsperado = "Muñoz";
        instance.setApellido(valorEsperado);
        assertEquals("El apellido debería ser igual al valor esperado", valorEsperado, instance.getApellido());
    }

    @Test
    public void testSetAndGetTipoRegistro() {
        Asistencia instance = new Asistencia();
        String valorEsperado = "entrada";
        instance.setTipoRegistro(valorEsperado);
        assertEquals("El tipo de registro debería ser igual al valor esperado", valorEsperado, instance.getTipoRegistro());
    }

    @Test
    public void testSetAndGetFecha() {
        Asistencia instance = new Asistencia();
        Date fechaEsperada = new Date();
        instance.setFecha(fechaEsperada);
        assertEquals("La fecha debería ser igual a la esperada", fechaEsperada, instance.getFecha());
    }

    @Test
    public void testSetAndGetFechaHora() {
        Asistencia instance = new Asistencia();
        Timestamp fechaHoraEsperada = new Timestamp(System.currentTimeMillis());
        instance.setFecha_hora(fechaHoraEsperada);
        assertEquals("La fecha y hora deberían ser iguales a las esperadas", fechaHoraEsperada, instance.getFecha_hora());
    }
}