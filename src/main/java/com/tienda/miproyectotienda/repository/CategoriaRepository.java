package com.tienda.miproyectotienda.repository;

import com.tienda.miproyectotienda.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}