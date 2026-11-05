# Sistema en Gestión

Plataforma académica orientada a conectar agricultores del Valle del Cauca con comerciantes urbanos, facilitando el registro de productores, fincas, publicación y consulta de productos agrícolas.

## Tecnologías

- Java 17
- Spring Boot 3.5.5
- Spring Web, Spring Data JPA y Bean Validation
- PostgreSQL
- H2 para pruebas
- JUnit 5, Mockito y MockMvc
- Maven Wrapper, Checkstyle y JaCoCo
- GitHub Actions

## Arquitectura

El backend se organiza en capas:

- `controller`: endpoints REST y manejo de errores.
- `service`: reglas de aplicación.
- `repository`: acceso a datos mediante Spring Data JPA.
- `model`: entidades persistentes.
- `strategy`: cálculo intercambiable de comisiones por municipio.

## Requisitos

- JDK 17.
- PostgreSQL 15 o superior (se ha trabajado con PostgreSQL 18).
- Git.

## Configuración local

1. Crear la base de datos PostgreSQL `sistema_gestion`.
2. Definir la variable de entorno `DB_PASSWORD` con la contraseña del usuario de base de datos. No guardar esa contraseña en Git.
3. En Windows PowerShell, desde la carpeta del proyecto:

```powershell
$secure = Read-Host "Contraseña de PostgreSQL" -AsSecureString
$BSTR = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
$env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($BSTR)
[Runtime.InteropServices.Marshal]::ZeroFreeBSTR($BSTR)
.\mvnw.cmd clean verify
```

En Linux/macOS:

```bash
export DB_PASSWORD='tu_clave_local'
./mvnw clean verify
```

Las pruebas usan H2 en memoria mediante `src/test/resources/application.properties`; no necesitan conectarse a PostgreSQL.

## Ejecutar

```powershell
.\mvnw.cmd spring-boot:run
```

API local: `http://localhost:8080`.

## Endpoints principales

- `POST /api/agricultores`
- `GET /api/agricultores`
- `GET /api/agricultores/{id}`
- `POST /api/agricultores/{agricultorId}/fincas`
- `GET /api/agricultores/{agricultorId}/fincas`
- `POST /api/productos/finca/{fincaId}`
- `GET /api/productos?municipio=Cali&categoria=Frutas`

Ver [`API.md`](API.md) para ejemplos JSON.

## Calidad

```powershell
.\mvnw.cmd clean verify
```

El comando ejecuta validación de estilo, pruebas y verificación JaCoCo. El umbral configurado es 60 % para líneas y ramas; solo se considera cumplido cuando la ejecución local o de CI lo confirma. Reporte: `target/site/jacoco/index.html`.

## Documentación

- [`docs/HU-01-ISO-29148.md`](docs/HU-01-ISO-29148.md): especificación de HU-01.
- [`docs/ERD-3NF.md`](docs/ERD-3NF.md): modelo y normalización.
- [`docs/diagrams.md`](docs/diagrams.md): componentes, despliegue, secuencia y wireframe.
- [`database/schema.sql`](database/schema.sql): esquema PostgreSQL.
- [`docs/sprint-2-planning.md`](docs/sprint-2-planning.md)
- [`docs/sprint-2-review.md`](docs/sprint-2-review.md)
- [`docs/sprint-2-retrospective.md`](docs/sprint-2-retrospective.md)
- [`docs/scrumban-board.md`](docs/scrumban-board.md)

## GitHub

Repositorio remoto configurado: https://github.com/ESNEIDERG-ING/SISTEMA-EN-GESTION-

El workflow de integración continua se encuentra en `.github/workflows/ci.yml`. Después de subir los cambios, revisar la pestaña **Actions** y configurar las reglas de protección de `main` desde GitHub.

## Integrante

- Esneider Gonzalez

## Estado de evidencias

Las ejecuciones reales de Maven, la cobertura final, el estado verde de GitHub Actions, el tablero GitHub Projects y las capturas de evidencia deben generarse desde la cuenta y el equipo. No se incluyen resultados simulados.
