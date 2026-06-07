# API REST de Gestión Bancaria

API REST desarrollada con **Spring Boot** para la gestión de clientes, cuentas bancarias y transacciones. Incluye operaciones CRUD completas, validación de datos, manejo centralizado de errores y documentación interactiva con Swagger/OpenAPI.

## 🧩 Descripción

El proyecto modela el núcleo de un sistema bancario con tres entidades relacionadas:

- **Clientes**, cada uno con sus datos identificativos (nombre, email y DNI únicos).
- **Cuentas bancarias** asociadas a un cliente, con número de cuenta único, tipo y saldo.
- **Transacciones** entre una cuenta de origen y una de destino, con importe, fecha y concepto.

La aplicación expone una API REST organizada por capas (controladores, servicios, repositorios) y devuelve los códigos de estado HTTP adecuados en cada operación.

## 🛠️ Tecnologías

![Java](https://img.shields.io/badge/Java-007396?style=flat&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=flat&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat&logo=apachemaven&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=flat&logo=swagger&logoColor=black)

- **Java + Spring Boot** — framework principal
- **Spring Web** — construcción de la API REST
- **Spring Data JPA** — persistencia y acceso a datos
- **MySQL** — base de datos relacional
- **Bean Validation** (`@Valid`) — validación de los datos de entrada
- **springdoc-openapi (Swagger UI)** — documentación interactiva de la API
- **Maven** — gestión de dependencias y construcción

## 🏗️ Arquitectura

El código sigue una arquitectura por capas con separación de responsabilidades:

```
controllers/   → reciben las peticiones HTTP y devuelven las respuestas
services/      → contienen la lógica de negocio
repositories/  → acceso a la base de datos (Spring Data JPA)
models/        → entidades JPA
dto/           → objetos de transferencia de datos para la entrada
exceptions/    → manejo centralizado de errores (GlobalExceptionHandler)
```

El manejo de errores está centralizado con un `@RestControllerAdvice`, con excepciones propias (`ResourceNotFoundException`, `BusinessException`) que devuelven respuestas de error coherentes.

## 📡 Endpoints principales

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/clientes` | Listar todos los clientes |
| GET | `/api/clientes/{id}` | Obtener un cliente por su ID |
| POST | `/api/clientes` | Crear un cliente |
| PUT | `/api/clientes/{id}` | Actualizar un cliente |
| DELETE | `/api/clientes/{id}` | Eliminar un cliente |
| GET | `/api/cuenta` | Listar todas las cuentas |
| GET | `/api/cuenta/{id}` | Obtener una cuenta por su ID |
| POST | `/api/cuenta` | Crear una cuenta |
| PUT | `/api/cuenta/{id}` | Actualizar una cuenta |
| DELETE | `/api/cuenta/{id}` | Eliminar una cuenta |
| GET | `/api/transacciones` | Listar todas las transacciones |
| GET | `/api/transacciones/{id}` | Obtener una transacción por su ID |
| POST | `/api/transacciones` | Realizar una transacción |
| DELETE | `/api/transacciones/{id}` | Eliminar una transacción |

Con la aplicación en marcha, la documentación interactiva está disponible en:
`http://localhost:8080/swagger-ui.html`

## ▶️ Cómo ejecutarlo

**Requisitos:** Java 17+, Maven y MySQL.

1. Clona el repositorio:
   ```bash
   git clone https://github.com/Cope7/api-banco.git
   cd api-banco/banco
   ```
2. Crea una base de datos en MySQL (por ejemplo, `banco`).
3. Configura tus credenciales en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/banco
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_contraseña
   spring.jpa.hibernate.ddl-auto=update
   ```
4. Arranca la aplicación:
   ```bash
   ./mvnw spring-boot:run
   ```

## 👤 Autor

**Sergio Cope Cazorla** — Desarrollador Junior
[GitHub](https://github.com/Cope7) · [LinkedIn](https://www.linkedin.com/in/sergio-cope-cazorla)
