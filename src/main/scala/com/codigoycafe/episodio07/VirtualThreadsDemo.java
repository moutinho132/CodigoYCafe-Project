package com.codigoycafe.episodio07;

public class VirtualThreadsDemo {
    public static void main(String[] args) {
        System.out.println("Iniciando reto de 100,000 hilos...");
        try (var executor = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
            java.util.stream.IntStream.range(0, 100_000).forEach(i -> {
                executor.submit(() -> {
                    Thread.sleep(java.time.Duration.ofSeconds(1));
                    if(i % 10000 == 0) System.out.println("Tarea " + i + " completada");
                    return i;
                });
            });
        } // Aquí espera a que todos terminen
        System.out.println("¡Reto superado!");
    }
}