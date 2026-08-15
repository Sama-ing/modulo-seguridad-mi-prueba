/* =====================================================================
   Modulo de Seguridad y Autenticacion de Usuarios
   Etapa 1 - Script convertido de MySQL a PostgreSQL
   Universidad Mariano Galvez de Guatemala
   ===================================================================== */

DROP SCHEMA IF EXISTS proyectoanalisis CASCADE;
CREATE SCHEMA proyectoanalisis;
SET search_path TO proyectoanalisis;

CREATE TABLE EMPRESA(
    IdEmpresa SERIAL PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Direccion VARCHAR(200) NOT NULL,
    Nit VARCHAR(20) NOT NULL,
    PasswordCantidadMayusculas INT,
    PasswordCantidadMinusculas INT,
    PasswordCantidadCaracteresEspeciales INT,
    PasswordCantidadCaducidadDias INT,
    PasswordLargo INT,
    PasswordIntentosAntesDeBloquear INT,
    PasswordCantidadNumeros INT,
    PasswordCantidadPreguntasValidar INT,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100)
);
INSERT INTO EMPRESA (Nombre, Direccion, Nit, PasswordCantidadMayusculas, PasswordCantidadMinusculas, PasswordCantidadCaracteresEspeciales, PasswordCantidadCaducidadDias, PasswordLargo, PasswordIntentosAntesDeBloquear, PasswordCantidadNumeros, PasswordCantidadPreguntasValidar, FechaCreacion, UsuarioCreacion, FechaModificacion, UsuarioModificacion)
VALUES ('Software Inc.', 'San Jose Pinula, Guatemala', '12345678-9', 1, 1, 1, 60, 8, 5, 2, 1, NOW(), 'system', NULL, NULL);

CREATE TABLE SUCURSAL(
    IdSucursal SERIAL PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Direccion VARCHAR(200) NOT NULL,
    IdEmpresa INT NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100),
    FOREIGN KEY (IdEmpresa) REFERENCES EMPRESA(IdEmpresa)
);
INSERT INTO SUCURSAL (Nombre, Direccion, IdEmpresa, FechaCreacion, UsuarioCreacion, FechaModificacion, UsuarioModificacion)
VALUES ('Oficinas Centrales', 'San Jose Pinula, Guatemala', 1, NOW(), 'system', NULL, NULL);

CREATE TABLE STATUS_USUARIO(
    IdStatusUsuario SERIAL PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100)
);
INSERT INTO STATUS_USUARIO (Nombre, FechaCreacion, UsuarioCreacion, FechaModificacion, UsuarioModificacion)
VALUES ('Activo', NOW(), 'system', NULL, NULL), ('Bloqueado por intentos de acceso', NOW(), 'system', NULL, NULL), ('Inactivo', NOW(), 'system', NULL, NULL);

CREATE TABLE GENERO(
    IdGenero SERIAL PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100)
);
INSERT INTO GENERO (Nombre, FechaCreacion, UsuarioCreacion, FechaModificacion, UsuarioModificacion)
VALUES ('Masculino', NOW(), 'system', NULL, NULL), ('Femenino', NOW(), 'system', NULL, NULL);

CREATE TABLE ROLE(
    IdRole SERIAL PRIMARY KEY,
    Nombre VARCHAR(50) NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100)
);
INSERT INTO ROLE (Nombre, FechaCreacion, UsuarioCreacion, FechaModificacion, UsuarioModificacion)
VALUES ('Administrador', NOW(), 'system', NULL, NULL), ('Sin Opciones', NOW(), 'system', NULL, NULL);

CREATE TABLE USUARIO(
    IdUsuario VARCHAR(100) PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Apellido VARCHAR(100) NOT NULL,
    FechaNacimiento DATE NOT NULL,
    IdStatusUsuario INT NOT NULL,
    Password VARCHAR(100) NOT NULL,
    IdGenero INT NOT NULL,
    UltimaFechaIngreso TIMESTAMP,
    IntentosDeAcceso INT,
    SesionActual VARCHAR(100),
    UltimaFechaCambioPassword TIMESTAMP,
    CorreoElectronico VARCHAR(100),
    RequiereCambiarPassword INT,
    Fotografia BYTEA,
    TelefonoMovil VARCHAR(30),
    IdSucursal INT NOT NULL,
    Pregunta VARCHAR(200) NOT NULL,
    Respuesta VARCHAR(200) NOT NULL,
    IdRole INT NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100),
    FOREIGN KEY (IdStatusUsuario) REFERENCES STATUS_USUARIO(IdStatusUsuario),
    FOREIGN KEY (IdGenero) REFERENCES GENERO(IdGenero),
    FOREIGN KEY (IdSucursal) REFERENCES SUCURSAL(IdSucursal),
    FOREIGN KEY (IdRole) REFERENCES ROLE(IdRole)
);
INSERT INTO USUARIO (IdUsuario, Nombre, Apellido, FechaNacimiento, IdStatusUsuario, Password, IdGenero, UltimaFechaIngreso, IntentosDeAcceso, SesionActual, UltimaFechaCambioPassword, CorreoElectronico, RequiereCambiarPassword, Fotografia, TelefonoMovil, IdSucursal, Pregunta, Respuesta, IdRole, FechaCreacion, UsuarioCreacion, FechaModificacion, UsuarioModificacion)
VALUES
('system', 'Nologin', 'Nologin', '1990-05-15', 1, MD5('erpwijoeli'), 1, NULL, 0, NULL, NULL, 'system@example.com', 1, NULL, '555-1234567', 1, 'Pregunta mascota', 'Rex', 2, NOW(), 'system', NULL, NULL),
('Administrador', 'Administrador', 'IT', '1990-05-15', 1, MD5('ITAdmin'), 1, NULL, 0, NULL, NULL, 'itadmin@example.com', 1, NULL, '555-1234567', 1, 'Pregunta curso', 'Analisis de Sistemas II', 1, NOW(), 'system', NULL, NULL);

CREATE TABLE MODULO(
    IdModulo SERIAL PRIMARY KEY,
    Nombre VARCHAR(50) NOT NULL,
    OrdenMenu INT NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100)
);
INSERT INTO MODULO (Nombre, OrdenMenu, FechaCreacion, UsuarioCreacion) VALUES ('Seguridad', 1, NOW(), 'system');

CREATE TABLE MENU(
    IdMenu SERIAL PRIMARY KEY,
    IdModulo INT NOT NULL,
    Nombre VARCHAR(50) NOT NULL,
    OrdenMenu INT NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100),
    FOREIGN KEY (IdModulo) REFERENCES MODULO(IdModulo)
);
INSERT INTO MENU (IdModulo, Nombre, OrdenMenu, FechaCreacion, UsuarioCreacion)
VALUES (1, 'Parametros Generales', 1, NOW(), 'system'), (1, 'Acciones', 2, NOW(), 'system'), (1, 'Estadisticas', 3, NOW(), 'system'), (1, 'Procedimientos Almacenados', 4, NOW(), 'system');

CREATE TABLE OPCION(
    IdOpcion SERIAL PRIMARY KEY,
    IdMenu INT NOT NULL,
    Nombre VARCHAR(50) NOT NULL,
    OrdenMenu INT NOT NULL,
    Pagina VARCHAR(100) NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100),
    FOREIGN KEY (IdMenu) REFERENCES MENU(IdMenu)
);
INSERT INTO OPCION (IdMenu, Nombre, OrdenMenu, Pagina, FechaCreacion, UsuarioCreacion)
VALUES
(1, 'Empresas', 1, 'empresa', NOW(), 'system'),
(1, 'Sucursales', 2, 'sucursal', NOW(), 'system'),
(1, 'Generos', 3, 'genero', NOW(), 'system'),
(1, 'Estatus Usuario', 4, 'status-usuario', NOW(), 'system'),
(1, 'Roles', 5, 'role', NOW(), 'system'),
(1, 'Modulos', 6, 'modulo', NOW(), 'system'),
(1, 'Menus', 7, 'menu', NOW(), 'system'),
(1, 'Opciones', 3, 'opcion', NOW(), 'system'),
(2, 'Usuarios', 3, 'usuario', NOW(), 'system'),
(2, 'Asignar Opciones a un Role', 3, 'asignacion-opcion-role', NOW(), 'system');

CREATE TABLE ROLE_OPCION(
    IdRole INT NOT NULL,
    IdOpcion INT NOT NULL,
    Alta BOOLEAN NOT NULL,
    Baja BOOLEAN NOT NULL,
    Cambio BOOLEAN NOT NULL,
    Imprimir BOOLEAN NOT NULL,
    Exportar BOOLEAN NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100),
    PRIMARY KEY (IdRole, IdOpcion),
    FOREIGN KEY (IdRole) REFERENCES ROLE(IdRole),
    FOREIGN KEY (IdOpcion) REFERENCES OPCION(IdOpcion)
);
INSERT INTO ROLE_OPCION (IdRole, IdOpcion, Alta, Baja, Cambio, Imprimir, Exportar, FechaCreacion, UsuarioCreacion)
VALUES
(1,1,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),(1,2,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),(1,3,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),(1,4,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),(1,5,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),
(1,6,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),(1,7,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),(1,8,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),(1,9,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system'),(1,10,TRUE,TRUE,TRUE,TRUE,TRUE,NOW(),'system');

CREATE TABLE TIPO_ACCESO(
    IdTipoAcceso SERIAL PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    FechaCreacion TIMESTAMP NOT NULL,
    UsuarioCreacion VARCHAR(100) NOT NULL,
    FechaModificacion TIMESTAMP,
    UsuarioModificacion VARCHAR(100)
);
INSERT INTO TIPO_ACCESO (Nombre, FechaCreacion, UsuarioCreacion, FechaModificacion, UsuarioModificacion)
VALUES
('Acceso Concedido', NOW(), 'system', NULL, NULL),
('Bloqueado - Password incorrecto', NOW(), 'system', NULL, NULL),
('Bloqueado - Numero de intentos exedidos', NOW(), 'system', NULL, NULL),
('Usuario Inactivo', NOW(), 'system', NULL, NULL),
('Usuario ingresado no existe', NOW(), 'system', NULL, NULL),
('Cierre de Sesion', NOW(), 'system', NULL, NULL);

CREATE TABLE BITACORA_ACCESO(
    IdBitacoraAcceso SERIAL PRIMARY KEY,
    IdUsuario VARCHAR(100) NOT NULL,
    IdTipoAcceso INT NOT NULL,
    FechaAcceso TIMESTAMP NOT NULL,
    HttpUserAgent VARCHAR(200),
    DireccionIp VARCHAR(50),
    Acceso VARCHAR(100),
    SistemaOperativo VARCHAR(50),
    Dispositivo VARCHAR(50),
    Browser VARCHAR(50),
    Sesion VARCHAR(100),
    FOREIGN KEY (IdTipoAcceso) REFERENCES TIPO_ACCESO(IdTipoAcceso)
);

/* Fin etapa 1 - PostgreSQL */