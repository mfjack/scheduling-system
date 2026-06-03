# Scheduling System

API REST para gerenciamento de agendamentos desenvolvida com Java 21, Spring Boot, Spring Data JPA e banco de dados H2/PostgreSQL.

---

## 🎯 Funcionalidades

* CRUD completo de agendamentos
* Validação de datas e períodos
* Detecção automática de conflitos de horário
* Controle de status dos agendamentos
* Arquitetura em camadas
* DTOs para entrada e saída de dados
* Persistência com Spring Data JPA

---

## 🛠️ Tecnologias

* Java 21
* Spring Boot
* Spring Data JPA
* Jakarta Validation
* Maven
* H2 Database
* PostgreSQL

---

## 🚀 Instalação e Execução

### Pré-requisitos

```bash
java -version
mvn -version
```

* Java 21+
* Maven 3.9+

### Clone o projeto

```bash
git clone https://github.com/mfjack/scheduling-system.git
cd scheduling-system
```

### Compile

```bash
mvn clean install
```

### Execute

```bash
mvn spring-boot:run
```

Ou:

```bash
java -jar target/scheduling-system-0.0.1-SNAPSHOT.jar
```

A aplicação estará disponível em:

```text
http://localhost:8080
```

---

## 📁 Estrutura do Projeto

```text
src/main/java/com/example/scheduling_system
├── controller
├── service
├── repository
├── model
├── dto
├── mapper
└── SchedulingSystemApplication
```

### Camadas

| Camada     | Responsabilidade                |
| ---------- | ------------------------------- |
| Controller | Receber requisições HTTP        |
| Service    | Regras de negócio               |
| Repository | Persistência de dados           |
| Model      | Entidades JPA                   |
| DTO        | Comunicação entre API e cliente |
| Mapper     | Conversão Entity ↔ DTO          |

---

## 🏗️ Arquitetura

```text
Client
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
Database
```

---

## 🔌 Endpoints

### Listar agendamentos

```http
GET /scheduling
```

### Buscar por ID

```http
GET /scheduling/{id}
```

### Criar agendamento

```http
POST /scheduling
```

### Atualizar agendamento

```http
PUT /scheduling/{id}
```

### Cancelar agendamento

```http
PUT /scheduling/{id}/cancel
```

### Concluir agendamento

```http
PUT /scheduling/{id}/complete
```

---

## 📄 Exemplo de Criação

### Request

```json
{
  "title": "Reunião",
  "description": "Planejamento",
  "startDate": "2026-06-05T10:00:00",
  "endDate": "2026-06-05T11:00:00",
  "user": "joao"
}
```

### Response

```json
{
  "id": 1,
  "title": "Reunião",
  "description": "Planejamento",
  "startDate": "2026-06-05T10:00:00",
  "endDate": "2026-06-05T11:00:00",
  "status": "AGENDADO",
  "user": "joao"
}
```

---

## ✅ Validações

| Campo       | Regra                              |
| ----------- | ---------------------------------- |
| title       | Obrigatório, máximo 120 caracteres |
| description | Opcional, máximo 4000 caracteres   |
| startDate   | Obrigatório                        |
| endDate     | Obrigatório                        |
| user        | Obrigatório, máximo 80 caracteres  |

---

## 📌 Regras de Negócio

### Período válido

```text
startDate < endDate
```

Caso contrário:

```text
Data início deve ser antes da data fim.
```

### Conflito de horários

Não permite agendamentos sobrepostos para o mesmo usuário.

```text
Já existe um agendamento nesse período.
```

### Fluxo de Status

```text
AGENDADO
   ├──> CANCELADO
   └──> CONCLUIDO
```

Após alterado, o status não retorna para AGENDADO.

---

## 🔒 Tratamento de Erros

Exemplo:

```json
{
  "timestamp": "2026-06-03T01:20:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Já existe um agendamento nesse período.",
  "path": "/scheduling"
}
```

---

## 🗄️ Banco de Dados

### Tabela

```sql
CREATE TABLE tb_scheduling (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(120) NOT NULL,
    description TEXT,
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP NOT NULL,
    "user" VARCHAR(80) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
```

### Índice

```sql
CREATE INDEX idx_ag_user_start_end
ON tb_scheduling ("user", start_date, end_date);
```

---

## ⚙️ Configuração

### H2

```properties
spring.datasource.url=jdbc:h2:mem:scheduling-system
spring.h2.console.enabled=true
```

Console:

```text
http://localhost:8080/h2-console
```

### PostgreSQL

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/scheduling_db
spring.datasource.username=postgres
spring.datasource.password=password
```

---

## 👤 Autor

**Marlon Ferreira da Silva**

GitHub: https://github.com/mfjack

---

## 📄 Licença

Projeto licenciado sob a licença MIT.
