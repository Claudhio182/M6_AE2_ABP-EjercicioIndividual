package com.startup.contactos.gestion_contactos.modelo;

// Importamos las anotaciones de validación (las usaremos en el Paso 6)
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

/**
 * Esta es nuestra clase de "Modelo" o "Entidad".
 * Es un POJO (Plain Old Java Object) que representa los datos
 * con los que vamos a trabajar.
 * * NOTA: Esta clase NO es un @Component. Spring no la gestiona
 * como un singleton, sino que nosotros crearemos muchas instancias
 * de ella (un objeto por cada contacto).
 */
public class Contacto {

    @NotEmpty(message = "El nombre es obligatorio")
    private String nombre;
    
    @NotEmpty(message = "El correo es obligatorio")
    @Email(message = "Debe ser un correo electrónico válido")
    private String correo;
    
    @Size(min = 8, message = "El teléfono debe tener al menos 8 dígitos")
    private String telefono;
    
    // --- Constructor Vacío ---
    // Spring lo necesita para crear instancias vacías y
    // luego rellenarlas con los datos del formulario (Data Binding).
    public Contacto() {
    }

    // --- Getters y Setters ---
    // Necesarios para que Thymeleaf y Spring puedan acceder
    // a los atributos privados.
    // (Puedes generarlos en VS Code: clic derecho > Source Action... > Generate Getters and Setters)

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}