# Sistema de Estoque

## Descrição
É um sistema de controle de estoque (CRUD de produtos) com cadastro de produtos, controle de quantidade, validade, alertas de itens "acabando" ou "vencendo", consumo de unidades e histórico de movimentações (entradas/saídas).

## Tecnologias usadas

**Backend:**
- Java 21 + Spring Boot 4.0.3 (Web MVC, Spring Data JPA, Spring Security)
- Banco: MySQL (configurado) + H2 (disponível para testes/console)
- Lombok, Maven

**Frontend:**
- React 19 + Vite 8
- ESLint, CSS puro (sem framework de UI)

## Bugs / problemas encontrados

1. **Credenciais expostas**: usuário e senha do MySQL gravados em texto puro no `application.properties`.
2. **Spring Security inútil**: a dependência está incluída, mas o `SecurityConfig` libera tudo (`anyRequest().permitAll()`) e desativa CSRF — ou seja, não há autenticação/autorização real.
3. **Histórico de movimentação incorreto**: ao editar um produto (PUT), o código reaproveita o método `salvarProduto`, que sempre cria um novo registro de "ENTRADA" — isso gera movimentações falsas mesmo quando você só corrige o nome ou a validade, sem alterar estoque.
4. **Campo `quantidadeMinima` morto**: existe no modelo `Produto`, mas nunca é usado nem enviado pelo frontend; o alerta de "produtos acabando" usa um limite fixo (`<= 2`) no código, ignorando esse campo.
5. **Tratamento de erro fraco**: exceções como "estoque insuficiente" ou "produto não encontrado" são `RuntimeException` genéricas, sem `@ExceptionHandler` — o frontend recebe erro 500 sem mensagem amigável, e o `fetch` no React não trata falhas (sem `.catch`).
6. **CORS fixo**: liberado só para `http://localhost:5173`, quebra se o frontend rodar em outra porta/domínio (ex: produção).
7. **Pacote enviado com bloat**: o zip inclui a pasta `node_modules` e `target/` compilado, que deveriam estar no `.gitignore` e não fazem parte do código-fonte.
8. **Testes**: só existe o teste padrão gerado pelo Spring Initializr (`contextLoads`), sem nenhuma cobertura real.