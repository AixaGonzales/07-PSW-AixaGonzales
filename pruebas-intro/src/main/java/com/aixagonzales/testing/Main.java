package com.aixagonzales.testing;

public class Main {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante();

        // Caso 1: Probar calcularPromedio
        double promedio = estudiante.calcularPromedio(10, 18, 03);
        System.out.println("Promedio: " + promedio);

        // Caso 4: Probar estaAprobado
        boolean aprobado = estudiante.estaAprobado(promedio);
        System.out.println("¿Está aprobado?: " + aprobado);
    }
}
