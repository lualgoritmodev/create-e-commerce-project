# E-commerce reativo em Java

![Java 17](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Em desenvolvimento](https://img.shields.io/badge/Status-Em_desenvolvimento-2563EB?style=flat-square)

Este é meu projeto de estudo de backend com Java e Spring Boot. Na branch `feature/webflux-r2dbc`, uso arquitetura hexagonal para separar as regras do catálogo da API HTTP e da persistência.

## O que está implementado

- **Catálogo:** categorias e produtos têm controladores HTTP e adaptadores de persistência.
- **Domínio:** a modelagem inclui clientes, endereços, produtos, categorias, pedidos, itens de pedido e pagamentos, além dos estados de pedidos e pagamentos.
- **Testes:** o repositório inclui testes do serviço de categorias, do domínio e de objetos de valor.

O catálogo já tem fluxos implementados, mas o e-commerce ainda não é uma API de compras completa. A branch `main` registra a etapa inicial de modelagem; este README descreve a branch reativa.

## Arquitetura

A aplicação é um **monólito**: há uma única aplicação Spring Boot com PostgreSQL como dependência externa, sem microsserviços. A arquitetura hexagonal organiza as dependências dentro dessa aplicação:

| Parte | Responsabilidade |
| --- | --- |
| Domínio | `domain/model` reúne os modelos; `domain/valueobject` concentra regras de valores como `Money`, `Cpf`, `EmailAddress` e `CategoryName`. |
| Porta de entrada | `CategoryUseCase` define as operações de categoria que o adaptador HTTP pode acionar. |
| Portas de saída | `CategoryRepository` e `ProductRepository` definem os contratos de persistência usados pela aplicação. |
| Adaptadores de entrada | Os controladores de categoria e produto recebem requisições HTTP com Spring WebFlux. |
| Adaptadores de saída | Os adaptadores R2DBC implementam os contratos de persistência e acessam o PostgreSQL. |

Por exemplo, o `CategoryController` chama o caso de uso pela porta de entrada. O caso de uso depende do contrato de repositório, não da implementação R2DBC. Assim, as regras podem ser testadas sem subir a API ou o banco.

## Tecnologias

Java 17, Spring Boot, Spring WebFlux/Reactor, Spring Data R2DBC, PostgreSQL, Flyway, Jakarta Validation, Lombok, Maven e JUnit.

## Executar localmente

O [módulo da aplicação](./projeto-estudo-ecommerce) contém o `pom.xml`, o Maven Wrapper, o `compose.yml` e as pastas `src/main` e `src/test`.

1. Tenha o JDK 17 e Docker com Docker Compose. Entre na pasta `projeto-estudo-ecommerce`.
2. Configure `POSTGRES_DB`, `POSTGRES_USER` e `POSTGRES_PASSWORD` no ambiente do terminal, com valores locais. Use os mesmos valores ao iniciar o banco e a aplicação.
3. Suba o PostgreSQL com `docker compose up -d`.
4. Inicie a aplicação com `sh mvnw spring-boot:run` no Linux/macOS ou `.\mvnw.cmd spring-boot:run` no PowerShell.

## Exemplo de uso do catálogo

Com a aplicação e o PostgreSQL rodando localmente, envie uma requisição para cadastrar uma categoria:

```bash
curl -i http://localhost:8080/v1/categories \
  -H 'Content-Type: application/json' \
  -d '{"name":"Eletrônicos"}'
```

Em caso de sucesso, a API retorna `201 Created`. O cabeçalho `Location` aponta para a categoria criada. O corpo esperado tem este formato, com um UUID gerado a cada cadastro:

```json
{
  "id": "c4b3855b-57b4-48b6-a066-77c1cadf8619",
  "name": "Eletrônicos",
  "isEnabled": true
}
```

Para consultar a categoria, faça um `GET` na URL retornada em `Location`. Para listar as categorias ativas, use `GET /v1/categories/enabled`. O exemplo foi conferido pelo controlador e pelos DTOs da branch reativa.

## Autor

[Luciano Nascimento](https://github.com/lualgoritmodev) — desenvolvedor backend, com foco em Java e Kotlin.
