import { useAuth } from '../../context/AuthContext'
import ConsolaLayout from '../../components/layout/ConsolaLayout'

/**
 * Pantalla de Bienvenida.
 * Es la pantalla "Principal" que recibe al usuario despues del login:
 * saluda por nombre, muestra su rol, y da accesos directos a los
 * modulos de Parametros Generales (Empresas, Sucursales, Generos) que
 * el usuario tiene permiso de consultar segun su ROL (RBAC).
 */
export default function Bienvenida() {
  const { usuario, menu } = useAuth()

  const fecha = new Date().toLocaleDateString('es-GT', {
    weekday: 'long',
    day: 'numeric',
    month: 'long',
    year: 'numeric',
  })

  // Busca dentro del menu RBAC del usuario las opciones cuya pagina
  // apunte a empresas/sucursales/generos, para armar accesos directos
  // solo si el rol tiene permiso de "Consultar" esa opcion.
  const paginasDestacadas = ['empresas', 'sucursales', 'generos']
  const accesosDirectos = menu
    .flatMap((m) => m.menus)
    .flatMap((sub) => sub.opciones)
    .filter((o) => paginasDestacadas.includes(o.pagina))

  const tarjetasPorDefecto = [
    { pagina: 'empresas', nombre: 'Empresas', icono: '🏢', desc: 'Administra las empresas registradas y sus políticas de contraseña.' },
    { pagina: 'sucursales', nombre: 'Sucursales', icono: '📍', desc: 'Administra las sucursales asociadas a cada empresa.' },
    { pagina: 'generos', nombre: 'Géneros', icono: '⚧', desc: 'Catálogo de géneros usado en el mantenimiento de usuarios.' },
  ]

  // Si el backend RBAC ya trajo el menu, usamos esos nombres/orden reales;
  // si no (por ejemplo, mientras se prueba sin el backend RBAC completo),
  // caemos a las tarjetas por defecto para que la pantalla no quede vacia.
  const tarjetas = accesosDirectos.length > 0
    ? accesosDirectos.map((o) => {
        const base = tarjetasPorDefecto.find((t) => t.pagina === o.pagina)
        return {
          pagina: o.pagina,
          nombre: o.nombre,
          icono: base?.icono ?? '📄',
          desc: base?.desc ?? '',
        }
      })
    : tarjetasPorDefecto

  return (
    <ConsolaLayout>
      <div className="mb-4">
        <h3 className="mb-1">
          Bienvenido{usuario?.nombre ? `, ${usuario.nombre}` : ''} 👋
        </h3>
        <p className="text-muted text-capitalize mb-0">{fecha}</p>
      </div>

      <div className="alert alert-info d-flex justify-content-between align-items-center">
        <span>
          Sesión iniciada como <strong>{usuario?.idUsuario ?? usuario?.correoElectronico}</strong>
        </span>
        <span className="badge bg-secondary">{usuario?.rol}</span>
      </div>

      <h6 className="text-uppercase text-muted small mt-4 mb-3">Parámetros Generales</h6>

      <div className="row g-3">
        {tarjetas.map((t) => (
          <div className="col-12 col-md-4" key={t.pagina}>
            <a href={`/${t.pagina}`} className="text-decoration-none">
              <div className="card h-100 shadow-sm border-0" style={{ transition: 'transform .15s' }}>
                <div className="card-body">
                  <div className="fs-2 mb-2">{t.icono}</div>
                  <h5 className="card-title text-dark mb-1">{t.nombre}</h5>
                  <p className="card-text text-muted small mb-0">{t.desc}</p>
                </div>
              </div>
            </a>
          </div>
        ))}
      </div>

      {tarjetas.length === 0 && (
        <div className="alert alert-warning mt-3">
          Tu rol no tiene opciones asignadas todavía en Parámetros Generales.
        </div>
      )}
    </ConsolaLayout>
  )
}
