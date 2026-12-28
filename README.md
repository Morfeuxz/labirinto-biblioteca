# Labirinto Biblioteca

API REST para gerenciamento de uma biblioteca: acervo de livros, usuários e empréstimos.
Projeto de estudo e portfólio de back end com Java e Spring Boot.

> 🚧 **Em desenvolvimento.** Hoje o projeto tem a entidade `Livro` e a camada de acesso a dados. Os endpoints REST ainda não foram implementados.

## Tecnologias

- Java 25
- Spring Boot 4.2 (Web MVC, Data JPA, Validation)
- H2 (banco em memória)
- Maven

## Como executar

Pré-requisito: JDK 25 ou superior. O Maven já vem no projeto pelo wrapper.

```bash
git clone https://github.com/Morfeuxz/labirinto-biblioteca.git
cd labirinto-biblioteca
./mvnw spring-boot:run
```

No Windows (PowerShell ou CMD), use `.\mvnw.cmd` no lugar de `./mvnw`.

Para rodar os testes:

```bash
./mvnw clean test
```

### Console do H2

Com a aplicação rodando, acesse <http://localhost:8080/h2-console>:

| Campo    | Valor                    |
|----------|--------------------------|
| JDBC URL | `jdbc:h2:mem:biblioteca` |
| Usuário  | `sa`                     |
| Senha    | *(vazia)*                |

O banco fica em memória: os dados são perdidos quando a aplicação para.

## Estrutura atual

```
src/main/java/br/com/morfeu
├── LabirintoBibliotecaApplication.java
├── model
│   └── Livro.java
└── repository
    └── LivroRepository.java
```

## Modelo de domínio planejado

- **Livro:** título, ISBN, ano de publicação, editora e quantidade disponível *(implementado)*
- **Autor:** relacionamento N:N com Livro
- **Usuário:** leitor ou bibliotecário
- **Empréstimo:** liga um usuário a um livro, com datas e multa

### Regras de negócio planejadas

- Não emprestar livro indisponível
- Não emprestar para usuário com multa pendente
- Não emprestar dois exemplares do mesmo livro ao mesmo usuário
- Impedir que dois usuários peguem o último exemplar ao mesmo tempo
- Limitar a quantidade de empréstimos simultâneos por usuário

## Roteiro

- [x] Modelagem do domínio
- [x] Setup do projeto
- [x] Entidade `Livro`
- [ ] Repository e carga inicial de dados *(em andamento)*
- [ ] CRUD REST de livros
- [ ] DTOs, validação e tratamento de erros
- [ ] Autores, usuários, empréstimos e regras de negócio
- [ ] PostgreSQL e testes
- [ ] Segurança com JWT
- [ ] Docker e deploy

## Autor

[Morfeu](https://github.com/Morfeuxz)
