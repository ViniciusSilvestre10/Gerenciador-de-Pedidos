package com.example.gerenciadorpedidos.repository;

import com.example.gerenciadorpedidos.model.Categoria;
import com.example.gerenciadorpedidos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findByNomeIgnoreCase(String nome);

}
