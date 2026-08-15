import { useState, type FormEvent } from 'react'
import { useNavigate } from 'react-router-dom'
import { useAuth } from '../../context/AuthContext'

/** CU-001: Login - Iniciar Sesion. */
export default function Login() {
  const [idUsuario, setIdUsuario] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState<string | null>(null)
  const [cargando, setCargando] = useState(false)
  const { login } = useAuth()
  const navigate = useNavigate()

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault()
    setError(null)
    setCargando(true)
    try {
      const usuarioAutenticado = await login({ idUsuario, password })
      // Prueba #7 del CU-001: si el password vencio o el admin forzo el
      // cambio, se redirige a Cambio de Password en vez de a la consola.
      navigate(usuarioAutenticado.requiereCambiarPassword ? '/cambio-password' : '/consola')
    } catch (err: any) {
      setError(err?.response?.data?.message || 'Usuario o password incorrectos')
    } finally {
      setCargando(false)
    }
  }

  return (
    <div className="container d-flex justify-content-center align-items-center" style={{ minHeight: '100vh' }}>
      <form className="card p-4 shadow" style={{ width: 350 }} onSubmit={handleSubmit}>
        <h4 className="mb-3 text-center">Iniciar Sesión</h4>
        {error && <div className="alert alert-danger py-2">{error}</div>}
        <div className="mb-3">
          <label className="form-label">Usuario</label>
          <input className="form-control" value={idUsuario} onChange={(e) => setIdUsuario(e.target.value)} required />
        </div>
        <div className="mb-3">
          <label className="form-label">Password</label>
          <input type="password" className="form-control" value={password} onChange={(e) => setPassword(e.target.value)} required />
        </div>
        <button className="btn btn-primary w-100" type="submit" disabled={cargando}>
          {cargando ? 'Validando...' : 'OK'}
        </button>
        <div className="text-center mt-2">
          <a href="/recuperar-password" className="small">¿Olvidaste tu password?</a>
        </div>
      </form>
    </div>
  )
}
