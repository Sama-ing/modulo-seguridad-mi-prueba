import { useEffect, useState } from 'react'
import api from '../../services/api'
import { roleService } from '../../services/roleService'
import { moduloService } from '../../services/moduloService'
import type { Role, Modulo, RoleOpcion } from '../../types'

/**
 * Pantalla "Asignar Opciones a un Rol" (seccion 9.10):
 * ComboBox Rol + ComboBox Modulo -> cuadricula de permisos por Opcion.
 */
export default function AsignarOpcionesRol() {
  const [roles, setRoles] = useState<Role[]>([])
  const [modulos, setModulos] = useState<Modulo[]>([])
  const [idRole, setIdRole] = useState<number | ''>('')
  const [idModulo, setIdModulo] = useState<number | ''>('')
  const [permisos, setPermisos] = useState<RoleOpcion[]>([])

  useEffect(() => {
    roleService.getAll().then((res) => setRoles(res.data))
    moduloService.getAll().then((res) => setModulos(res.data))
  }, [])

  useEffect(() => {
    if (idRole && idModulo) {
      api.get<RoleOpcion[]>('/role-opcion', { params: { idRole, idModulo } })
        .then((res) => setPermisos(res.data))
    }
  }, [idRole, idModulo])

  const togglePermiso = (index: number, campo: keyof RoleOpcion) => {
    setPermisos((prev) =>
      prev.map((p, i) => (i === index ? { ...p, [campo]: !p[campo] } : p))
    )
  }

  const guardar = () => {
    api.put('/role-opcion', permisos, { params: { idRole, idModulo } })
    // TODO: mostrar confirmacion / manejar errores
  }

  const columnas: (keyof RoleOpcion)[] = ['consultar', 'alta', 'baja', 'cambio', 'imprimir', 'exportar']

  return (
    <div className="container mt-4">
      <h4>Asignar Opciones a un Rol</h4>

      <div className="row mb-3">
        <div className="col-md-4">
          <label className="form-label">Rol</label>
          <select className="form-select" value={idRole} onChange={(e) => setIdRole(Number(e.target.value))}>
            <option value="">Seleccione...</option>
            {roles.map((r) => <option key={r.id} value={r.id}>{r.nombre}</option>)}
          </select>
        </div>
        <div className="col-md-4">
          <label className="form-label">Módulo</label>
          <select className="form-select" value={idModulo} onChange={(e) => setIdModulo(Number(e.target.value))}>
            <option value="">Seleccione...</option>
            {modulos.map((m) => <option key={m.id} value={m.id}>{m.nombre}</option>)}
          </select>
        </div>
      </div>

      {permisos.length > 0 && (
        <>
          <table className="table table-bordered">
            <thead>
              <tr>
                <th>Opción</th>
                {columnas.map((c) => <th key={c} className="text-capitalize">{c}</th>)}
              </tr>
            </thead>
            <tbody>
              {permisos.map((p, i) => (
                <tr key={p.id}>
                  <td>{p.opcion?.nombre}</td>
                  {columnas.map((c) => (
                    <td key={c}>
                      <input type="checkbox" checked={Boolean(p[c])} onChange={() => togglePermiso(i, c)} />
                    </td>
                  ))}
                </tr>
              ))}
            </tbody>
          </table>
          <button className="btn btn-primary" onClick={guardar}>Guardar</button>
        </>
      )}
    </div>
  )
}
