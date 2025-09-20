# Simple Schedule

Esse é uma API de agendamento simples em Spring Boot. O objetivo é criar um CRUD básico para atender os problemas de prestadores de serviço que precisam registrar clientes e dias de prestação de serviço. Dessa forma, é possível gerenciar os dias disponíveis para agendamento sem depender de anotações manuais ou soluções existentes, muitas vezes complexas, não atendem de forma prática à necessidade do prestador de serviço.

## Rotas

### Rotas de agendamento

| Método | Endpoint                | Descrição                                                      |
| ------ | ----------------------- | -------------------------------------------------------------- |
| GET    | `v1/api/schedules/`     | Retorna todos os agendamentos (mock response).                 |
| GET    | `v1/api/schedules/{id}` | Retorna um agendamento específico pelo ID (mock response).     |
| POST   | `v1/api/schedules/`     | Cria um novo agendamento (retorna o payload enviado).          |
| PATCH  | `v1/api/schedules/{id}` | Atualiza um agendamento existente (retorna o payload enviado). |

### Rotas de cliente

| Método | Endpoint             | Descrição                                              |
| ------ | -------------------- | ------------------------------------------------------ |
| GET    | `v1/api/client/`     | Retorna todos os clientes (mock response).             |
| GET    | `v1/api/client/{id}` | Retorna um cliente específico pelo ID (mock response). |
| POST   | `v1/api/client/`     | Cria um novo cliente (retorna o payload enviado).      |
