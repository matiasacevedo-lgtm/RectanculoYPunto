/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author HP
 */
public class RectanguloTest {

    @Test
    public void testCalcularArea() {
        Rectangulo r = new Rectangulo(new Punto(0, 0), new Punto(4, 5));
        assertEquals(20, r.calcularArea());
    }

    @Test
    public void testValidarPuntoDentro() {
        Rectangulo r = new Rectangulo(new Punto(0, 0), new Punto(4, 5));
        assertTrue(r.estaDentro(new Punto(2, 2)));
    }
}

