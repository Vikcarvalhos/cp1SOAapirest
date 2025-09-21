# Loja Online -- API REST

## 📌 Requisitos

-   Java 17\
-   Maven 3.9+\
-   Spring Boot 4.0.0-SNAPSHOT\
-   H2 Database (em memória)\
-   Swagger (springdoc-openapi)

------------------------------------------------------------------------

## 🚀 Como executar

### Clonar o projeto

``` bash
git clone https://github.com/seu-repositorio/lojavirtualcp1.git
cd lojavirtualcp1
```

### Rodar com Maven

``` bash
mvn spring-boot:run
```

O servidor iniciará em:\
👉 <http://localhost:8080>

------------------------------------------------------------------------

## 📖 Swagger UI

Após rodar o projeto, acesse:\
👉 <http://localhost:8080/swagger-ui.html>

A documentação interativa da API estará disponível lá.

------------------------------------------------------------------------

## 🗂️ Endpoints principais

### Clientes (`/clientes`)

-   **GET /clientes** → lista paginada (filtros opcionais: nome, email)\
-   **GET /clientes/{id}** → detalhe por ID\
-   **POST /clientes** → cria cliente\
-   **PUT /clientes/{id}** → atualiza cliente\
-   **DELETE /clientes/{id}** → exclui cliente

### Produtos (`/produtos`)

-   **GET /produtos** → lista (filtros opcionais: categoria, ativo)\
-   **GET /produtos/{id}** → detalhe por ID\
-   **POST /produtos** → cria produto\
-   **PUT /produtos/{id}** → atualiza produto\
-   **DELETE /produtos/{id}** → exclui produto

------------------------------------------------------------------------

## 📝 Exemplos de chamadas `curl`

### Criar Cliente

**CMD (Windows):**

``` cmd
curl -X POST http://localhost:8080/clientes -H "Content-Type: application/json" -d "{\"nome\":\"Maria Oliveira\",\"email\":\"maria@email.com\",\"documento\":\"789\"}"
```

**PowerShell (Windows) / Linux / macOS:**

``` bash
curl -X POST http://localhost:8080/clientes -H "Content-Type: application/json" -d '{"nome":"Maria Oliveira","email":"maria@email.com","documento":"789"}'
```

### Listar Clientes

``` bash
curl http://localhost:8080/clientes
```

### Buscar Cliente por ID

``` bash
curl http://localhost:8080/clientes/1
```

### Atualizar Cliente

``` bash
curl -X PUT http://localhost:8080/clientes/1 -H "Content-Type: application/json" -d '{"nome":"Maria Atualizada","email":"maria@email.com","documento":"789"}'
```

### Excluir Cliente

``` bash
curl -X DELETE http://localhost:8080/clientes/1
```

### Criar Produto

``` bash
curl -X POST http://localhost:8080/produtos -H "Content-Type: application/json" -d '{"nome":"Teclado Mecânico","preco":250.0,"categoria":"Acessórios","descricao":"Switch Blue","ativo":true}'
```

### Listar Produtos

``` bash
curl http://localhost:8080/produtos
```

------------------------------------------------------------------------

## 🧪 Dados de teste iniciais (`data.sql`)

Ao iniciar, já existem registros:

**Clientes** - Ana Silva -- `ana@email.com` -- documento `123`\
- Carlos Souza -- `carlos@email.com` -- documento `456`

**Produtos** - Notebook -- R\$ 3500,00 -- categoria `Informática`\
- Mouse -- R\$ 120,00 -- categoria `Acessórios`

------------------------------------------------------------------------

## 👨‍💻 Integrantes

-   Diana Letícia de Souza Inocencio -- **RM553562**\
-   João Viktor Carvalho de Souza -- **RM552613**\
-   Lucas Reis Diniz -- **RM552838**\
-   Thiago Araújo Vieira -- **RM553477**\
-   Victor Augusto Pereira dos Santos -- **RM553518**\
-   Vitor de Moura Nascimento -- **RM553806**

------------------------------------------------------------------------

## 📌 Observações

-   Projeto utiliza **H2 em memória**, não precisa configurar banco.\
-   Seeds de dados já carregados no `data.sql`.\
-   API segue arquitetura em camadas (Controller → Service → Repository)
    com DTOs e validações.\
-   Tratamento de erros centralizado em `GlobalExceptionHandler`.
