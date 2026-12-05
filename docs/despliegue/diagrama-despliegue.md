# Diagrama de despliegue físico — Sistema en Gestión

## 1. Descripción

El diagrama representa la distribución física de los componentes
principales del Sistema en Gestión y su comunicación.

## 2. Diagrama UML

```mermaid
flowchart TB
    U["Dispositivo del usuario<br/>Navegador web"]

    subgraph APP["Nodo 1 — Servidor de aplicaciones"]
        JVM["Java 17"]
        SB["Spring Boot 3.5.5"]
        API["Controladores REST"]
        SEC["Spring Security + JWT"]
        SRV["Servicios de negocio y Strategy"]
        REP["Spring Data JPA"]

        JVM --> SB
        SB --> API
        SB --> SEC
        SB --> SRV
        SRV --> REP
    end

    subgraph DB["Nodo 2 — Servidor de base de datos"]
        PG["PostgreSQL 18"]
        SC["Base de datos sistema_gestion"]
        FLY["Flyway — Migraciones SQL"]

        PG --> SC
        FLY --> SC
    end

    U -->|"HTTP / HTTPS — API REST"| API
    API --> SEC
    REP -->|"JDBC"| PG