# Diagramas de colaboración UML — Sistema en Gestión

Los siguientes diagramas de comunicación representan cómo interactúan los objetos del sistema para ejecutar operaciones principales.

## 1. Registro de agricultor

Representa la colaboración entre el usuario, el controlador REST, el servicio, el repositorio y la base de datos.

```mermaid
flowchart TB
    U["1. Usuario"]
    C["2. AgricultorController"]
    S["3. AgricultorService"]
    R["4. AgricultorRepository"]
    DB[("5. PostgreSQL")]

    U -->|"1.1 Envía datos del agricultor"| C
    C -->|"1.2 Solicita registrar agricultor"| S
    S -->|"1.3 Guarda agricultor"| R
    R -->|"1.4 Ejecuta INSERT"| DB
    DB -->|"1.5 Confirma registro"| R
    R -->|"1.6 Retorna agricultor guardado"| S
    S -->|"1.7 Retorna resultado"| C
    C -->|"1.8 Responde HTTP 201"| U
```

**Descripción:** El usuario envía los datos del agricultor. El controlador recibe la solicitud, el servicio coordina el registro y el repositorio persiste la información en PostgreSQL. Finalmente, el sistema devuelve la respuesta al usuario.

## 2. Publicación de producto

Representa la colaboración entre el usuario, el controlador, el servicio de productos, los repositorios y PostgreSQL.

```mermaid
flowchart TB
    U["1. Usuario"]
    C["2. ProductoController"]
    S["3. ProductoService"]
    FR["4. FincaRepository"]
    PR["5. ProductoRepository"]
    DB[("6. PostgreSQL")]

    U -->|"1.1 Envía producto y fincaId"| C
    C -->|"1.2 Solicita publicar producto"| S
    S -->|"1.3 Busca finca por ID"| FR
    FR -->|"1.4 Consulta finca"| DB
    DB -->|"1.5 Retorna datos de finca"| FR
    FR -->|"1.6 Entrega finca encontrada"| S
    S -.->|"Si no existe: lanza NotFoundException"| C
    C -.->|"Responde HTTP 404"| U
    S -->|"1.7 Asocia finca y municipio al producto"| S
    S -->|"1.8 Solicita guardar producto"| PR
    PR -->|"1.9 Inserta producto"| DB
    DB -->|"1.10 Confirma registro"| PR
    PR -->|"1.11 Retorna producto guardado"| S
    S -->|"1.12 Devuelve resultado"| C
    C -->|"1.13 Responde al usuario"| U
```

**Descripción:** El usuario solicita publicar un producto asociado a una finca. El servicio verifica que la finca exista, relaciona el producto con ella y solicita al repositorio guardar la información en PostgreSQL.

## Convenciones

- Los números identifican el orden de los mensajes.
- Los participantes representan objetos o componentes que colaboran.
- Las flechas representan mensajes o solicitudes entre participantes.
- PostgreSQL representa el sistema de persistencia de datos.