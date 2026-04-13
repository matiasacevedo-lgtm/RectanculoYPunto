/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Controlador;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author HP
 */
public class ControladorRectanguloTest {

    @Test
    public void testCrearYCalcularArea() {
        ControladorRectangulo c = new ControladorRectangulo();
        c.crearRectangulo(0, 0, 3, 4);
        assertEquals(12, c.calcularArea());
    }

    @Test
    public void testCrearYValidarPunto() {
        ControladorRectangulo c = new ControladorRectangulo();
        c.crearRectangulo(0, 0, 6, 6);
        assertTrue(c.validarPunto(2, 2));
    }
}
