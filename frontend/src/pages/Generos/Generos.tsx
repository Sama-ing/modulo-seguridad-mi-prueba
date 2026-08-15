import { useEffect, useState } from 'react'
import { generoService } from '../../services/generoService'
import type { Genero } from '../../types'
import ConsolaLayout from '../../components/layout/ConsolaLayout'
import Modal from '../../components/layout/Modal'
import { usePermisos } from '../../hooks/usePermisos'

const VACIO: Genero = { nombre: '' }

/** Mantenimiento CRUD: Géneros. Catálogo simple que alimenta el ComboBox de Usuarios. */
export default function Generos() {
  const permisos = usePermisos('generos')

  const [items, setItems] = useState<Genero[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const [showForm, setShowForm] = useState(false)
  const [editando, setEditando] = useState<Genero>(VACIO)
  const [guardando, setGuardando] = useState(false)

  const [aBorrar, setABorrar] = useState<Genero | null>(null)

  function cargar() {
    setLoading(true)
    generoService.getAll()
      .then((res) => setItems(res.data))
      .catch(() => setError('No se pudo cargar el catálogo de géneros.'))
      .finally(() => setLoading(false))
  }

  useEffect(cargar, [])

  function abrirNuevo() {
    setEditando(VACIO)
    setShowForm(true)
  }

  function abrirEditar(item: Genero) {
    setEditando(item)
    setShowForm(true)
  }

  async function guardar() {
    if (!editando.nombre.trim()) {
      setError('El nombre es obligatorio.')
      return
    }
    setGuardando(true)
    setError('')
    try {
      if (editando.id) {
        await generoService.update(editando.id, editando)
      } else {
        await generoService.create(editando)
      }
      setShowForm(false)
      cargar()
    } catch {
      setError('No se pudo guardar el género. Verifica los datos e intenta de nuevo.')
    } finally {
      setGuardando(false)
    }
  }

  async function confirmarBorrado() {
    if (!aBorrar?.id) return
    try {
      await generoService.remove(aBorrar.id)
      setABorrar(null)
      cargar()
    } catch {
      setError('No se pudo eliminar el género. Puede que esté en uso por algún usuario.')
      setABorrar(null)
    }
  }

  function exportarCSV() {
    const encabezado = 'ID,Nombre\n'
    const filas = items.map((g) => `${g.id},"${g.nombre}"`).join('\n')
    const blob = new Blob([encabezado + filas], { type: 'text/csv;charset=utf-8;' })
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = 'generos.csv'
    a.click()
    URL.revokeObjectURL(url)
  }

  return (
    <ConsolaLayout>
      <div className="d-flex justify-content-between align-items-center mb-3">
        <h4 className="mb-0">Géneros</h4>
        <div>
          {permisos.exportar && (
            <button className="btn btn-outline-secondary btn-sm me-2" onClick={exportarCSV}>
              Exportar
            </button>
          )}
          {permisos.imprimir && (
            <button className="btn btn-outline-secondary btn-sm me-2" onClick={() => window.print()}>
              Imprimir
            </button>
          )}
          {permisos.alta && (
            <button className="btn btn-primary btn-sm" onClick={abrirNuevo}>
              Nuevo
            </button>
          )}
        </div>
      </div>

      {error && <div className="alert alert-danger py-2">{error}</div>}

      {loading ? (
        <p>Cargando...</p>
      ) : (
        <table className="table table-striped align-middle">
          <thead>
            <tr>
              <th style={{ width: 80 }}>ID</th>
              <th>Nombre</th>
              <th style={{ width: 160 }}></th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id}>
                <td>{item.id}</td>
                <td>{item.nombre}</td>
                <td>
                  {permisos.cambio && (
                    <button className="btn btn-sm btn-outline-secondary me-2" onClick={() => abrirEditar(item)}>
                      Editar
                    </button>
                  )}
                  {permisos.baja && (
                    <button className="btn btn-sm btn-outline-danger" onClick={() => setABorrar(item)}>
                      Eliminar
                    </button>
                  )}
                </td>
              </tr>
            ))}
            {items.length === 0 && (
              <tr>
                <td colSpan={3} className="text-center text-muted py-4">
                  No hay géneros registrados.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      )}

      <Modal
        titulo={editando.id ? 'Editar género' : 'Nuevo género'}
        show={showForm}
        onClose={() => setShowForm(false)}
        footer={
          <>
            <button className="btn btn-secondary" onClick={() => setShowForm(false)}>Cancelar</button>
            <button className="btn btn-primary" disabled={guardando} onClick={guardar}>
              {guardando ? 'Guardando...' : 'Guardar'}
            </button>
          </>
        }
      >
        <div className="mb-3">
          <label className="form-label">Nombre</label>
          <input
            className="form-control"
            value={editando.nombre}
            maxLength={50}
            onChange={(e) => setEditando({ ...editando, nombre: e.target.value })}
            placeholder="Ej. Masculino, Femenino, Otro"
          />
        </div>
      </Modal>

      <Modal
        titulo="Confirmar eliminación"
        show={!!aBorrar}
        onClose={() => setABorrar(null)}
        footer={
          <>
            <button className="btn btn-secondary" onClick={() => setABorrar(null)}>Cancelar</button>
            <button className="btn btn-danger" onClick={confirmarBorrado}>Eliminar</button>
          </>
        }
      >
        <p>¿Seguro que deseas eliminar el género <strong>{aBorrar?.nombre}</strong>?</p>
        <p className="text-muted small mb-0">
          Esta acción no se puede deshacer. Si el género está en uso por algún usuario, la eliminación será rechazada.
        </p>
      </Modal>
    </ConsolaLayout>
  )
}
