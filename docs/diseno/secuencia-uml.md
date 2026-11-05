# Diagrama de secuencia UML: publicación de producto

```mermaid
sequenceDiagram
    actor Usuario
    participant API as ProductoController
    participant Servicio as ProductoService
    participant FincaRepo as FincaRepository
    participant ProductoRepo as ProductoRepository
    Usuario->>API: POST /api/productos
    API->>Servicio: publicar(fincaId, producto)
    Servicio->>FincaRepo: findById(fincaId)
    FincaRepo-->>Servicio: Finca encontrada
    Servicio->>Servicio: Asociar finca y municipio
    Servicio->>ProductoRepo: save(producto)
    ProductoRepo-->>Servicio: Producto guardado
    Servicio-->>API: Producto
    API-->>Usuario: Respuesta HTTP
```
