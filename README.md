# ✈️ AerolineaAPI

Backend RESTful para la gestión de una aerolínea. Permite administrar vuelos, pasajeros y reservas, aplicando arquitectura en capas, relaciones JPA, validaciones y documentación automática.

Este proyecto fue desarrollado como parte del módulo **Spring Boot** del programa **Generation Colombia - TIFC2DEV**.

---

## 🚀 Tecnologías Utilizadas

*   **Java 21**
*   **Spring Boot 3.x** (Web, Data JPA, Validation)
*   **PostgreSQL** (Base de datos relacional)
*   **Hibernate** (ORM)
*   **Maven** (Gestión de dependencias)
*   **Swagger / OpenAPI** (Documentación)

---

## 📦 Estructura del Proyecto

El proyecto sigue una arquitectura en capas separada por responsabilidades:

src/main/java/com/aerolinea/aerolineaapi/
│
├── model/              # Entidades JPA y Enums
│   ├── Vuelo.java
│   ├── Pasajero.java
│   ├── Reserva.java
│   ├── EstadoVuelo.java
│   └── ClaseAsiento.java
│
├── dto/                # Data Transfer Objects
│   ├── ReservaRequestDTO.java
│   └── ReservaResponseDTO.java
│
├── repository/         # Interfaces de acceso a datos
│   ├── VueloRepository.java
│   ├── PasajeroRepository.java
│   └── ReservaRepository.java
│
├── service/            # Lógica de negocio
│   ├── VueloService.java
│   ├── PasajeroService.java
│   └── ReservaService.java
│
└── controller/         # Endpoints REST
    ├── VueloController.java
    ├── PasajeroController.java
    └── ReservaController.java

---

## ⚙️ Configuración y Ejecución

### 1. Requisitos Previos
*   Java JDK 21 instalado.
*   PostgreSQL instalado y corriendo.
*   IDE (IntelliJ IDEA recomendado).

### 2. Base de Datos
Crea la base de datos en PostgreSQL antes de ejecutar la aplicación:

```sql
CREATE DATABASE aerolineaapi;
```

### 3. Configuración (`application.properties`)
Configura tus credenciales en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/aerolineaapi
spring.datasource.username=postgres
spring.datasource.password=tu_contraseña_aqui
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

### 4. Ejecución
Ejecuta el proyecto desde tu IDE corriendo la clase `AerolineaapiApplication.java`.

---

## 📝 Endpoints de la API

La API expone los siguientes endpoints bajo la URL base `http://localhost:8080`.

### Vuelos (`/vuelos`)

| Método | URL | Descripción | Código HTTP |
| :--- | :--- | :--- | :--- |
| `GET` | `/vuelos` | Lista todos los vuelos | 200 OK |
| `GET` | `/vuelos/{id}` | Obtiene un vuelo por ID | 200 OK / 404 |
| `POST` | `/vuelos` | Crea un nuevo vuelo | 201 Created |
| `PUT` | `/vuelos/{id}` | Actualiza un vuelo | 200 OK / 404 |
| `DELETE`| `/vuelos/{id}` | Elimina un vuelo | 204 No Content |

**Ejemplo JSON:**
```json
{
    "origen": "BOG",
    "destino": "MAD",
    "fechaHora": "2026-06-15T10:00:00",
    "estado": "PROGRAMADO"
}
```

### Pasajeros (`/pasajeros`)

Misma estructura CRUD que Vuelos.

**Ejemplo JSON:**
```json
{
    "nombre": "Juan",
    "apellido": "Pérez",
    "documento": "12345678",
    "email": "juan.perez@email.com"
}
```

### Reservas (`/reservas`)

| Método | URL | Descripción |
| :--- | :--- | :--- |
| `POST` | `/reservas` | Crea una reserva enviando IDs de pasajero y vuelo |

**Ejemplo JSON:**
```json
{
    "fechaReserva": "2026-06-15T11:00:00",
    "clase": "ECONOMICA",
    "pasajeroId": 1,
    "vueloId": 1
}
```

---

## 📚 Documentación Swagger

Una vez la aplicación esté corriendo, accede a la documentación interactiva en:

👉 **http://localhost:8080/swagger-ui.html**

---

## 👩‍💻 Autor

Desarrollado como parte del taller educativo de **Generation Colombia**.
