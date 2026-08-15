# Frontend — Módulo de Seguridad y Autenticación (React + TypeScript)

## Requisitos
- Node.js 18+

## Cómo correrlo
```bash
cd frontend
npm install
npm run dev
```
Queda disponible en `http://localhost:5173`. Asegúrense de que el backend esté corriendo en `http://localhost:8080` (o cambien `VITE_API_URL` en un archivo `.env`).

## Estructura

```
src/
├── pages/              # Una carpeta por pantalla del sistema
│   ├── Login/
│   ├── Consola/
│   ├── Perfil/
│   ├── CambioPassword/
│   ├── RecuperarPassword/
│   ├── Empresas/ Sucursales/ Generos/ EstatusUsuario/
│   ├── Roles/ Modulos/ Menus/ Opciones/
│   ├── Usuarios/
│   └── AsignarOpcionesRol/   # Cuadrícula de permisos (sección 9.10)
├── components/
│   ├── layout/          # ProtectedRoute, y futuros: Navbar, Sidebar del menú dinámico
│   └── common/           # Componentes reutilizables (tablas, modales, etc. - por crear)
├── services/            # Un archivo por entidad, todos usan createCrudService (Axios)
├── context/              # AuthContext: sesión, token JWT, login/logout
├── routes/                # AppRoutes: todas las rutas de la app
└── types/                 # Interfaces TypeScript que reflejan las entidades del backend
```

## Qué falta implementar (marcado con `// TODO` en el código)
- Formularios de alta/edición reales en cada página CRUD (hoy solo listan datos en una tabla genérica).
- Menú de navegación dinámico en `Consola.tsx`, construido a partir de `/api/role-opcion` según el rol autenticado.
- Ocultar/deshabilitar botones según los permisos (Alta/Baja/Cambio/Imprimir/Exportar) de cada Opción.
- Pantallas de `Perfil`, `CambioPassword` y `RecuperarPassword` (hoy son placeholders).
- Interceptor de Axios para manejar token vencido (401) y redirigir a login.
- ComboBox dependiente Empresa → Sucursal en el formulario de Usuarios (filtrar por `empresa.id`).

## Convenciones
- Todas las llamadas a la API pasan por `services/api.ts`, que ya inyecta el JWT.
- Los servicios de catálogos (`empresaService`, `usuarioService`, etc.) usan la fábrica genérica `createCrudService<T>()`.
