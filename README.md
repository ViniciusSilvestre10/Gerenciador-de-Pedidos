# 📦 Gerenciador de Pedidos - Spring Boot & JPA

Projeto focado no gerenciamento de fluxos de pedidos, explorando o poder do **Spring Data JPA** para persistência e mapeamentos complexos.

## 🛠️ Destaques Técnicos (JPA)
* **Relacionamentos:** Implementação de `@OneToMany`, `@ManyToOne` e `@ManyToMany` (entre Pedidos e Produtos).
* **Queries Dinâmicas:** Uso de *Method Derivation* para buscas customizadas (`findByNomeIgnoreCase`).
* **Sincronização:** Métodos auxiliares nas entidades para garantir a integridade dos dois lados da relação bidirecional.
* **Cascade:** Gerenciamento automático do ciclo de vida das entidades relacionadas.

## 🚀 Como Executar
1. Configure o PostgreSQL no `application.properties`.
2. Execute `./mvnw spring-boot:run`.
