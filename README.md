# E-commerce em Java

![Java 17](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Em desenvolvimento](https://img.shields.io/badge/Status-Em_desenvolvimento-2563EB?style=flat-square)

Este é um projeto de estudo que estou construindo para praticar desenvolvimento backend com Java e Spring Boot.

Comecei pela modelagem de um e-commerce: clientes, endereços, produtos, categorias, pedidos, itens de pedido e pagamentos.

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
