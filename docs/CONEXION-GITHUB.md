# Conectar y publicar los cambios en GitHub

El repositorio ya tiene configurado el remoto `origin`:

`https://github.com/ESNEIDERG-ING/SISTEMA-EN-GESTION-.git`

## Pasos

1. Descomprimir el ZIP preparado.
2. Copiar el contenido de la carpeta `SISTEMA-EN-GESTION-` sobre la carpeta local del proyecto, conservando la carpeta `.git` que ya existe en el proyecto local. Si se utiliza la copia del ZIP que incluye `.git`, abrir esa carpeta como repositorio independiente.
3. Abrir PowerShell en la raíz donde está `pom.xml`.
4. Confirmar el remoto con `git remote -v`.
5. Publicar los cambios:

```powershell
git add .
git commit -m "feat: completa base del segundo corte"
git push -u origin main
```

6. Si Git solicita autenticación, iniciar sesión con Git Credential Manager o el método oficial de autenticación de GitHub. No pegar contraseñas ni tokens en el código.
7. En GitHub, abrir **Actions** y revisar la ejecución `CI - Sistema en Gestion`.

## GitHub Projects y protección de ramas

Estas tareas requieren permisos en la cuenta y no se pueden activar desde un archivo local:

- Crear un GitHub Project y vincular el repositorio.
- Configurar columnas Product Backlog, Ready, In Progress, Code Review y Done.
- Aplicar WIP 3 para In Progress y WIP 2 para Code Review.
- En Settings → Branches, crear una regla para `main` que requiera Pull Request y comprobaciones de estado después de que el workflow haya ejecutado correctamente.

No se debe marcar una ejecución como exitosa hasta que GitHub Actions muestre el resultado verde.
