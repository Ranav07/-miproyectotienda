package com.tienda.miproyectotienda.service;

import com.tienda.miproyectotienda.model.Instrumento;
import com.tienda.miproyectotienda.repository.InstrumentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InstrumentoService {

    @Autowired
    private InstrumentoRepository instrumentoRepository;

    public List<Instrumento> obtenerTodos() {
        return instrumentoRepository.findAll();
    }

    public List<Instrumento> obtenerPorCategoria(Long categoriaId) {
        if (categoriaId == null) return List.of();
        return instrumentoRepository.findByCategoriaId(categoriaId);
    }

    public Instrumento obtenerPorId(Long id) {
        if (id == null) return null;
        Optional<Instrumento> resultado = instrumentoRepository.findById(id);
        return resultado.orElse(null);
    }

    public void guardar(Instrumento instrumento) {
        instrumentoRepository.save(instrumento);
    }

    public void eliminar(Long id) {
        if (id != null) {
            instrumentoRepository.deleteById(id);
        }
    }
}