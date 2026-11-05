# Diagramas de arquitectura y diseño

## Componentes

```mermaid
flowchart LR
    UI[Cliente web / consumidor API] --> C[Controladores REST]
    C --> S[Servicios de aplicación]
    S --> R[Repositorios Spring Data JPA]
    R --> DB[(PostgreSQL)]
    S --> ST[Strategy: comisión municipal]
```

## Despliegue

```mermaid
flowchart TB
    browser[Cliente navegador] -->|HTTPS / JSON| app[Servidor Spring Boot Java 17]
    app -->|JDBC / JPA| db[(PostgreSQL)]
    ci[GitHub Actions] -->|Maven build y pruebas| app
```

## Secuencia — registro de agricultor

```mermaid
sequenceDiagram
    actor Agricultor
    participant API as AgricultorController
    participant Servicio as AgricultorService
    participant Repo as AgricultorRepository
    participant DB as PostgreSQL
    Agricultor->>API: POST /api/agricultores
    API->>API: Validar campos
    API->>Servicio: registrar(datos)
    Servicio->>Repo: save(agricultor)
    Repo->>DB: INSERT agricultores
    DB-->>Repo: registro e ID
    Repo-->>Servicio: Agricultor
    Servicio-->>API: Agricultor
    API-->>Agricultor: HTTP 201 + JSON
```

## Wireframe textual

```text
+-----------------------------------------------------+
| SISTEMA EN GESTION                    Inicio | Login |
+-----------------------------------------------------+
| Registro de agricultor                              |
| Nombres:       [____________________________]       |
| Apellidos:     [____________________________]       |
| Identificacion:[____________________________]       |
| Correo:        [____________________________]       |
| Telefono:      [____________________________]       |
|                                                     |
|                         [ Registrar agricultor ]    |
+-----------------------------------------------------+
| Productos | Municipio | Categoria | Buscar          |
+-----------------------------------------------------+
```
