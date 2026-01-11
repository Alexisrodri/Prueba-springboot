
## Requisitos

- Java 17+
- Maven 3.6+
- Oracle Database 11g+

## Instalación

1. Configurar base de datos:
Editar `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:XE
spring.datasource.username=system
spring.datasource.password=Oracle123
jwt.secret=tu-secret-key-aqui-cambiar-en-produccion
jwt.expiration=86400000
server.port=8080
```

2. Ejecutar scripts SQL para crear tablas:
Los scripts se encuentran en `scripts/create-schema.sql`

## Ejecución

### Opción 1: Maven Wrapper (Recomendado)

**Windows:**
```bash
.\mvnw.cmd spring-boot:run
```

### Opción 2: Maven instalado

```bash
mvn clean install
mvn spring-boot:run
```

El servidor se ejecutará en: `http://localhost:8080`

## Endpoints

### Autenticación

**POST /autenticacion/login**
- Body: `{ "usuario": "VERIS", "clave": "PRUEBAS123" }`
- Retorna: Bearer token

### Pacientes

**POST /pacientes** (Requiere autenticación)
- Crear nuevo paciente

**PUT /pacientes/{idPaciente}** (Requiere autenticación)
- Modificar paciente existente

**DELETE /pacientes/{idPaciente}** (Requiere autenticación)
- Inactivar paciente lógicamente

**GET /pacientes/{idPaciente}** (Requiere autenticación)
- Obtener paciente por ID

**GET /pacientes** (Requiere autenticación)
- Buscar pacientes con filtros opcionales
- Query params: `numeroIdentificacion`, `nombreCompleto`, `email`, `estado`, `page`, `pageSize`

### Health Check

**GET /health**
- Verificar que la API está funcionando

## Estructura de Respuesta

Todas las respuestas siguen el formato:
```json
{
  "status": true/false, 
  "data": {},
  "message": "Mensaje descriptivo",
  "errors": [],
  "pagination": {
    "page": 1,
    "pageSize": 10,
    "totalItems": 100,
    "totalPages": 10
  }
}
```
