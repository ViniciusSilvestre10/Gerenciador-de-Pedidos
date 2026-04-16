package com.example.gerenciadorpedidos;

import com.example.gerenciadorpedidos.model.Categoria;
import com.example.gerenciadorpedidos.model.Fornecedor;
import com.example.gerenciadorpedidos.model.Pedido;
import com.example.gerenciadorpedidos.model.Produto;
import com.example.gerenciadorpedidos.repository.FornecedorRepository;
import com.example.gerenciadorpedidos.repository.PedidoRepository;
import com.example.gerenciadorpedidos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.gerenciadorpedidos.repository.CategoriaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;


@SpringBootApplication
public class GerenciadorPedidosApplication implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    public static void main(String[] args) {
        SpringApplication.run(GerenciadorPedidosApplication.class, args);
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        Fornecedor f1 = new Fornecedor("Tech Imports");
        Fornecedor f2 = new Fornecedor("Moda Brasil");
        fornecedorRepository.save(f1);
        fornecedorRepository.save(f2);

        Categoria catEletronicos = new Categoria("Eletrónicos");
        Categoria catVestuario = new Categoria("Vestuário");

        categoriaRepository.save(catEletronicos);
        categoriaRepository.save(catVestuario);


        Produto p1 = new Produto("Mouse Gamer", 180.0);
        p1.setFornecedor(f1);
        catEletronicos.adicionarProduto(p1);

        Produto p2 = new Produto("Teclado Mecânico", 350.0);
        p2.setFornecedor(f1);
        catEletronicos.adicionarProduto(p2);

        Produto p3 = new Produto("Camiseta Algodão", 89.90);
        p3.setFornecedor(f2);
        catVestuario.adicionarProduto(p3);


        Produto p4 = new Produto("Camiseta regata", 89.90);
        p4.setFornecedor(f2);
        catVestuario.adicionarProduto(p4);


        produtoRepository.save(p1);
        produtoRepository.save(p2);
        produtoRepository.save(p3);
        produtoRepository.save(p4);


        Pedido ped1 = new Pedido(LocalDate.of(2025, 12, 21));
        ped1.getProdutos().add(p1);
        Pedido ped2 = new Pedido(LocalDate.of(2024, 4, 20));
        ped2.getProdutos().add(p3);

        pedidoRepository.save(ped1);
        pedidoRepository.save(ped2);

        /*pedidoRepository.save(ped1);
        List<Produto> produtos = produtoRepository.findAllByNomeIgnoreCase("Mouse Gamer");
        List<Categoria> categoria = categoriaRepository.findByNomeIgnoreCase("Vestuário");

        if (!produtos.isEmpty()) {
            Produto p = produtos.get(0);
            System.out.println("Produto encontrado: " + p.getNome());
        } else {
            System.out.println("Não encontrado");
        }

        categoria.forEach(c -> {
            System.out.println("Categoria: " + c.getNome());
            c.getProdutos().forEach(p -> System.out.println(" - Produto: " + p.getNome()));
        });
        */

        /*List<Produto> produtosPrecos = produtoRepository.findByPrecoGreaterThanEqual(100.00);

        produtosPrecos.forEach(p -> System.out.println( p.getNome() + " " + p.getPreco()));

        List<Produto> produtosPrecos2 = produtoRepository.findAllByPrecoLessThan(100.00);

        produtosPrecos2.forEach(p -> System.out.println( p.getNome() + " " + p.getPreco()));

        System.out.println("");

        List<Produto> produtoNome = produtoRepository.findByNomeContainingIgnoreCase("gata");

        produtoNome.forEach(p -> System.out.println(p.getNome()));*/

        /*List<Pedido> pedidos = pedidoRepository.findByDateNotNull();

        pedidos.forEach(p-> System.out.println("Numero do pedido: " + p.getId() + " Data: " + p.getDate()));

        Long count = produtoRepository.countByCategoriaNome("Eletrónicos");

        System.out.println("Quantidade de eletrónicos: " + count);

        Long count2 = produtoRepository.countByCategoriaNomeAndPrecoGreaterThan("Eletrónicos", 300);

        System.out.println("Quantidade de eletrónicos com preco maior que 300: " + count2);
*/
        List<Pedido> pedidos = pedidoRepository.findByDateAfter(LocalDate.of(2025,4,25));
        List<Pedido> pedidos2 = pedidoRepository.findByDateBefore(LocalDate.of(2024,4,25));

        System.out.println(pedidos.get(0).getDate());
        System.out.println(pedidos2.get(0).getDate());

        List<Produto> produtos1 = produtoRepository.findTop3ByOrderByPrecoDesc();
        List<Produto> produtos2 = produtoRepository.findTop5ByOrderByPrecoAsc();

        produtos1.forEach(p -> System.out.println("Nome " + p.getNome() + " preco: " + p.getPreco()));

        produtos2.forEach(p -> System.out.println("Nome " + p.getNome() + " preco: " + p.getPreco()));











    }
}
