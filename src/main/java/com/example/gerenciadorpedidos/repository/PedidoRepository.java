package com.example.gerenciadorpedidos.repository;

import com.example.gerenciadorpedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido,Long> {

    List<Pedido> findByDateIsNull();
    List<Pedido> findByDateNotNull();
    List<Pedido> findByDateBefore(LocalDate date);
    List<Pedido> findByDateAfter(LocalDate date);
    List<Pedido> findByDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT p FROM Pedido p WHERE p.date BETWEEN :inicio AND :fim")
    List<Pedido> pedidosNoIntervalo(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);
}
