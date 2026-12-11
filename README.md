# E-commerce reativo em Java

![Java 17](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Em desenvolvimento](https://img.shields.io/badge/Status-Em_desenvolvimento-2563EB?style=flat-square)

Estou desenvolvendo um e-commerce em Java com Spring Boot. Nesta branch, apliquei arquitetura hexagonal aos fluxos de catálogo e separei as regras do domínio da API HTTP e da persistência.

Este é um projeto de estudo que estou construindo para praticar desenvolvimento backend com Java e Spring Boot.

Comecei pela modelagem de um e-commerce: clientes, endereços, produtos, categorias, pedidos, itens de pedido e pagamentos.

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

## Histórico da modelagem e da branch principal

### E-commerce em Java

## O que já está no repositório

- Estrutura inicial da aplicação com Spring Boot.
- Classes do domínio do e-commerce.
- Enumerações para representar os estados de pedidos e pagamentos.
- Configuração do projeto com Maven.

O projeto está na etapa de modelagem. As classes de domínio ainda não representam uma API de compras pronta para uso.

## Tecnologias

- Java 17.
- Spring Boot.
- Maven, com Maven Wrapper.
- Jakarta Persistence API.
- Jakarta Validation.
- Lombok.

## Arquitetura por branch

A branch [`feature/webflux-r2dbc`](https://github.com/lualgoritmodev/create-e-commerce-project/tree/feature/webflux-r2dbc) contém a implementação em andamento da arquitetura hexagonal, com value objects no domínio, portas de entrada e saída, adaptadores HTTP com WebFlux e persistência no PostgreSQL com R2DBC. Veja os detalhes no [README da branch reativa](https://github.com/lualgoritmodev/create-e-commerce-project/blob/feature/webflux-r2dbc/README.md).

### Estrutura da branch principal

O projeto está na etapa de modelagem. Hoje ele tem um único módulo Maven e uma única aplicação Spring Boot. O desenho atual é monolítico e não distribuído. Os modelos fazem parte da mesma aplicação, sem serviços separados para clientes, catálogo, pedidos ou pagamentos.

| Parte | O que existe no código |
| --- | --- |
| Inicialização | A classe `ProjetoEstudoEcommerceApplication` inicia a aplicação Spring Boot. |
| Modelo de negócio | O pacote `model` reúne clientes, endereços, produtos, categorias, pedidos, itens e pagamentos. |
| Estados e tipos | O pacote `model.utilenum` reúne valores como status de pedido e pagamento e formas de pagamento. |
| Persistência | Há anotações de Jakarta Persistence nos modelos. O starter Spring Data JPA está comentado no `pom.xml` e ainda não há repositórios de persistência. |
| API e testes | O projeto tem a dependência Spring MVC e um teste de carregamento do contexto. Os controladores e endpoints de negócio ainda não foram implementados. |

A branch principal registra a primeira etapa de modelagem. A separação entre domínio, casos de uso e infraestrutura está na branch reativa.

## Onde está o código

O projeto Maven fica na pasta [projeto-estudo-ecommerce](./projeto-estudo-ecommerce). Nela estão o arquivo `pom.xml`, o Maven Wrapper e as pastas `src/main` e `src/test`.

Os modelos ficam em `src/main/java/com/luciano/projeto/ecommerce/projeto_estudo_ecommerce/model`.

## Executar localmente

É necessário ter o JDK 17 e acesso à internet para baixar as dependências.

Depois de clonar o repositório, entre na pasta da aplicação:

```bash
cd projeto-estudo-ecommerce
```

No Linux ou macOS:

```bash
sh mvnw spring-boot:run
```

No Windows, pelo PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Esses são os comandos previstos pela estrutura Maven do projeto. A execução não foi validada nesta revisão da documentação.

## Autor

[Luciano Nascimento](https://github.com/lualgoritmodev) — desenvolvedor backend, com foco em Java e Kotlin.
