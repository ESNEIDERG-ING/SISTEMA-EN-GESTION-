# Sprint 2 — Planificación

## Objetivo

Fortalecer la base técnica de Sistema en Gestión implementando persistencia de agricultores, fincas y productos, una API REST consultable, validaciones, pruebas automatizadas, principios SOLID y un patrón de diseño.

## Alcance técnico propuesto

| Elemento | Resultado esperado | Estimación |
|---|---|---:|
| HU-01 Registro de agricultores | API validada y persistencia | 5 SP |
| HU-12 Registro de fincas | Relación agricultor-finca | 5 SP |
| HU-02 Publicación de productos | Producto asociado a finca | 5 SP |
| HU-04 Filtros | Búsqueda por municipio y categoría | 3 SP |
| Calidad técnica | Pruebas, CI y documentación | 3 SP |
| **Total propuesto** | | **21 SP** |

La estimación debe ajustarse a la capacidad real del equipo y al tablero aprobado.

## Tareas

1. Revisar el modelo de datos y el script SQL.
2. Implementar entidades JPA y relaciones.
3. Implementar repositorios, servicios y controladores.
4. Aplicar validaciones y manejo uniforme de errores.
5. Aplicar inyección por constructor y responsabilidades separadas.
6. Implementar Strategy para el cálculo de comisión municipal.
7. Crear pruebas JUnit 5, Mockito y MockMvc.
8. Configurar Checkstyle, JaCoCo y GitHub Actions.
9. Actualizar diagramas y documentación.

## Criterios de aceptación del incremento

- Los endpoints principales responden con códigos HTTP coherentes.
- Las entradas inválidas se rechazan.
- Las relaciones se persisten con claves foráneas.
- Las pruebas automatizadas se ejecutan en CI.
- El reporte JaCoCo se genera y se revisa frente a la meta de cobertura del curso.

## Riesgos e impedimentos

La conexión de PostgreSQL depende de variables de entorno correctamente configuradas. La cobertura mínima depende de la ejecución real de las pruebas; no se considera alcanzada hasta que JaCoCo genere el reporte y confirme los porcentajes.
