/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
public class Rectangulo extends Figura {
    private Punto p1;
    private Punto p2;

    public Rectangulo(Punto p1, Punto p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    @Override
    public double calcularArea() {
        int ancho = Math.abs(p2.getX() - p1.getX());
        int alto = Math.abs(p2.getY() - p1.getY());
        return ancho * alto;
    }

    public void cambiarEscala(int factor) {
        if (factor > 0) {
            int nuevoX = p1.getX() + (p2.getX() - p1.getX()) * factor;
            int nuevoY = p1.getY() + (p2.getY() - p1.getY()) * factor;

            p2.setX(nuevoX);
            p2.setY(nuevoY);
        }
    }

    public boolean estaDentro(Punto punto) {
        int minX = Math.min(p1.getX(), p2.getX());
        int maxX = Math.max(p1.getX(), p2.getX());
        int minY = Math.min(p1.getY(), p2.getY());
        int maxY = Math.max(p1.getY(), p2.getY());

        return punto.getX() >= minX && punto.getX() <= maxX
            && punto.getY() >= minY && punto.getY() <= maxY;
    }

    // Sobrecarga (horizontal)
    public void mover(int unidades) {
        p1.setX(p1.getX() + unidades);
        p2.setX(p2.getX() + unidades);
    }

    // Sobrecarga (vertical)
    public void mover(String tipo, int unidades) {
        if (tipo.equalsIgnoreCase("vertical")) {
            p1.setY(p1.getY() + unidades);
            p2.setY(p2.getY() + unidades);
        }
    }

    @Override
    public String toString() {
        return "Rectangulo: " + p1 + " - " + p2 + " Area=" + calcularArea();
    }
}

