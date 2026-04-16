package com.example.gerenciadorpedidos.repository;

import com.example.gerenciadorpedidos.model.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
}
