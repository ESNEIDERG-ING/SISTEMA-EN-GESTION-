# Diagrama de componentes UML

```mermaid
flowchart TB
    subgraph Presentacion
      AC[AgricultorController]
      FC[FincaController]
      PC[ProductoController]
    end
    subgraph Servicios
      AS[AgricultorService]
      FS[FincaService]
      PS[ProductoService]
      CS[CalculoComisionService]
    end
    subgraph Repositorios
      AR[AgricultorRepository]
      FR[FincaRepository]
      PR[ProductoRepository]
    end
    DB[(PostgreSQL)]
    AC --> AS
    FC --> FS
    PC --> PS
    PS --> FR
    PS --> PR
    AS --> AR
    FS --> FR
    AR --> DB
    FR --> DB
    PR --> DB
    CS --> PS
```
