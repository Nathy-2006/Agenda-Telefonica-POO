/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * NATHALIA BARREIRO
 */
public class Contacto {
    // Atributos (datos primitivos y tipos básicos)
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String categoria; // Ej: Familia, Trabajo, Amigo

    // Constructor
    public Contacto(String nombre, String apellido, String telefono, String correo, String categoria) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.categoria = categoria;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getCategoria() { return categoria; }

    // Setters (para edición de registros)
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    // Representación de un registro como cadena formateada
    @Override
    public String toString() {
        return String.format("| %-12s | %-12s | %-13s | %-22s | %-10s |",
                nombre, apellido, telefono, correo, categoria);
    }
}
