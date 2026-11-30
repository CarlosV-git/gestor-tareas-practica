package com.curso.tareas;

import com.curso.tareas.model.Tarea;
import com.curso.tareas.repository.TareaRepositoryArchivo;
/*import com.curso.tareas.repository.TareaRepositoryEnMemoria;*/
import com.curso.tareas.service.TareaNoEncontradaException;
import com.curso.tareas.service.TareaService;
/* import java.util.HashMap; */
/* import java.util.Locale; */
/* import java.util.Map; */
import java.nio.file.Path;
import java.util.List;
/* import java.util.ArrayList; */
import java.util.Scanner;

/**
 * Gestor de tareas en consola: punto de partida de la charla 1.
 * Seguí EJERCICIOS.md: cada ejercicio le agrega una parte a este programa.
 */
public class Main {

    private static final String MENU = """

        === Gestor de tareas ===
        1. Agregar tarea
        2. Listar tareas
        3. Completar tarea
        4. Eliminar tarea
        5. Buscar tareas
        6. Ver pendientes
        0. Salir""";
        
    private static final Scanner scanner = new Scanner(System.in);
        /*
        * private static final String[] tareas = new String[10];
        * private static int cantidad = 0;
        */
        /* private static final Map<Long, Tarea> tareas = new HashMap<>(); */
        /* private static long proximoId = 1; */
    /*private static final TareaService service = new TareaService(new TareaRepositoryEnMemoria()); */
    private static final TareaService service = new TareaService(new TareaRepositoryArchivo(Path.of("tareas.csv")));

    public static void main(String[] args) {
        //String[] tareas = new String[10];
        //int cantidad = 0;
        int opcion;
        do {
            /*mostrarMenu();*/
            System.out.println(MENU);
            /*
            * System.out.println();
            * System.out.println("=== Gestor de Tareas ===");
            * System.out.println("1. Agregar tarea");
            * System.out.println("2. Listar tareas");
            * System.out.println("0. Salir");
            */
            opcion = leerEntero("Elige una opcion ");
            try {
                switch (opcion) {
                    /*case 1: */
                    case 1 -> agregarTarea();
                    /*
                     * tareas[cantidad] = leerTexto("Titulo: ");
                     * cantidad++;
                     */
                    /*break;*/
                    /*case 2:*/
                    case 2 -> listarTareas();
                    /*
                     * for (int i = 0; i < cantidad; i++) {
                     *     System.out.println((i + 1) + "." + tareas[i]);
                     * }
                     */
                    /*break;*/
                    /*case 3:*/
                    case 3 -> completarTarea();
                    /*break;*/
                    /*case 4:*/
                    case 4 -> eliminarTarea();
                    /*break;*/
                    /*case 5:*/
                    case 5 -> buscarTareas();
                    /*break;*/
                    case 6 -> mostrar(service.pendientes());

                    /*case 0:*/
                    case 0 -> System.out.println("¡Hasta luego!");
                    /*break;*/
                    /*default:*/
                    default -> System.out.println("Opcion Invalida");
                }
            /*} catch (IllegalArgumentException | TareaNoEncontradaException e) {
                System.out.println(e.getMessage());*/
            } catch (RuntimeException e) {
                mostrarError(e);
            }
        } while (opcion != 0);
    }


    /*private static void mostrarMenu() {
    *    System.out.println();
    *    System.out.println("=== Gestor de Tareas ===");
    *    System.out.println("1. Agregar tarea");
    *    System.out.println("2. Listar tareas");
    *    System.out.println("3. Completa tarea");
    *    System.out.println("4. Eliminar tarea");
    *    System.out.println("5. Buscar tareas");
    *    System.out.println("6. Ver Pendientes");
    *    System.out.println("0. Salir");
    *}
    */
    private static void mostrarError(RuntimeException e) {
        if (e instanceof TareaNoEncontradaException noEncontrada) {
            System.out.println("No existe la tarea " + noEncontrada.getId() + ". Revisá la lista con la opción 2.");
        } else if (e instanceof IllegalArgumentException) {
            System.out.println(e.getMessage());
        } else {
            throw e;
        }
    }

    private static void agregarTarea() {
        /* String titulo = leerTexto("Titulo: "); */
        /* agregarTarea(titulo); */
        var tarea = service.crear(leerTexto("Título: "));
        /*Tarea tarea = service.crear(leerTexto("Título: "));*/
        System.out.println("Tarea agregada con id " + tarea.id());
    }
    /*
    * private static void agregarTarea(String titulo) {
    *    /*
    *     *if (cantidad == tareas.length) {
    *     *    System.out.println("No entran mas tareas");
    *     *} else if (titulo.isEmpty()) {
    *     *    System.out.println("El titulo no puede estar vacio");
    *     *} else {
    *     *    tareas[cantidad] = titulo;
    *     *    cantidad++;
    *     *    System.out.println("Tarea agregada");
    *     *}
    *     */
            /*
    *    if (titulo.isEmpty()) {
    *        System.out.println("El titulo no puede estar vacio");
    *        return;
    *    }
    *    Tarea tarea = new Tarea(proximoId, titulo);
    *    tareas.put(tarea.getId(), tarea);
    *    proximoId++;
    *    System.out.println("Tarea agregada con id: " + tarea.getId());
    *}
             */
    private static void listarTareas() {
        /*
        *if (cantidad == 0) {
        *    System.out.println("No hay tareas");
        *}
        *for (int i = 0; i < cantidad; i++) {
        *    System.out.println((i + 1 ) + "." + tareas[i]);
        *}
        */
        /*
        * if (tareas.isEmpty()) {
        *    System.out.println("No hay tareas");
        * }
        /*
        ** for (Tarea tarea : tareas.values())  {
        **    System.out.println(tarea);
        /*
        *List<Tarea> lista = new ArrayList<>(tareas.values());
        *lista.sort((a, b) -> a.getId().compareTo(b.getId()));
        *for (Tarea tarea : lista) {
        *    System.out.println(tarea);
        *}
        */
        mostrar(service.listar());
    }
    private static void completarTarea() {
        /*
        * long id = leerEntero("Id de la tarea: ");
        * Tarea tarea = tareas.get(id);
        * if (tarea == null) {
        *     System.out.println("No existe la tarea " + id);
        * } else {
        *    tarea.completar();
        *    System.out.println("Tarea completada");
        *}
         */
        service.completar(leerId());
        System.out.println("Tarea completada");
    }
    private static void eliminarTarea() {
        /*
        * long id = leerEntero("Id de la tarea: ");
        * if (tareas.remove(id) == null) {
        *     System.out.println("No existe la tarea " + id);
        * } else {
        *    System.out.println("Tarea eliminada");
        * }
        */
        service.eliminar(leerId());
        System.out.println("Tarea eliminada");
    }
    private static void buscarTareas() {
        /*
        * String texto = leerTexto("Texto a buscar: ").toLowerCase();
        * List<Tarea> encontradas = new ArrayList<>();
        * for (Tarea tarea : tareas.values()) {
        *     if (tarea.getTitulo().toLowerCase().contains(texto)) {
        *         encontradas.add(tarea);
        *    }
        * }
        * if (encontradas.isEmpty()) {
        *     System.out.println("No se encontraron tareas");
        * }
        * for (Tarea tarea : encontradas) {
        *     System.out.println(tarea);
        * }
         */
        mostrar(service.buscar(leerTexto("Texto a buscar: ")));
    }
    /* Agregado on Ejercicio 3 */
    private static void mostrar(List<Tarea> tareas) {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas");
        }
        tareas.forEach(tarea -> System.out.println(tarea));
    }
    private static Long leerId() {
        return (long) leerEntero("Id de la tarea: ");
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
