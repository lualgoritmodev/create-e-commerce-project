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
