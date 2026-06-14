/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * NATHALIA BARRREIRO
 */
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            AgendaTelefonica agenda = new AgendaTelefonica(50); // Vector de hasta 50 contactos
            
            // Datos precargados para demostración
            cargarDatosIniciales(agenda);
            
            int opcion;
            do {
                mostrarMenu();
                opcion = leerEntero(sc, "Seleccione una opción: ");
                
                switch (opcion) {
                    case 1 -> agregarContacto(sc, agenda);
                    case 2 -> agenda.mostrarTodos();
                    case 3 -> buscarContacto(sc, agenda);
                    case 4 -> editarContacto(sc, agenda);
                    case 5 -> eliminarContacto(sc, agenda);
                    case 6 -> agenda.ordenarPorApellido();
                    case 7 -> reportePorCategoria(sc, agenda);
                    case 0 -> System.out.println(">> Saliendo del sistema. ¡Hasta luego!");
                    default -> System.out.println(">> Opción no válida. Intente nuevamente.");
                }
                System.out.println();
            } while (opcion != 0);
        } 
    }

    private static void mostrarMenu() {
        System.out.println("===================================================");
        System.out.println("        AGENDA TELEFÓNICA - MENÚ PRINCIPAL");
        System.out.println("===================================================");
        System.out.println("1. Agregar contacto");
        System.out.println("2. Mostrar todos los contactos (Reporte general)");
        System.out.println("3. Buscar contacto (por nombre o teléfono)");
        System.out.println("4. Editar contacto");
        System.out.println("5. Eliminar contacto");
        System.out.println("6. Ordenar agenda por apellido");
        System.out.println("7. Reporte por categoría");
        System.out.println("0. Salir");
        System.out.println("===================================================");
    }

    private static void agregarContacto(Scanner sc, AgendaTelefonica agenda) {
        System.out.println("--- Agregar nuevo contacto ---");
        String nombre = leerTexto(sc, "Nombre: ");
        String apellido = leerTexto(sc, "Apellido: ");
        String telefono = leerTexto(sc, "Teléfono: ");
        String correo = leerTexto(sc, "Correo: ");
        String categoria = leerTexto(sc, "Categoría (Familia/Trabajo/Amigo): ");

        Contacto nuevo = new Contacto(nombre, apellido, telefono, correo, categoria);
        agenda.agregarContacto(nuevo);
    }

    private static void buscarContacto(Scanner sc, AgendaTelefonica agenda) {
        System.out.println("--- Buscar contacto ---");
        System.out.println("1. Por teléfono");
        System.out.println("2. Por nombre");
        int op = leerEntero(sc, "Seleccione: ");

        switch (op) {
            case 1 -> {
                String tel = leerTexto(sc, "Ingrese el teléfono: ");
                Contacto c = agenda.buscarPorTelefono(tel);
                if (c != null) {
                    System.out.println(">> Contacto encontrado:");
                    System.out.println(c);
                } else {
                    System.out.println(">> No se encontró ningún contacto con ese teléfono.");
                }
            }
            case 2 -> {
                String nom = leerTexto(sc, "Ingrese el nombre a buscar: ");
                Contacto[] resultados = agenda.buscarPorNombre(nom);
                if (resultados.length == 0) {
                    System.out.println(">> No se encontraron coincidencias.");
                } else {
                    System.out.println(">> Resultados encontrados:");
                    for (Contacto c : resultados) {
                        System.out.println(c);
                    }
                }
            }
            default -> System.out.println(">> Opción no válida.");
        }
    }

    private static void editarContacto(Scanner sc, AgendaTelefonica agenda) {
        System.out.println("--- Editar contacto ---");
        String tel = leerTexto(sc, "Ingrese el teléfono del contacto a editar: ");
        System.out.println("Ingrese los nuevos datos (deje en blanco para no modificar el campo):");
        String nombre = leerTexto(sc, "Nuevo nombre: ");
        String apellido = leerTexto(sc, "Nuevo apellido: ");
        String nuevoTel = leerTexto(sc, "Nuevo teléfono: ");
        String correo = leerTexto(sc, "Nuevo correo: ");
        String categoria = leerTexto(sc, "Nueva categoría: ");

        agenda.editarContacto(tel, nombre, apellido, nuevoTel, correo, categoria);
    }

    private static void eliminarContacto(Scanner sc, AgendaTelefonica agenda) {
        System.out.println("--- Eliminar contacto ---");
        String tel = leerTexto(sc, "Ingrese el teléfono del contacto a eliminar: ");
        agenda.eliminarContacto(tel);
    }

    private static void reportePorCategoria(Scanner sc, AgendaTelefonica agenda) {
        String categoria = leerTexto(sc, "Ingrese la categoría a consultar (Familia/Trabajo/Amigo): ");
        agenda.mostrarPorCategoria(categoria);
    }

    // ----------- MÉTODOS AUXILIARES DE LECTURA -----------
    private static String leerTexto(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        int valor;
        while (true) {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(sc.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println(">> Error: ingrese un número válido.");
            }
        }
    }

    // Carga datos al iniciar el programa
    private static void cargarDatosIniciales(AgendaTelefonica agenda) {
        agenda.agregarContacto(new Contacto("Carlos", "Pérez", "0991234567", "cperez@gmail.com", "Trabajo"));
        agenda.agregarContacto(new Contacto("María", "Gómez", "0987654321", "mgomez@gmail.com", "Familia"));
        agenda.agregarContacto(new Contacto("Andrés", "López", "0976543210", "alopez@gmail.com", "Amigo"));
        agenda.agregarContacto(new Contacto("Lucía", "Andrade", "0965432109", "landrade@gmail.com", "Familia"));
        agenda.agregarContacto(new Contacto("Jorge", "Suárez", "0954321098", "jsuarez@gmail.com", "Trabajo"));
        System.out.println(">> Se cargaron 5 contactos de prueba al iniciar el sistema.\n");
    }
}
