# API REST — Sistema en Gestión

Base local: `http://localhost:8080`

| Método | Ruta | Descripción | Respuesta esperada |
|---|---|---|---|
| POST | `/api/agricultores` | Registrar agricultor | 201 |
| GET | `/api/agricultores` | Listar agricultores | 200 |
| GET | `/api/agricultores/{id}` | Consultar agricultor | 200 / 404 |
| POST | `/api/agricultores/{id}/fincas` | Registrar finca de agricultor | 201 |
| GET | `/api/agricultores/{id}/fincas` | Listar fincas del agricultor | 200 |
| POST | `/api/productos/finca/{fincaId}` | Publicar producto desde finca | 201 |
| GET | `/api/productos` | Listar productos | 200 |
| GET | `/api/productos?municipio=Cali&categoria=Frutas` | Filtrar productos | 200 |

## Ejemplo: crear agricultor

```json
{
  "nombres": "Carlos",
  "apellidos": "Ramirez",
  "identificacion": "123456789",
  "correo": "carlos@example.com",
  "telefono": "3001234567"
}
```

## Ejemplo: registrar finca

```json
{
  "nombre": "Finca La Esperanza",
  "municipio": "Palmira",
  "vereda": "La Torre",
  "hectareas": 4.5
}
```

La finca se asocia al agricultor indicado en la URL. No se debe enviar el objeto agricultor en el JSON.

## Ejemplo: publicar producto

```json
{
  "nombre": "Tomate chonto",
  "categoria": "Hortalizas",
  "municipio": "Palmira",
  "cantidadDisponible": 150,
  "precioPorUnidad": 2500
}
```

El servicio toma el municipio de la finca asociada y guarda la relación.

## Errores

- `400 Bad Request`: datos que no cumplen validaciones.
- `404 Not Found`: agricultor o finca inexistente.
- `500 Internal Server Error`: error inesperado no controlado.
