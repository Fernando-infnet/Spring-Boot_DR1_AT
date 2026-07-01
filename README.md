# Clínica - Spring Boot

Aplicação Spring Boot para gerenciamento médico.

## 🚀 Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.9+
- PostgreSQL 16 (ou Docker)

### Execução Local

1. **Configurar banco de dados PostgreSQL:**
```bash
createdb clinica
```

2. **Configurar variáveis de ambiente:**
```bash
export DB_URL=jdbc:postgresql://localhost:5432/clinica
export DB_USERNAME=postgres
export DB_PASSWORD=postgres
```

3. **Executar a aplicação:**
```bash
mvn spring-boot:run
```

4. **Acessar a aplicação:**
- API: `http://localhost:8080`
- Health: `http://localhost:8080/actuator/health`

### Execução com Docker

1. **Construir e executar com docker-compose:**
```bash
docker compose up --build
```

2. **A aplicação estará disponível em:**
- API: `http://localhost:8080`
- PostgreSQL: `localhost:5432`

3. **Parar a aplicação:**
```bash
docker compose down
```

## 📚 Endpoints da API

### Pacientes

#### Cadastrar Paciente
```http
POST /pacientes
Content-Type: application/json

{
  "nome": "Ana Paula Monteiro",
  "cpf": "70234567890",
  "dataNascimento": "1987-11-23",
  "telefone": "11987654321"
}
```

#### Buscar Paciente por ID
```http
GET /pacientes/{id}
```

#### Listar Todos os Pacientes
```http
GET /pacientes
```

#### Remover Paciente
```http
DELETE /pacientes/{id}
```

### Médicos

#### Cadastrar Médico
```http
POST /medicos
Content-Type: application/json

{
  "nome": "Dra. Laura Mendes",
  "crm": "CRM-45678",
  "especialidade": "Dermatologia"
}
```

#### Listar Médicos
```http
GET /medicos
```

### Consultas

#### Cadastrar Consulta
```http
POST /consultas
Content-Type: application/json

{
  "dataConsulta": "2026-08-12T10:30:00",
  "observacoes": "Reavaliação de tratamento dermatológico",
  "pacienteId": 1,
  "medicoId": 2
}
```

#### Médicos mais atendidos
```http
GET /consultas/medicos-mais-atendidos
```

Resposta esperada:
```json
[
  {
    "nome": "Dr. Guilherme Alves",
    "especialidade": "Clínica Geral",
    "consultasRealizadas": 8
  },
  {
    "nome": "Dra. Patrícia Farias",
    "especialidade": "Neurologia",
    "consultasRealizadas": 5
  }
]
```

### Health Check
```http
GET /actuator/health
```

## 🧪 Testes

### Executar todos os testes
```bash
mvn test
```

### Executar apenas testes unitários
```bash
mvn test -Dtest=*ServiceTest
```

### Executar apenas testes de integração
```bash
mvn test -Dtest=*IntegrationTest
```

### Gerar relatório de cobertura
```bash
mvn clean test jacoco:report
```

## 📊 Configurações

### application.properties (produção)
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/clinica
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
management.endpoints.web.exposure.include=health
```

### application-test.properties (testes)
- Banco H2 em memória
- DDL automático com `create-drop`
- Perfil ativo: `test`

## 📝 Notas importantes

1. A classe `DataLoader` carrega automaticamente 2 médicos e 2 pacientes quando a aplicação inicia.
2. Os campos obrigatórios são validados com `@NotBlank` e `@NotNull`.
3. `ApiExceptionHandler` trata erros de validação e entidade não encontrada.
4. Operações de escrita usam `@Transactional` para preservar a consistência.
5. `@JsonIgnore` evita loops infinitos nas respostas JSON.

## 🔐 Segurança

- Validação de entrada em todos os endpoints
- Tratamento centralizado de exceções
- Isolamento dos testes com perfil separado
- Uso de variáveis de ambiente para credenciais sensíveis

## 📦 Build e deploy

### Compilar o projeto
```bash
mvn clean compile
```

### Empacotar a aplicação
```bash
mvn clean package
```

### Gerar JAR executável
```bash
mvn clean package -DskipTests
```

### Executar o JAR
```bash
java -jar target/clinica-0.0.1-SNAPSHOT.jar
```
