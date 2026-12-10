# E-commerce reativo em Java

Estou desenvolvendo um e-commerce em Java com Spring Boot. Nesta branch, apliquei arquitetura hexagonal aos fluxos de catálogo e separei as regras do domínio da API HTTP e da persistência.

## Arquitetura hexagonal

| Parte | Onde está e o que faz |
| --- | --- |
| Domínio | `domain/model` reúne os modelos. `domain/valueobject` contém tipos que encapsulam regras de valores como `Money`, `Cpf`, `EmailAddress` e `CategoryName`. |
| Porta de entrada | `application/port/in/CategoryUseCase` define o contrato que o adaptador HTTP usa para acionar os casos de uso de categoria. |
| Portas de saída | `application/port/out/CategoryRepository` e `ProductRepository` definem os contratos de persistência usados pela aplicação. |
| Adaptadores de entrada | `infra/adapter/in/web` contém os controladores de categoria e produto. Spring WebFlux recebe as requisições e entrega as respostas HTTP. |
| Adaptadores de saída | `R2dbcCategoryRepositoryAdapter` e `R2dbcProductRepositoryAdapter` conectam os contratos ao PostgreSQL por meio do Spring Data R2DBC. |

No fluxo de categorias, a requisição passa pelo `CategoryController`, chega ao caso de uso e segue pela porta de persistência até o adaptador R2DBC. A separação permite testar as regras de negócio fora do HTTP e do banco. O repositório inclui testes do serviço de categorias, do domínio e de value objects.

## Escopo e execução

O código roda como uma aplicação Spring Boot, com PostgreSQL como dependência externa. O desenho é de uma aplicação única, sem divisão em microsserviços. WebFlux e R2DBC fornecem o fluxo reativo de HTTP e persistência, respectivamente. O catálogo já tem controladores e adaptadores de persistência. O e-commerce como um todo segue em desenvolvimento.

O módulo Maven fica em [`projeto-estudo-ecommerce/`](./projeto-estudo-ecommerce), que também contém o arquivo `compose.yml` do ambiente local.
