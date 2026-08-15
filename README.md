# Módulo de Seguridad y Autenticación de Usuarios
**Universidad Mariano Gálvez de Guatemala — Sistema de Información**

Entrega: Sábado 29/08/2026 · Presentación: Lunes 31/08/2026

## Estructura del repositorio

Este es un **monorepo**: un solo repositorio de GitHub con dos carpetas independientes.

```
proyecto-seguridad/
├── backend/     # API REST — Java 17 + Spring Boot 3 + MySQL
└── frontend/    # SPA — React + TypeScript + Vite + Bootstrap
```

### ¿Por qué monorepo y no dos repositorios separados?

Para un proyecto de equipo con fecha de entrega fija, un solo repositorio es más simple:
- Un solo link para compartir/entregar y un solo `git clone`.
- Los commits que tocan backend y frontend a la vez (ej. "agrego endpoint X y su pantalla") quedan juntos y son más fáciles de revisar.
- Cada carpeta sigue siendo 100% independiente: `backend/` tiene su propio `pom.xml` y `frontend/` su propio `package.json`. En Fase 2 pueden desplegar cada uno por separado en la nube sin cambiar nada de la estructura.

Solo tendría sentido separarlos en dos repos si fueran equipos de backend/frontend totalmente distintos con pipelines de CI/CD independientes — no es el caso de un proyecto de curso.

## Cómo correr el proyecto completo (Fase 1 — localhost)

1. **Base de datos:** crear el esquema y correr `Seguridad-SQL.sql` (script DDL/DML proporcionado por la cátedra).
2. **Backend:**
   ```bash
   cd backend
   # editar src/main/resources/application.properties con su usuario/password de MySQL
   mvn spring-boot:run
   ```
   Queda en `http://localhost:8080/api` (Swagger en `/swagger-ui.html`).
3. **Frontend:**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```
   Queda en `http://localhost:5173`.

Más detalle de cada parte en `backend/README.md` y `frontend/README.md`.

## Qué contiene este scaffold

- Las **11 tablas del modelo** (Empresa, Sucursal, Genero, StatusUsuario, Role, Modulo, Menu, Opcion, RoleOpcion, Usuario, BitacoraAcceso) como entidades JPA en el backend, con su Repository/Service/Controller.
- Autenticación con **JWT**, control de intentos fallidos y bloqueo de cuenta, y registro en bitácora (CU-001).
- Esqueleto de la matriz de permisos **RBAC** (`ROLE_OPCION`) con su endpoint y su pantalla en el frontend.
- Una carpeta por cada una de las **pantallas a entregar** listadas en el enunciado (sección "Pantallas a Entregar en el Proyecto"), tanto en `backend/controller` como en `frontend/src/pages`.

Es **estructura base**: los métodos de negocio, validaciones, formularios reales y la protección de rutas por permiso están marcados con `// TODO` para que el equipo los complete. Revisen los README de cada carpeta para el detalle de qué falta.

## Subir esto a GitHub

Desde la raíz del proyecto (`proyecto-seguridad/`):

```bash
git init
git add .
git commit -m "Estructura base: backend Spring Boot + frontend React"
git branch -M main
git remote add origin https://github.com/<su-usuario>/<su-repositorio>.git
git push -u origin main
```

Después, cada integrante del equipo clona el repo, y trabaja en su rama:
```bash
git clone https://github.com/<su-usuario>/<su-repositorio>.git
git checkout -b feature/nombre-de-la-tarea
```

## Equipo
- Equipo: _(completar)_
- Integrantes: _(completar)_
- Metodología: _(completar — Scrum, XP, etc.)_
