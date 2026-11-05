# Modelo entidad-relación y normalización (3FN)

## Entidades y relaciones

```mermaid
erDiagram
    AGRICULTORES ||--o{ FINCAS : posee
    FINCAS ||--o{ PRODUCTOS : origina

    AGRICULTORES {
        bigint id PK
        varchar nombres
        varchar apellidos
        varchar identificacion UK
        varchar correo UK
        varchar telefono
    }
    FINCAS {
        bigint id PK
        varchar nombre
        varchar municipio
        varchar vereda
        decimal hectareas
        bigint agricultor_id FK
    }
    PRODUCTOS {
        bigint id PK
        varchar nombre
        varchar categoria
        varchar municipio
        decimal cantidad_disponible
        decimal precio_por_unidad
        bigint finca_id FK
    }
```

## Reglas de normalización

- **1FN:** cada atributo almacena un valor atómico; no se guardan listas de fincas ni productos en una columna.
- **2FN:** las entidades usan una clave primaria simple; cada atributo no clave depende de la totalidad de su clave.
- **3FN:** los datos propios del agricultor se almacenan en AGRICULTORES; los datos de ubicación de cada finca en FINCAS; los atributos comerciales del producto en PRODUCTOS. No se duplican nombres ni teléfonos del agricultor en las fincas o productos. Las relaciones se expresan mediante claves foráneas.

El script ejecutable está en `database/schema.sql`.
