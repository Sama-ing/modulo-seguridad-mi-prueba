import { useAuth } from '../context/AuthContext'
import type { RbacOpcion } from '../types'

const PERMISOS_TODO: Pick<RbacOpcion, 'alta' | 'baja' | 'cambio' | 'imprimir' | 'exportar'> = {
  alta: true,
  baja: true,
  cambio: true,
  imprimir: true,
  exportar: true,
}

/**
 * Busca, dentro del menu RBAC que trajo el login, la Opcion cuya
 * pagina coincide con la pasada por parametro, y devuelve sus permisos
 * (Alta/Baja/Cambio/Imprimir/Exportar) para el ROL del usuario actual.
 *
 * Si el menu todavia no trae esa opcion (por ejemplo, mientras se
 * prueba la pantalla directamente sin pasar por el login RBAC), se
 * habilitan todos los permisos para no bloquear el desarrollo/pruebas.
 */
export function usePermisos(pagina: string) {
  const { menu } = useAuth()

  const opcion = menu
    .flatMap((m) => m.menus)
    .flatMap((sub) => sub.opciones)
    .find((o) => o.pagina === pagina)

  if (!opcion) return PERMISOS_TODO

  return {
    alta: opcion.alta,
    baja: opcion.baja,
    cambio: opcion.cambio,
    imprimir: opcion.imprimir,
    exportar: opcion.exportar,
  }
}
