# Diagrama de componentes UML — Sistema en Gestión

## 1. Componentes principales

El sistema está organizado en capas para separar la presentación, las reglas de negocio, el acceso a datos y la persistencia.

```mermaid
flowchart TB
    CLIENTE["Cliente REST / Usuario"]

    subgraph PRESENTACION["Capa de presentación"]
        AC["AgricultorController"]
        FC["FincaController"]
        PC["ProductoController"]
        EH["ApiExceptionHandler"]
    end

    subgraph NEGOCIO["Capa de servicios y reglas de negocio"]
        AS["AgricultorService"]
        FS["FincaService"]
        PS["ProductoService"]
        CS["CalculoComisionService"]
        STR["ComisionStrategy"]
        MS["ComisionMunicipalStrategy"]
    end

    subgraph DATOS["Capa de acceso a datos"]
        AR["AgricultorRepository"]
        FR["FincaRepository"]
        PR["ProductoRepository"]
    end

    DB[("Base de datos PostgreSQL")]

    CLIENTE --> AC
    CLIENTE --> FC
    CLIENTE --> PC

    AC --> AS
    FC --> FS
    PC --> PS

    AS --> AR
    FS --> AR
    FS --> FR
    PS --> FR
    PS --> PR

    CS --> STR
    MS -.->|"implementa"| STR

    AR --> DB
    FR --> DB
    PR --> DB
```

## 2. Descripción de los componentes

- **Controladores REST:** reciben solicitudes HTTP y entregan respuestas al cliente.
- **Servicios:** ejecutan las operaciones y reglas de negocio.
- **Repositorios:** permiten consultar y guardar información mediante Spring Data JPA.
- **Estrategia de comisiones:** permite separar el cálculo de comisiones de acuerdo con la estrategia municipal implementada.
- **PostgreSQL:** almacena los datos persistentes del sistema.
- **ApiExceptionHandler:** centraliza el manejo de errores de la API.

## 3. Beneficios de la arquitectura

- Separación de responsabilidades.
- Menor acoplamiento entre capas.
- Facilidad de mantenimiento y pruebas.
- Posibilidad de extender las reglas de negocio mediante estrategias.