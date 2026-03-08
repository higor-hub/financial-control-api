# Financial Control API

API REST desenvolvida com **Java + Spring Boot** para gerenciamento de transações financeiras.

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Swagger / OpenAPI

## Funcionalidades

- Criar transações
- Listar transações
- Calcular saldo total
- Resumo financeiro

## Endpoints

### Criar transação

POST /transactions

```json
{
  "description": "Salário",
  "amount": 5000,
  "type": "INCOME"
}