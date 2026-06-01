package com.tienda.miproyectotienda.repository;

import com.tienda.miproyectotienda.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la entidad Usuario.
 * Proporciona operaciones CRUD básicas (save, findAll, findById, delete, etc.)
 * gracias a que extiende JpaRepository.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su correo electrónico.
     * Spring Data JPA interpreta el nombre del método y genera la consulta automáticamente.
     * Retorna el Usuario si existe, o null si no encuentra ninguno con ese correo.
     *
     * @param correo correo electrónico del usuario a buscar
     * @return Usuario encontrado o null
     */
    Usuario findByCorreo(String correo);
}
