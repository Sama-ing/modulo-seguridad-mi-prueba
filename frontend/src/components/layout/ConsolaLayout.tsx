import type { ReactNode } from 'react'
import { useAuth } from '../../context/AuthContext'

/**
 * Layout compartido: menu lateral (igual al de Consola) + header con el
 * usuario/rol autenticado + boton de salir. Se usa en las pantallas de
 * mantenimiento (Empresas, Sucursales, Generos, etc.) para que no queden
 * "sueltas" sin navegacion, y en la pantalla de Bienvenida.
 */
export default function ConsolaLayout({ children }: { children: ReactNode }) {
  const { usuario, menu, logout } = useAuth()

  return (
    <div className="d-flex" style={{ minHeight: '100vh' }}>
      <nav className="bg-dark text-white p-3" style={{ width: 260, flexShrink: 0 }}>
        <a href="/bienvenida" className="text-white text-decoration-none">
          <h6 className="text-uppercase text-white-50 small mb-3">Menú del sistema</h6>
        </a>
        {menu.map((modulo) => (
          <div key={modulo.idModulo} className="mb-3">
            <div className="fw-bold small text-uppercase text-white-50">{modulo.nombre}</div>
            {modulo.menus.map((m) => (
              <div key={m.idMenu} className="mb-2">
                <div className="small fw-semibold mt-2">{m.nombre}</div>
                <ul className="list-unstyled ms-2">
                  {m.opciones.map((o) => (
                    <li key={o.idOpcion} className="py-1">
                      <a href={`/${o.pagina}`} className="text-white-50 text-decoration-none small">
                        {o.nombre}
                      </a>
                    </li>
                  ))}
                </ul>
              </div>
            ))}
          </div>
        ))}
        {menu.length === 0 && <div className="text-white-50 small">Este rol no tiene opciones asignadas.</div>}
      </nav>

      <div className="flex-grow-1">
        <header className="d-flex justify-content-between align-items-center px-4 py-3 border-bottom bg-white">
          <div>
            <span className="fw-semibold">{usuario?.nombre} {usuario?.apellido}</span>
            <span className="badge bg-secondary ms-2">{usuario?.rol}</span>
          </div>
          <button className="btn btn-outline-danger btn-sm" onClick={logout}>Salir</button>
        </header>
        <main className="p-4">{children}</main>
      </div>
    </div>
  )
}
