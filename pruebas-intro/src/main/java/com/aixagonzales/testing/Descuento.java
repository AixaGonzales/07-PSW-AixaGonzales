package com.aixagonzales.testing;

public class Descuento {

    public double calcularPrecioFinal(double precio, double descuento) {
        return precio - (precio * descuento / 100);
    }

    public static void main(String[] args) {
        Descuento d = new Descuento();

        double precio = 5000.0;
        double descuento = 40;

        double precioFinal = d.calcularPrecioFinal(precio, descuento);

        System.out.println("Precio Original: " + precio);
        System.out.println("Descuento (%): " + descuento);
        System.out.println("Precio Final: " + precioFinal);
    }
}
