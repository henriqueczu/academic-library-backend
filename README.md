# Biblioteca Online - Backend

API Spring Boot para uma biblioteca universitaria com autenticacao simples, reserva de livros, catalogo publico e area administrativa.

## Stack

- Java 21
- Spring Boot
- Maven Wrapper
- Dados em memoria por enquanto
- Preparado para migrar para MySQL depois

## Como rodar

Use um JDK 21.

```powershell
$env:JAVA_HOME='C:\Program Files\Java\jdk-21'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
.\mvnw.cmd spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Logins de exemplo

- Admin: `admin@faculdade.edu` / `admin123`
- Aluno: `ana@faculdade.edu` / `aluno123`
- Aluno: `joao@faculdade.edu` / `aluno123`

## Endpoints principais

- `POST /api/auth/login`
- `GET /api/auth/me`
- `GET /api/books`
- `GET /api/books/categories`
- `POST /api/reservations`
- `GET /api/reservations/my`
- `PATCH /api/reservations/{id}/cancel`
- `GET /api/admin/dashboard`
- `GET /api/admin/reservations`
- `GET /api/admin/users`
- `POST /api/admin/books`
- `PUT /api/admin/books/{id}`
- `DELETE /api/admin/books/{id}`

## MySQL depois

O arquivo `src/main/resources/application-mysql.yml.example` tem um exemplo de configuracao. Quando for migrar, adicione Spring Data JPA e MySQL Connector ao `pom.xml`, crie entidades/repositories em `infrastructure/persistence`, e ative o profile `mysql`.
