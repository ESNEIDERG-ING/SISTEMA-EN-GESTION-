# Diagramas de secuencia UML — Sistema en Gestión

## 1. Registro de agricultor

Este flujo representa el registro de un agricultor mediante la API REST.

```mermaid
sequenceDiagram
    actor Usuario
    participant API as AgricultorController
    participant Servicio as AgricultorService
    participant Repo as AgricultorRepository
    participant DB as PostgreSQL

    Usuario->>API: POST /api/agricultores
    API->>API: Validar datos recibidos
    API->>Servicio: registrar(agricultor)
    Servicio->>Repo: save(agricultor)
    Repo->>DB: INSERT agricultores
    DB-->>Repo: Registro guardado
    Repo-->>Servicio: Agricultor registrado
    Servicio-->>API: Agricultor registrado
    API-->>Usuario: HTTP 201 Created
```

## 2. Publicación de producto

Este flujo representa la publicación de un producto asociado a una finca existente.

```mermaid
sequenceDiagram
    actor Usuario
    participant API as ProductoController
    participant Servicio as ProductoService
    participant FincaRepo as FincaRepository
    participant ProductoRepo as ProductoRepository
    participant DB as PostgreSQL

    Usuario->>API: POST /api/productos/finca/{fincaId}
    API->>Servicio: publicar(fincaId, producto)
    Servicio->>FincaRepo: findById(fincaId)
    FincaRepo->>DB: SELECT finca
    DB-->>FincaRepo: Datos de finca
    FincaRepo-->>Servicio: Finca encontrada
    Servicio->>Servicio: Asociar finca y municipio
    Servicio->>ProductoRepo: save(producto)
    ProductoRepo->>DB: INSERT productos
    DB-->>ProductoRepo: Producto guardado
    ProductoRepo-->>Servicio: Producto registrado
    Servicio-->>API: Producto registrado
    API-->>Usuario: Respuesta HTTP
```

## 3. Consulta y filtrado de productos

Este flujo representa la consulta de productos mediante los filtros opcionales de municipio y categoría.

```mermaid
sequenceDiagram
    actor Usuario
    participant API as ProductoController
    participant Servicio as ProductoService
    participant Repo as ProductoRepository
    participant DB as PostgreSQL

    Usuario->>API: GET /api/productos?municipio=Cali&categoria=Frutas
    API->>Servicio: listar(municipio, categoria)

    alt Municipio y categoría informados
        Servicio->>Repo: findByMunicipioAndCategoria(...)
        Repo->>DB: SELECT con ambos filtros
    else Solo municipio
        Servicio->>Repo: findByMunicipio(...)
        Repo->>DB: SELECT por municipio
    else Solo categoría
        Servicio->>Repo: findByCategoria(...)
        Repo->>DB: SELECT por categoría
    else Sin filtros
        Servicio->>Repo: findAll()
        Repo->>DB: SELECT todos los productos
    end

    DB-->>Repo: Lista de productos
    Repo-->>Servicio: Resultados
    Servicio-->>API: Lista de productos
    API-->>Usuario: HTTP 200 OK + JSON
```

**Nota:** Los diagramas representan los flujos previstos según la estructura de controladores, servicios y repositorios del proyecto. Las respuestas y operaciones deben verificarse contra la implementación real.