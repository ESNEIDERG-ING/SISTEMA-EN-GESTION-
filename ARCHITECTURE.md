# Arquitectura — Sistema en Gestión

## Estilo arquitectónico

Backend monolítico modular organizado por capas, exponiendo una API REST JSON.

## Capas

1. **Controller:** recibe HTTP, valida payloads y delega.
2. **Service:** coordina casos de uso y transacciones.
3. **Repository:** abstrae persistencia mediante Spring Data JPA.
4. **Model:** representa entidades y relaciones.
5. **Strategy:** encapsula variaciones del cálculo de comisión.

## Modelo de dominio

- Agricultor 1:N Finca.
- Finca 1:N Producto.

## Principios SOLID aplicados

- **S — Responsabilidad única:** controladores atienden HTTP; servicios contienen casos de uso; repositorios persisten.
- **O — Abierto/cerrado:** la lógica de cálculo se encapsula detrás de `ComisionStrategy` para permitir nuevas estrategias sin modificar consumidores.
- **L — Sustitución de Liskov:** las implementaciones concretas de `ComisionStrategy` deben respetar el contrato de cálculo.
- **I — Segregación de interfaces:** `ComisionStrategy` expone una operación pequeña y específica.
- **D — Inversión de dependencias:** los servicios reciben sus dependencias por constructor y no crean repositorios manualmente.

## Patrón GoF: Strategy

`ComisionStrategy` define el contrato del cálculo. `ComisionMunicipalStrategy` implementa tasas de ejemplo por municipio. `CalculoComisionService` delega el cálculo a la estrategia. Las tasas son demostrativas y deben ser aprobadas por el negocio antes de producción.

## Persistencia

PostgreSQL en ejecución normal y H2 en pruebas. El esquema de referencia está en `database/schema.sql`; Hibernate usa `ddl-auto=update` en desarrollo local.

## Seguridad y decisiones pendientes

- No se ha implementado autenticación/autorización.
- Las credenciales se reciben por variable de entorno.
- Antes de producción se deben agregar migraciones versionadas, manejo de duplicados con respuesta HTTP específica, auditoría, paginación y políticas de acceso.
