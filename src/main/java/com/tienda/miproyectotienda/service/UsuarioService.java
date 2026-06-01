package com.tienda.miproyectotienda.service;

import com.tienda.miproyectotienda.model.Usuario;
import com.tienda.miproyectotienda.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Servicio para la lógica de negocio relacionada con usuarios.
 * Actúa como intermediario entre el controlador y el repositorio.
 */
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Guarda un usuario en la base de datos.
     * Si el usuario ya tiene id, actualiza; si no, lo crea nuevo.
     *
     * @param usuario el usuario a guardar
     */
    public void guardar(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    /**
     * Busca un usuario por su correo electrónico.
     * Retorna null si el correo es nulo, vacío o no existe en la BD.
     *
     * @param correo correo del usuario a buscar
     * @return Usuario encontrado o null
     */
    public Usuario buscarPorCorreo(String correo) {
        if (correo == null || correo.isBlank()) {
            return null;
        }
        return usuarioRepository.findByCorreo(correo);
    }
}
