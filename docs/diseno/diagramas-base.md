# Índice de diagramas y arquitectura — Sistema en Gestión

Este documento reúne las referencias a los diagramas de diseño y arquitectura del proyecto.

## 1. Arquitectura del sistema

La aplicación utiliza una arquitectura por capas basada en Spring Boot y Java 17.

Flujo general:

Cliente REST → Controladores → Servicios → Repositorios → PostgreSQL.

Consulta la descripción completa en:

- `arquitectura-mvc-4-capas.md`

## 2. Diagramas UML

| Diagrama | Archivo |
|---|---|
| Modelo entidad-relación y normalización 3FN | `DER-3FN.md` |
| Componentes UML | `componentes-uml.md` |
| Despliegue físico UML | `despliegue-uml.md` |
| Secuencias UML (3) | `secuencia-uml.md` |
| Colaboración o comunicación UML (2) | `colaboracion-uml.md` |
| Wireframes de interfaz | `wireframes.md` |

## 3. Procesos representados

Los diagramas de secuencia documentan:

1. Registro de agricultor.
2. Publicación de producto asociado a una finca.
3. Consulta y filtrado de productos.

Los diagramas de colaboración documentan:

1. Registro de agricultor.
2. Publicación de producto.

## 4. Tecnologías representadas

- Java 17.
- Spring Boot 3.5.5.
- Spring Data JPA.
- API REST.
- PostgreSQL.
- Maven.
- GitHub Actions para integración continua.
- JaCoCo para medición de cobertura de pruebas.

## 5. Consideraciones

Los diagramas documentan la arquitectura y los procesos del sistema. Deben mantenerse sincronizados con el código fuente.

El workflow de GitHub Actions ejecuta validaciones, compilación y pruebas automatizadas. No se debe considerar como despliegue automático a producción.

Los wireframes representan propuestas de interfaz y no deben presentarse como capturas de funcionalidades implementadas.