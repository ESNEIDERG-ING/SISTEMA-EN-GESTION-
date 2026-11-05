# Arquitectura MVC en cuatro capas

## 1. Presentación
Los controladores REST reciben solicitudes HTTP y coordinan la respuesta.
Clases: AgricultorController, FincaController y ProductoController.

## 2. Servicio y dominio
Los servicios concentran las operaciones y reglas de negocio.
Clases: AgricultorService, FincaService y ProductoService.
Las operaciones transaccionales se gestionan mediante Spring.

## 3. Acceso a datos
Los repositorios extienden JpaRepository para consultar y persistir entidades.
Clases: AgricultorRepository, FincaRepository y ProductoRepository.

## 4. Persistencia
PostgreSQL almacena agricultores, fincas y productos. El modelo físico se define
en database/schema.sql.

## Flujo
Cliente HTTP -> Controller -> Service -> Repository -> PostgreSQL.

La respuesta retorna por las mismas capas hacia el cliente.
