package com.tienda.miproyectotienda.model;

// Importaciones necesarias para JPA y validación
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Entidad Usuario que representa a los usuarios de la tienda.
 * Se almacena en la tabla "usuarios" de la base de datos raystore.
 */
@Entity                                 // Indica que esta clase es una entidad JPA
@Table(name = "usuarios")               // Nombre de la tabla en MySQL
public class Usuario {

    @Id                                 // Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incrementable
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Debe ingresar un correo válido")
    @Column(unique = true)              // No pueden existir dos usuarios con el mismo correo
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria")
    private String password;

    // Constructor vacío obligatorio para JPA
    public Usuario() {}

    // Getters y Setters manuales (sin Lombok para mantenerlo simple)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
