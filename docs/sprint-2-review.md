# Sprint 2 — Revisión

## Objetivo de la revisión

Presentar el incremento técnico preparado para el segundo corte y contrastarlo con los criterios de aceptación definidos en la planificación.

## Elementos incorporados al repositorio de trabajo

- Entidades JPA para agricultores, fincas y productos.
- Repositorios Spring Data JPA.
- Servicios para registro, consulta, publicación y filtrado.
- Controladores REST para agricultores, fincas y productos.
- Validación de entradas y manejador de errores REST.
- Estrategia de cálculo de comisión municipal.
- Pruebas unitarias con JUnit 5 y Mockito y pruebas de controlador con MockMvc.
- Script SQL, modelo ERD, diagramas y flujo CI.

## Verificación pendiente antes de declarar el incremento aceptado

| Verificación | Evidencia requerida | Estado |
|---|---|---|
| Compilación Maven | Salida `BUILD SUCCESS` | Pendiente de ejecutar en entorno del equipo |
| Pruebas | Reporte Surefire | Pendiente de ejecutar |
| Checkstyle | Validación CI sin infracciones | Pendiente de ejecutar |
| Cobertura | `target/site/jacoco/index.html` y umbral exigido | Pendiente de medir |
| GitHub Actions | Ejecución verde del workflow | Pendiente de conectar y ejecutar |
| Tablero Scrumban | URL y captura del tablero real | Pendiente de configurar |

## Conclusión

El repositorio contiene una base de implementación y documentación para el incremento. La aceptación definitiva del Sprint requiere ejecutar las verificaciones pendientes y adjuntar evidencias reales. No se declara como aprobado aquello que todavía no haya sido ejecutado.
