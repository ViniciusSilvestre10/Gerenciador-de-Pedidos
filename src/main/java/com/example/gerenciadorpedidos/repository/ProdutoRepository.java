package com.example.gerenciadorpedidos.repository;

import com.example.gerenciadorpedidos.model.Categoria;
import com.example.gerenciadorpedidos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    @Query("SELECT p FROM Produto p WHERE p.preco > :valor")
    List<Produto> precoMaior(@Param("valor") double valor);

    @Query("SELECT p FROM Produto p ORDER BY p.preco ASC")
    List<Produto> produtoOrdenadosValor();

    @Query("SELECT p FROM Produto p ORDER BY p.preco DESC")
    List<Produto> produtoOrdenadosValorDesc();

    @Query("SELECT p FROM Produto p WHERE p.nome LIKE CONCAT(:letra, '%')")
    List<Produto> produtoLetra(@Param("letra") String letra);

    @Query("SELECT AVG(p.preco) FROM Produto p")
    Double precoMediaGeral();

    @Query("SELECT MAX(p.preco) FROM Produto p WHERE p.categoria = :categoria")
    Double precoMaximoPorCategoria(@Param("categoria") Categoria categoria);

    @Query("SELECT COUNT(p) FROM Produto p WHERE p.categoria = :categoria")
    Long contarTotalNaCategoria(@Param("categoria") Categoria categoria);

    @Query("SELECT p.categoria FROM Produto p " +
            "GROUP BY p.categoria " +
            "HAVING COUNT(p) > 10")
    List<Categoria> categoriasComMaisDeDezProdutos();

    @Query("SELECT p FROM Produto p WHERE (:nome IS NULL OR p.nome LIKE CONCAT('%', :nome, '%')) " +
            "OR (:categoria IS NULL OR p.categoria = :categoria)")
    List<Produto> filtroProdutosPorNomeOuCat(@Param("nome") String nome,
                                             @Param("categoria") Categoria categoria);

    @Query(value = "SELECT * FROM produtos ORDER BY valor DESC LIMIT 5", nativeQuery = true)
    List<Produto> cincoProdutosCaros();


}
