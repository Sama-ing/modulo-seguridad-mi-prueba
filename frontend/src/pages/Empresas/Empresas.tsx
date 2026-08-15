import { useEffect, useState } from 'react'
import { empresaService } from '../../services/empresaService'
import type { Empresa } from '../../types'
import ConsolaLayout from '../../components/layout/ConsolaLayout'
import Modal from '../../components/layout/Modal'
import { usePermisos } from '../../hooks/usePermisos'

const VACIO: Empresa = {
  nombre: '',
  direccion: '',
  nit: '',
  minMayusculas: 1,
  minMinusculas: 1,
  minNumeros: 1,
  minCaracteresEspeciales: 1,
  longitudMinimaPassword: 8,
  maxIntentosFallidos: 5,
  cantidadPreguntasRecuperacion: 1,
  diasVigenciaPassword: 90,
}

/**
 * Mantenimiento CRUD: Empresas.
 * Incluye nombre/dirección/NIT y la política de contraseñas que aplica
 * a todos los usuarios de esa empresa (min. mayúsculas, minúsculas,
 * números, caracteres especiales, longitud mínima, intentos fallidos
 * máximos, preguntas de recuperación y días de vigencia).
 */
export default function Empresas() {
  const permisos = usePermisos('empresas')

  const [items, setItems] = useState<Empresa[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const [showForm, setShowForm] = useState(false)
  const [editando, setEditando] = useState<Empresa>(VACIO)
  const [guardando, setGuardando] = useState(false)

  const [aBorrar, setABorrar] = useState<Empresa | null>(null)

  function cargar() {
    setLoading(true)
    empresaService.getAll()
      .then((res) => setItems(res.data))
      .catch(() => setError('No se pudo cargar el listado de empresas.'))
      .finally(() => setLoading(false))
  }

  useEffect(cargar, [])

  function abrirNuevo() {
    setEditando(VACIO)
    setShowForm(true)
  }

  function abrirEditar(item: Empresa) {
    setEditando(item)
    setShowForm(true)
  }

  function validar(): string | null {
    if (!editando.nombre.trim()) return 'El nombre de la empresa es obligatorio.'
    if (!editando.nit?.trim()) return 'El NIT es obligatorio.'
    if ((editando.longitudMinimaPassword ?? 0) < 4) return 'La longitud mínima de contraseña debe ser al menos 4.'
    if ((editando.maxIntentosFallidos ?? 0) < 1) return 'Los intentos fallidos máximos deben ser al menos 1.'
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
        await empresaService.update(editando.id, editando)
      } else {
        await empresaService.create(editando)
      }
      setShowForm(false)
      cargar()
    } catch {
      setError('No se pudo guardar la empresa. Verifica los datos e intenta de nuevo.')
    } finally {
      setGuardando(false)
    }
  }

  async function confirmarBorrado() {
    if (!aBorrar?.id) return
    try {
      await empresaService.remove(aBorrar.id)
      setABorrar(null)
      cargar()
    } catch {
      setError('No se pudo eliminar la empresa. Verifica que no tenga sucursales o usuarios asociados.')
      setABorrar(null)
    }
  }

  function exportarCSV() {
    const encabezado = 'ID,Nombre,Direccion,NIT\n'
    const filas = items.map((e) => `${e.id},"${e.nombre}","${e.direccion ?? ''}","${e.nit ?? ''}"`).join('\n')
    const blob = new Blob([encabezado + filas], { type: 'text/csv;charset=utf-8;' })
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = 'empresas.csv'
    a.click()
    URL.revokeObjectURL(url)
  }

  function campoNumerico(label: string, campo: keyof Empresa, min = 0) {
    return (
      <div className="col-6 col-md-4 mb-3">
        <label className="form-label small">{label}</label>
        <input
          type="number"
          className="form-control form-control-sm"
          min={min}
          value={(editando[campo] as number) ?? 0}
          onChange={(e) => setEditando({ ...editando, [campo]: Number(e.target.value) })}
        />
      </div>
    )
  }

  return (
    <ConsolaLayout>
      <div className="d-flex justify-content-between align-items-center mb-3">
        <h4 className="mb-0">Empresas</h4>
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
              <th style={{ width: 60 }}>ID</th>
              <th>Nombre</th>
              <th>NIT</th>
              <th>Dirección</th>
              <th style={{ width: 160 }}></th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id}>
                <td>{item.id}</td>
                <td>{item.nombre}</td>
                <td>{item.nit}</td>
                <td>{item.direccion}</td>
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
                  No hay empresas registradas.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      )}

      <Modal
        titulo={editando.id ? 'Editar empresa' : 'Nueva empresa'}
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
        <div className="row">
          <div className="col-12 mb-3">
            <label className="form-label">Nombre</label>
            <input
              className="form-control"
              value={editando.nombre}
              onChange={(e) => setEditando({ ...editando, nombre: e.target.value })}
            />
          </div>
          <div className="col-6 mb-3">
            <label className="form-label">NIT</label>
            <input
              className="form-control"
              value={editando.nit ?? ''}
              onChange={(e) => setEditando({ ...editando, nit: e.target.value })}
            />
          </div>
          <div className="col-6 mb-3">
            <label className="form-label">Dirección</label>
            <input
              className="form-control"
              value={editando.direccion ?? ''}
              onChange={(e) => setEditando({ ...editando, direccion: e.target.value })}
            />
          </div>
        </div>

        <hr />
        <h6 className="text-muted small text-uppercase mb-3">Política de contraseñas</h6>
        <div className="row">
          {campoNumerico('Mín. mayúsculas', 'minMayusculas')}
          {campoNumerico('Mín. minúsculas', 'minMinusculas')}
          {campoNumerico('Mín. números', 'minNumeros')}
          {campoNumerico('Mín. caract. especiales', 'minCaracteresEspeciales')}
          {campoNumerico('Longitud mínima', 'longitudMinimaPassword', 4)}
          {campoNumerico('Intentos fallidos máx.', 'maxIntentosFallidos', 1)}
          {campoNumerico('Preguntas de recuperación', 'cantidadPreguntasRecuperacion')}
          {campoNumerico('Días de vigencia', 'diasVigenciaPassword')}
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
        <p>¿Seguro que deseas eliminar la empresa <strong>{aBorrar?.nombre}</strong>?</p>
        <p className="text-muted small mb-0">
          Esta acción no se puede deshacer. No se podrá eliminar si tiene sucursales o usuarios asociados.
        </p>
      </Modal>
    </ConsolaLayout>
  )
}
