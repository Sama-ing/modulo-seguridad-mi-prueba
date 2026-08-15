import { useEffect, useState } from 'react'
import { statusUsuarioService } from '../../services/statusUsuarioService'

/**
 * Mantenimiento CRUD: Estatus de Usuario.
 * TODO: formulario de alta/edicion, modal de confirmacion de borrado,
 * y habilitar/deshabilitar botones (Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
export default function EstatusUsuario() {
  const [items, setItems] = useState<any[]>([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    statusUsuarioService.getAll()
      .then((res) => setItems(res.data))
      .finally(() => setLoading(false))
  }, [])

  return (
    <div className="container mt-4">
      <div className="d-flex justify-content-between align-items-center mb-3">
        <h4>Estatus de Usuario</h4>
        <button className="btn btn-primary btn-sm">Nuevo</button>
        {/* TODO: Imprimir / Exportar segun permisos */}
      </div>

      {loading ? (
        <p>Cargando...</p>
      ) : (
        <table className="table table-striped">
          <thead>
            <tr>
              <th>ID</th>
              <th>Detalle</th>
              <th></th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id}>
                <td>{item.id}</td>
                <td>{JSON.stringify(item)}</td>
                <td>
                  <button className="btn btn-sm btn-outline-secondary me-2">Editar</button>
                  <button className="btn btn-sm btn-outline-danger">Eliminar</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  )
}
