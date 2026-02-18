package com.codigoycafe.fundamentos;

import java.util.*;

public class CoffeeOrderSystem {

    // Record para representar un Pedido (Java Moderno)
    record Pedido(String cliente, String tipoCafe, double precio) {}

    public static void main(String[] args) {
        List<Pedido> pedidos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        System.out.println("☕ BIENVENIDO A CÓDIGO Y CAFÉ - POS SYSTEM");

        do {
            System.out.println("\n1. Nuevo Pedido | 2. Ver Resumen | 0. Salir");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del cliente: ");
                    String nombre = scanner.next();
                    System.out.print("Tipo (1. Espresso 2. Latte 3. Capuchino): ");
                    int tipo = scanner.nextInt();

                    // Uso de Switch Expression para asignar precio
                    double precio = switch (tipo) {
                        case 1 -> 2.50;
                        case 2 -> 3.50;
                        case 3 -> 4.00;
                        default -> 0.0;
                    };

                    if (precio > 0) {
                        pedidos.add(new Pedido(nombre, "Café Típico", precio));
                        System.out.println("✅ Pedido agregado.");
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                }
                case 2 -> {
                    System.out.println("\n--- RESUMEN DE VENTAS ---");
                    double total = 0;
                    // Bucle For-Each para recorrer la lista
                    for (Pedido p : pedidos) {
                        System.out.println(p.cliente() + " compró un café por $" + p.precio());
                        total += p.precio();
                    }
                    System.out.println("TOTAL RECAUDADO: $" + total);
                }
                case 0 -> System.out.println("¡Gracias por usar Código y Café!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0); // Bucle Do-While para el menú
    }
}