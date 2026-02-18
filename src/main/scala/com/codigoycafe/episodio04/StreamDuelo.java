package com.codigoycafe.episodio04;

import java.util.List;

public class StreamDuelo {
    public static void main(String[] args) {
        var empleados = List.of(new Empleado("Ana", 4000), new Empleado("Luis", 2000));

        // LADO A: El pasado (For)
        for (Empleado e : empleados) {
            if (e.salario() > 3000) System.out.println("For: " + e.nombre());
        }

        // LADO B: El presente (Streams)
        empleados.stream()
                .filter(e -> e.salario() > 3000)
                .map(Empleado::nombre)
                .forEach(n -> System.out.println("Stream: " + n));
    }
}
record Empleado(String nombre, double salario) {}