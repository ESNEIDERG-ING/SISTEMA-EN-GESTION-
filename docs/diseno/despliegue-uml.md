# Diagrama de despliegue UML — Sistema en Gestión

## 1. Arquitectura física

El sistema utiliza una arquitectura cliente-servidor. La aplicación está desarrollada con Spring Boot sobre Java 17 y utiliza PostgreSQL como sistema de persistencia.

```mermaid
flowchart TB
    subgraph Cliente["Nodo cliente"]
        PC["Computador o dispositivo"]
        NAV["Navegador o consumidor REST"]
        PC --> NAV
    end

    subgraph Aplicacion["Nodo servidor de aplicación"]
        JAVA["Java 17"]
        SPRING["Spring Boot 3.5.5"]
        TOMCAT["Servidor embebido Tomcat - Puerto 8080"]
        API["API REST - Controladores"]
        JAVA --> SPRING
        SPRING --> TOMCAT
        TOMCAT --> API
    end

    subgraph Persistencia["Nodo de base de datos"]
        DB["PostgreSQL - Puerto 5432"]
        TABLAS[("Agricultores, Fincas y Productos")]
        DB --> TABLAS
    end

    NAV -->|"HTTP / JSON"| API
    API -->|"JDBC / JPA"| DB
```

## 2. Descripción de los nodos

- **Cliente:** computador o dispositivo que consume los servicios mediante un navegador o cliente REST.
- **Servidor de aplicación:** ejecuta el proyecto Spring Boot con Java 17 y el servidor embebido Tomcat, que atiende las solicitudes HTTP.
- **Servidor de base de datos:** PostgreSQL almacena la información de agricultores, fincas y productos.
- **Comunicación:** el cliente intercambia información en formato JSON con la API REST. La aplicación accede a PostgreSQL mediante JDBC y JPA.

## 3. Integración continua

El proyecto utiliza GitHub Actions para ejecutar el proceso de integración continua (CI).

```mermaid
flowchart LR
    DEV["Desarrollador"] -->|"Push al repositorio"| GH["GitHub"]
    GH --> CI["GitHub Actions"]
    CI --> JAVA["Configurar Java 17"]
    JAVA --> BUILD["Maven clean verify"]
    BUILD --> TEST["Pruebas y Checkstyle"]
    TEST --> REPORT["Reporte JaCoCo"]
```

**Nota:** El flujo de GitHub Actions representa compilación, validación y pruebas automatizadas. No representa un despliegue automático a producción. La infraestructura de producción debe documentarse cuando exista y se encuentre configurada.