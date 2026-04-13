/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import Modelo.Punto;
import Modelo.Rectangulo;

public class ControladorRectangulo {

    private Rectangulo rectangulo;

    public void crearRectangulo(int x1, int y1, int x2, int y2) {
        rectangulo = new Rectangulo(new Punto(x1, y1), new Punto(x2, y2));
    }

    public double calcularArea() {
        if (rectangulo != null) {
            return rectangulo.calcularArea();
        }
        return 0;
    }

    public void cambiarEscala(int factor) {
        if (rectangulo != null) {
            rectangulo.cambiarEscala(factor);
        }
    }

    public boolean validarPunto(int x, int y) {
        if (rectangulo != null) {
            return rectangulo.estaDentro(new Punto(x, y));
        }
        return false;
    }

    public void moverHorizontal(int u) {
        if (rectangulo != null) {
            rectangulo.mover(u);
        }
    }

    public void moverVertical(int u) {
        if (rectangulo != null) {
            rectangulo.mover("vertical", u);
        }
    }

    public String mostrar() {
        if (rectangulo != null) {
            return rectangulo.toString();
        }
        return "No hay rectangulo";
    }
}