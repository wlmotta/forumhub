# Forumhub

Projeto Challenge: Sistema de Fórum com autenticação JWT, integração com MySQL e documentação OpenAPI.

## Sumário

- [Descrição](#descrição)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Como Executar o Projeto](#como-executar-o-projeto)
- [Configuração do Banco de Dados](#configuração-do-banco-de-dados)
- [Testando com Insomnia](#testando-com-insomnia)
- [Endpoints Principais](#endpoints-principais)
- [Documentação da API](#documentação-da-api)
- [Scripts Flyway](#scripts-flyway)
- [Licença](#licença)

---

## Descrição

O **Forumhub** é uma API REST desenvolvida com Spring Boot para gerenciamento de tópicos, cursos e usuários em um sistema de fórum. Possui autenticação JWT, controle de acesso, migrações Flyway, integração com MySQL e documentação via Swagger/OpenAPI.

---

## Tecnologias Utilizadas

- **Java 24**
- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **Spring Security**
- **Flyway**
- **MySQL**
- **Lombok**
- **JWT (java-jwt)**
- **OpenAPI/Swagger (springdoc-openapi)**
- **IntelliJ IDEA Community Edition 2024.3.5**
- **Insomnia**
- **MySQL Workbench 8.0 CE**

---

## Como Executar o Projeto

1. **Clone o repositório**

   ```bash
   git clone https://github.com/seu-usuario/forumhub.git
   cd forumhub
   ```

2. **Configure o banco MySQL**

    - Crie um banco chamado `forumhub` no MySQL Workbench.
    - Defina usuário e senha conforme o arquivo `application.properties`.

3. **Configure variáveis de ambiente (opcional)**

    - O segredo JWT pode ser definido via variável: `JWT_SECRET`.

4. **Execute o projeto**

   ```bash
   ./mvnw spring-boot:run
   ```
   ou
   ```bash
   mvn spring-boot:run
   ```

---

## Configuração do Banco de Dados

O projeto utiliza o Flyway para versionamento do banco de dados. As migrações estão em `src/main/resources/db/migration`.

- `V1__create-tables.sql`: Criação das tabelas principais (`usuarios`, `cursos`, `topicos`)
- `V2__insert-default-user.sql`: Insere usuário admin padrão (`admin@email.com`)

---

## Testando com Insomnia

Exemplos de requisições (Insomnia):

- **GET Listar Usuário:** `GET http://localhost:8080/usuarios/1`
- **POST Registrar Usuário:** `POST http://localhost:8080/usuarios`
- **GET Listar Cursos:** `GET http://localhost:8080/cursos`
- **POST Registrar Curso:** `POST http://localhost:8080/cursos`
- **PUT Atualizar Curso:** `PUT http://localhost:8080/cursos/1`
- **DELETE Deletar Curso:** `DELETE http://localhost:8080/cursos/1`
- **GET Listar Tópicos:** `GET http://localhost:8080/topicos`
- **POST Registrar Tópico:** `POST http://localhost:8080/topicos`
- **PUT Atualizar Tópico:** `PUT http://localhost:8080/topicos/1`
- **DELETE Deletar Tópico:** `DELETE http://localhost:8080/topicos/1`
- **POST Autenticação:** `POST http://localhost:8080/login`

> **Observação:** Algumas rotas exigem autenticação JWT. Após realizar login, envie o token no header:
> ```
> Authorization: Bearer {seu_token_jwt}
> ```

---

## Endpoints Principais

- **Usuários**
    - `POST /usuarios` — Registrar usuário
    - `GET /usuarios/{id}` — Detalhar usuário (Admin)
    - `GET /usuarios/me` — Dados do usuário autenticado

- **Cursos**
    - `GET /cursos` — Listar cursos
    - `POST /cursos` — Cadastrar curso (Admin)
    - `PUT /cursos/{id}` — Atualizar curso (Admin)
    - `DELETE /cursos/{id}` — Remover curso (Admin)

- **Tópicos**
    - `GET /topicos` — Listar tópicos (com paginação)
    - `POST /topicos` — Cadastrar tópico
    - `PUT /topicos/{id}` — Atualizar tópico (autor ou admin)
    - `DELETE /topicos/{id}` — Remover tópico (autor ou admin)

- **Autenticação**
    - `POST /login` — Autenticar e obter token JWT

---

## Documentação da API

Acesse a documentação interativa em:

```
http://localhost:8080/swagger-ui.html
```
ou
```
http://localhost:8080/swagger-ui/
```

---

## Scripts Flyway

- Todas as alterações de banco de dados são controladas por scripts na pasta `src/main/resources/db/migration`.
- Para gerar uma senha hash, utilize o método `PasswordGenerator` incluído no projeto.

---

## Licença

Este projeto é educacional, parte do Challenge Alura. Licença a definir.

---

> Dúvidas ou sugestões? Abra uma issue!
