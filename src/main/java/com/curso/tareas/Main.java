package com.curso.tareas;

import java.util.Scanner;

/**
 * Gestor de tareas en consola: punto de partida de la charla 1.
 * Seguí EJERCICIOS.md: cada ejercicio le agrega una parte a este programa.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
        private static final String[] tareas = new String[10];
        private static int cantidad = 0;
    public static void main(String[] args) {
        //String[] tareas = new String[10];
        //int cantidad = 0;
        int opcion;
        do {
            mostrarMenu();
            /*
            * System.out.println();
            * System.out.println("=== Gestor de Tareas ===");
            * System.out.println("1. Agregar tarea");
            * System.out.println("2. Listar tareas");
            * System.out.println("0. Salir");
            */
            opcion = leerEntero("Elige una opcion ");
            switch (opcion) {
                case 1:
                    agregarTarea();
                    /*
                    * tareas[cantidad] = leerTexto("Titulo: ");
                    * cantidad++;
                    */
                    break;
                case 2:
                    listarTareas();
                    /*
                    * for (int i = 0; i < cantidad; i++) {
                    *     System.out.println((i + 1) + "." + tareas[i]);
                    * }
                    */
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion Invalida");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=== Gestor de Tareas ===");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Listar tareas");
        System.out.println("0. Salir");
    }
    private static void agregarTarea() {
        String titulo = leerTexto("Titulo: ");
        agregarTarea(titulo);
    }
    private static void agregarTarea(String titulo) {
        if (cantidad == tareas.length) {
            System.out.println("No entran mas tareas");
        } else if (titulo.isEmpty()) {
            System.out.println("El titulo no puede estar vacio");
        } else {
            tareas[cantidad] = titulo;
            cantidad++;
            System.out.println("Tarea agregada");
        }
    }
    private static void listarTareas() {
        if (cantidad == 0) {
            System.out.println("No hay tareas");
        }
        for (int i = 0; i < cantidad; i++) {
            System.out.println((i + 1 ) + "." + tareas[i]);
        }
    }
    // ------------------------------------------------------------------
    // Métodos de ayuda para leer de la consola: ya están listos, usalos.
    // ------------------------------------------------------------------

    /** Lee un número; si el usuario escribe otra cosa, lo vuelve a pedir. */
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Ingresá un número: ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // descarta el Enter que deja nextInt()
        return valor;
    }

    /** Lee una línea de texto, sin espacios al principio ni al final. */
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
}
