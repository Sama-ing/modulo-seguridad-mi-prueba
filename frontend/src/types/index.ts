// Tipos que reflejan las entidades del backend (com.umg.seguridad.entity.*)

export interface Empresa {
  id?: number
  nombre: string
  direccion?: string
  nit?: string
  minMayusculas?: number
  minMinusculas?: number
  minNumeros?: number
  minCaracteresEspeciales?: number
  longitudMinimaPassword?: number
  maxIntentosFallidos?: number
  cantidadPreguntasRecuperacion?: number
  diasVigenciaPassword?: number
}

export interface Sucursal {
  id?: number
  nombre: string
  direccion?: string
  empresa: Empresa
}

export interface Genero {
  id?: number
  nombre: string
}

export interface StatusUsuario {
  id?: number
  nombre: string
}

export interface Role {
  id?: number
  nombre: string
  descripcion?: string
}

export interface Modulo {
  id?: number
  nombre: string
  orden?: number
}

export interface Menu {
  id?: number
  nombre: string
  orden?: number
  modulo: Modulo
}

export interface Opcion {
  id?: number
  nombre: string
  pagina?: string
  orden?: number
  menu: Menu
}

export interface RoleOpcion {
  id?: number
  role: Role
  opcion: Opcion
  consultar: boolean
  alta: boolean
  baja: boolean
  cambio: boolean
  imprimir: boolean
  exportar: boolean
}

export interface Usuario {
  id?: number
  usuario: string
  nombre: string
  apellidos?: string
  fechaNacimiento?: string
  correoElectronico?: string
  telefonoMovil?: string
  empresa: Empresa
  sucursal: Sucursal
  genero?: Genero
  statusUsuario: StatusUsuario
  role: Role
}

export interface LoginRequest {
  idUsuario: string
  password: string
}

export interface UsuarioAutenticado {
  idUsuario: string
  nombre: string
  apellido: string
  correoElectronico: string
  rol: string
  requiereCambiarPassword: boolean
}

// El menu que arma el backend segun ROLE_OPCION, ya filtrado y con los
// permisos de cada opcion. Nombres distintos a Modulo/Menu/Opcion de
// arriba a proposito -- esos son las entidades planas para las pantallas
// de mantenimiento; estos son la version ya resuelta para el login.
export interface RbacOpcion {
  idOpcion: number
  nombre: string
  pagina: string
  ordenMenu: number
  alta: boolean
  baja: boolean
  cambio: boolean
  imprimir: boolean
  exportar: boolean
}

export interface RbacMenu {
  idMenu: number
  nombre: string
  ordenMenu: number
  opciones: RbacOpcion[]
}

export interface RbacModulo {
  idModulo: number
  nombre: string
  ordenMenu: number
  menus: RbacMenu[]
}

export interface LoginResponse {
  token: string
  usuario: UsuarioAutenticado
  menu: RbacModulo[]
}
