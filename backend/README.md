# Backend — Módulo de Seguridad y Autenticación (Spring Boot)

## Requisitos
- Java 17+
- Maven 3.9+
- PostgreSQL 15+ (el equipo decidió PostgreSQL, no MySQL — driver y dialecto ya configurados en `pom.xml`/`application.properties`)

## Cómo correrlo
1. Crear la base de datos `proyectoanalisis` y correr el script `Seguridad-SQL-PostgreSQL.sql` (versión convertida a PostgreSQL del script de la cátedra).
2. Editar `src/main/resources/application.properties` con el usuario/password de tu PostgreSQL local.
3. Cambiar `app.jwt.secret` por un valor propio.
4. Ejecutar:
   ```bash
   mvn spring-boot:run
   ```
5. La API queda disponible en `http://localhost:8080/api`
6. Documentación interactiva (Swagger): `http://localhost:8080/swagger-ui.html`

## Estructura

```
src/main/java/com/umg/seguridad/
├── entity/         # Las 11 tablas del modelo: Empresa, Sucursal, Genero, StatusUsuario,
│                   # Role, Modulo, Menu, Opcion, RoleOpcion, Usuario, BitacoraAcceso
├── repository/     # Interfaces JpaRepository, una por entidad
├── service/        # Interfaces con las reglas de negocio (contienen TODOs a implementar)
│   └── impl/       # Implementaciones
├── controller/      # Endpoints REST (/api/...)
├── dto/
│   ├── request/    # Lo que llega del frontend (LoginRequest, CambioPasswordRequest, etc.)
│   └── response/   # Lo que se devuelve (LoginResponse, etc.)
├── security/       # JWT: JwtUtil, JwtAuthFilter, UserDetailsServiceImpl
├── config/         # SecurityConfig (CORS, filtros, BCrypt)
├── exception/      # Excepciones de negocio + manejador global
└── util/           # (vacío, para utilidades comunes)
```

## Qué falta implementar (marcado con `// TODO` en el código)
- Copiar campos en los métodos `update(...)` de cada Service (por ahora no actualizan nada).
- Validaciones de negocio e integridad referencial (ej. no borrar una Empresa con Sucursales).
- Mapear el ROL del usuario a un `GrantedAuthority` real y proteger endpoints con `@PreAuthorize` usando la matriz `ROLE_OPCION`.
- Poner en `Bloqueado` el `StatusUsuario` cuando se alcanzan los intentos fallidos (en `AuthServiceImpl`).
- Endpoints de cambio y recuperación de password en `AuthController` (los DTO ya existen).
- Generar automáticamente la matriz de permisos en blanco en `RoleOpcionServiceImpl` cuando un Rol/Módulo no tiene registros aún.

## Convenciones
- Todas las entidades usan **Lombok** (`@Data`) — no escriban getters/setters a mano.
- Los passwords se guardan con **BCrypt** (`PasswordEncoder`, inyectado en `SecurityConfig`), nunca en texto plano.
- Todos los endpoints de catálogo devuelven la entidad completa por ahora; si necesitan ocultar campos (ej. password), agreguen DTOs de respuesta específicos.
