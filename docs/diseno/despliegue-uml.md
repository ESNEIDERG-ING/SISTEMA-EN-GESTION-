# Diagrama de despliegue UML

```mermaid
flowchart LR
    C["Dispositivo cliente<br/>Navegador HTTP/JSON"]
    S["Servidor de aplicación<br/>Spring Boot - Java 17<br/>Tomcat - Puerto 8080"]
    DB[("Servidor PostgreSQL<br/>Puerto 5432")]
    C -->|"HTTP / JSON"| S
    S -->|"JDBC"| DB
```

## Nodos
- Cliente: dispositivo con navegador y conexión HTTP.
- Aplicación: servicio Spring Boot ejecutado sobre Java 17 y servidor embebido Tomcat.
- Persistencia: PostgreSQL, puerto 5432.
