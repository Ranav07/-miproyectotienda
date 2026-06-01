package com.tienda.miproyectotienda.repository;

import com.tienda.miproyectotienda.model.Instrumento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InstrumentoRepository extends JpaRepository<Instrumento, Long> {

    List<Instrumento> findByCategoriaId(Long categoriaId);
}