# BancoDigitalAPI

API REST desenvolvida em Java utilizando Spring Boot, Spring Data JPA e banco de dados H2 para gerenciamento de contas bancárias.

## Objetivo

Permitir o cadastro e gerenciamento de contas bancárias através de endpoints REST.

## Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven

## Estrutura do Projeto

```
com.bancodigitalapi
│
├── config
├── controller
├── model
├── repository
├── service
└── BancoDigitalApiApplication
```

## Funcionalidades

- Criar conta bancária
- Listar todas as contas
- Buscar conta por ID
- Realizar depósito
- Realizar saque
- Ativar ou desativar conta

## Banco de Dados

O projeto utiliza o banco H2 em memória.

Acesso ao console:

http://localhost:8080/h2

Configurações:

- JDBC URL: jdbc:h2:mem:meubanco
- User: sa
- Password: (em branco)

## Endpoints

### Criar Conta

POST

```
http://localhost:8080/contas
```

Body:

```json
{
  "numeroConta": "2001",
  "nomeTitular": "Carlos Souza",
  "ativa": true
}
```

### Listar Todas as Contas

GET

```
http://localhost:8080/contas
```

### Buscar Conta por ID

GET

```
http://localhost:8080/contas/1
```

### Depositar

PUT

```
http://localhost:8080/contas/1/depositar
```

Body:

```json
{
  "valor": 1000
}
```

### Sacar

PUT

```
http://localhost:8080/contas/1/sacar
```

Body:

```json
{
  "valor": 300
}
```

### Alterar Status

PUT

```
http://localhost:8080/contas/1/status?ativa=false
```

## Dados de Teste

O projeto utiliza CommandLineRunner para inserir contas automaticamente na inicialização.

## Autor

Julia Ferreira