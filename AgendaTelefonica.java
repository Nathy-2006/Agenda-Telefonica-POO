/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Arrays;
/**
 *
 * NATHALIA BARREIRO
 */

public class AgendaTelefonica {
    // Vector (arreglo unidimensional) de tamaño fijo que almacena los registros
    private final Contacto[] contactos;
    private int cantidad; 
    private final int CAPACIDAD_MAXIMA;

    // Constructor
    public AgendaTelefonica(int capacidad) {
        this.CAPACIDAD_MAXIMA = capacidad;
        this.contactos = new Contacto[capacidad];
        this.cantidad = 0;
    }

    // ----------- INSERCIÓN -----------
    public boolean agregarContacto(Contacto c) {
        if (cantidad >= CAPACIDAD_MAXIMA) {
            System.out.println(">> La agenda está llena. No se puede agregar más contactos.");
            return false;
        }
        contactos[cantidad] = c;
        cantidad++;
        System.out.println(">> Contacto agregado correctamente");
        return true;
    }

    // ----------- ELIMINACIÓN -----------
    public boolean eliminarContacto(String telefono) {
        int indice = buscarIndicePorTelefono(telefono);
        if (indice == -1) {
            System.out.println(">> No se encontró un contacto con ese teléfono");
            return false;
        }
        // Desplazamiento de elementos para mantener el vector compacto
        for (int i = indice; i < cantidad - 1; i++) {
            contactos[i] = contactos[i + 1];
        }
        contactos[cantidad - 1] = null;
        cantidad--;
        System.out.println(">> Contacto eliminado correctamente");
        return true;
    }

    // ----------- BÚSQUEDA -----------
    public Contacto buscarPorTelefono(String telefono) {
        int idx = buscarIndicePorTelefono(telefono);
        return (idx == -1) ? null : contactos[idx];
    }

    private int buscarIndicePorTelefono(String telefono) {
        for (int i = 0; i < cantidad; i++) {
            if (contactos[i].getTelefono().equalsIgnoreCase(telefono)) {
                return i;
            }
        }
        return -1;
    }

    public Contacto[] buscarPorNombre(String nombre) {
        // Búsqueda lineal: puede haber varias coincidencias
        Contacto[] resultadosTemp = new Contacto[cantidad];
        int contadorResultados = 0;
        for (int i = 0; i < cantidad; i++) {
            if (contactos[i].getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultadosTemp[contadorResultados] = contactos[i];
                contadorResultados++;
            }
        }
        return Arrays.copyOf(resultadosTemp, contadorResultados);
    }

    // ----------- EDICIÓN -----------
    public boolean editarContacto(String telefono, String nuevoNombre, String nuevoApellido,
                                   String nuevoTelefono, String nuevoCorreo, String nuevaCategoria) {
        Contacto c = buscarPorTelefono(telefono);
        if (c == null) {
            System.out.println(">> No se encontró el contacto a editar");
            return false;
        }
        if (nuevoNombre != null && !nuevoNombre.isBlank()) c.setNombre(nuevoNombre);
        if (nuevoApellido != null && !nuevoApellido.isBlank()) c.setApellido(nuevoApellido);
        if (nuevoTelefono != null && !nuevoTelefono.isBlank()) c.setTelefono(nuevoTelefono);
        if (nuevoCorreo != null && !nuevoCorreo.isBlank()) c.setCorreo(nuevoCorreo);
        if (nuevaCategoria != null && !nuevaCategoria.isBlank()) c.setCategoria(nuevaCategoria);
        System.out.println(">> Contacto actualizado correctamente");
        return true;
    }

    // ----------- ORDENACIÓN -----------
    // Pues aqui se ordena el vector de contactos por apellido (orden alfabético) usando burbuja
    public void ordenarPorApellido() {
        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - 1 - i; j++) {
                if (contactos[j].getApellido().compareToIgnoreCase(contactos[j + 1].getApellido()) > 0) {
                    Contacto temp = contactos[j];
                    contactos[j] = contactos[j + 1];
                    contactos[j + 1] = temp;
                }
            }
        }
        System.out.println(">> Agenda ordenada alfabéticamente por apellido");
    }

    // ----------- REPORTERÍA -----------
    // aqui se muestra todos los contactos almacenados en el vector
    public void mostrarTodos() {
        if (cantidad == 0) {
            System.out.println(">> La agenda está vacía");
            return;
        }
        imprimirEncabezado();
        for (int i = 0; i < cantidad; i++) {
            System.out.println(contactos[i]);
        }
        imprimirPie();
    }

    // Reporte filtrado por categoría
    public void mostrarPorCategoria(String categoria) {
        boolean encontrado = false;
        imprimirEncabezado();
        for (int i = 0; i < cantidad; i++) {
            if (contactos[i].getCategoria().equalsIgnoreCase(categoria)) {
                System.out.println(contactos[i]);
                encontrado = true;
            }
        }
        imprimirPie();
        if (!encontrado) {
            System.out.println(">> No hay contactos en la categoría: " + categoria);
        }
    }

    private void imprimirEncabezado() {
        System.out.println("-------------------------------------------------------------------------------");
        System.out.printf("| %-12s | %-12s | %-13s | %-22s | %-10s |%n",
                "Nombre", "Apellido", "Teléfono", "Correo", "Categoría");
        System.out.println("-------------------------------------------------------------------------------");
    }

    private void imprimirPie() {
        System.out.println("-------------------------------------------------------------------------------");
        System.out.println("Total de contactos registrados: " + cantidad + " / " + CAPACIDAD_MAXIMA);
    }

    public int getCantidad() {
        return cantidad;
    }
}
