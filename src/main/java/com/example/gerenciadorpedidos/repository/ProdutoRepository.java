package com.example.gerenciadorpedidos.repository;

import com.example.gerenciadorpedidos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {


    List<Produto> findAllByNomeIgnoreCase(String nome);
    List<Produto> findByPrecoGreaterThanEqual(double preco);
    List<Produto> findAllByPrecoLessThan(double preco);
    List<Produto> findByNomeContainingIgnoreCase(String nome);
    List<Produto> findByCategoriaNomeOrderByPrecoAsc(String nomeCategoria);
    List<Produto> findByCategoriaNomeOrderByPrecoDesc(String nomeCategoria);
    long countByCategoriaNome(String nome);
    long countByCategoriaNomeAndPrecoGreaterThan(String nome, double preco);
    long countByCategoriaNomeAndPrecoLessThan(String nome, double preco);
    List<Produto> findTop3ByOrderByPrecoDesc();
    List<Produto> findTop5ByOrderByPrecoAsc();


}
