import { useEffect, useState } from 'react'
import { sucursalService } from '../../services/sucursalService'
import { empresaService } from '../../services/empresaService'
import type { Sucursal, Empresa } from '../../types'
import ConsolaLayout from '../../components/layout/ConsolaLayout'
import Modal from '../../components/layout/Modal'
import { usePermisos } from '../../hooks/usePermisos'

const EMPRESA_VACIA: Empresa = { id: 0, nombre: '' }
const VACIO: Sucursal = { nombre: '', direccion: '', empresa: EMPRESA_VACIA }

/**
 * Mantenimiento CRUD: Sucursales.
 * Cada sucursal pertenece obligatoriamente a una Empresa (ComboBox).
 */
export default function Sucursales() {
  const permisos = usePermisos('sucursales')

  const [items, setItems] = useState<Sucursal[]>([])
  const [empresas, setEmpresas] = useState<Empresa[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const [showForm, setShowForm] = useState(false)
  const [editando, setEditando] = useState<Sucursal>(VACIO)
  const [guardando, setGuardando] = useState(false)

  const [aBorrar, setABorrar] = useState<Sucursal | null>(null)

  function cargar() {
    setLoading(true)
    Promise.all([sucursalService.getAll(), empresaService.getAll()])
      .then(([resSucursales, resEmpresas]) => {
        setItems(resSucursales.data)
        setEmpresas(resEmpresas.data)
      })
      .catch(() => setError('No se pudo cargar el listado de sucursales.'))
      .finally(() => setLoading(false))
  }

  useEffect(cargar, [])

  function abrirNuevo() {
    setEditando({ ...VACIO, empresa: empresas[0] ?? EMPRESA_VACIA })
    setShowForm(true)
  }

  function abrirEditar(item: Sucursal) {
    setEditando(item)
    setShowForm(true)
  }

  function validar(): string | null {
    if (!editando.nombre.trim()) return 'El nombre de la sucursal es obligatorio.'
    if (!editando.empresa?.id) return 'Debes seleccionar la empresa a la que pertenece.'
    return null
  }

  async function guardar() {
    const mensaje = validar()
    if (mensaje) {
      setError(mensaje)
      return
    }
    setGuardando(true)
    setError('')
    try {
      if (editando.id) {
        await sucursalService.update(editando.id, editando)
      } else {
        await sucursalService.create(editando)
      }
      setShowForm(false)
      cargar()
    } catch {
      setError('No se pudo guardar la sucursal. Verifica los datos e intenta de nuevo.')
    } finally {
      setGuardando(false)
    }
  }

  async function confirmarBorrado() {
    if (!aBorrar?.id) return
    try {
      await sucursalService.remove(aBorrar.id)
      setABorrar(null)
      cargar()
    } catch {
      setError('No se pudo eliminar la sucursal. Verifica que no tenga usuarios asociados.')
      setABorrar(null)
    }
  }

  function exportarCSV() {
    const encabezado = 'ID,Nombre,Direccion,Empresa\n'
    const filas = items.map((s) => `${s.id},"${s.nombre}","${s.direccion ?? ''}","${s.empresa?.nombre ?? ''}"`).join('\n')
    const blob = new Blob([encabezado + filas], { type: 'text/csv;charset=utf-8;' })
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = 'sucursales.csv'
    a.click()
    URL.revokeObjectURL(url)
  }

  return (
    <ConsolaLayout>
      <div className="d-flex justify-content-between align-items-center mb-3">
        <h4 className="mb-0">Sucursales</h4>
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
            <button className="btn btn-primary btn-sm" onClick={abrirNuevo} disabled={empresas.length === 0}>
              Nuevo
            </button>
          )}
        </div>
      </div>

      {empresas.length === 0 && !loading && (
        <div className="alert alert-warning py-2">
          No hay empresas registradas. Debes crear al menos una empresa antes de poder registrar sucursales.
        </div>
      )}

      {error && <div className="alert alert-danger py-2">{error}</div>}

      {loading ? (
        <p>Cargando...</p>
      ) : (
        <table className="table table-striped align-middle">
          <thead>
            <tr>
              <th style={{ width: 60 }}>ID</th>
              <th>Nombre</th>
              <th>Dirección</th>
              <th>Empresa</th>
              <th style={{ width: 160 }}></th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id}>
                <td>{item.id}</td>
                <td>{item.nombre}</td>
                <td>{item.direccion}</td>
                <td>{item.empresa?.nombre}</td>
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
                <td colSpan={5} className="text-center text-muted py-4">
                  No hay sucursales registradas.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      )}

      <Modal
        titulo={editando.id ? 'Editar sucursal' : 'Nueva sucursal'}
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
          <label className="form-label">Empresa</label>
          <select
            className="form-select"
            value={editando.empresa?.id ?? ''}
            onChange={(e) => {
              const empresa = empresas.find((emp) => emp.id === Number(e.target.value))
              if (empresa) setEditando({ ...editando, empresa })
            }}
          >
            <option value="" disabled>Selecciona una empresa</option>
            {empresas.map((emp) => (
              <option key={emp.id} value={emp.id}>{emp.nombre}</option>
            ))}
          </select>
        </div>
        <div className="mb-3">
          <label className="form-label">Nombre</label>
          <input
            className="form-control"
            value={editando.nombre}
            onChange={(e) => setEditando({ ...editando, nombre: e.target.value })}
          />
        </div>
        <div className="mb-3">
          <label className="form-label">Dirección</label>
          <input
            className="form-control"
            value={editando.direccion ?? ''}
            onChange={(e) => setEditando({ ...editando, direccion: e.target.value })}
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
        <p>¿Seguro que deseas eliminar la sucursal <strong>{aBorrar?.nombre}</strong>?</p>
        <p className="text-muted small mb-0">
          Esta acción no se puede deshacer. No se podrá eliminar si tiene usuarios asociados.
        </p>
      </Modal>
    </ConsolaLayout>
  )
}
