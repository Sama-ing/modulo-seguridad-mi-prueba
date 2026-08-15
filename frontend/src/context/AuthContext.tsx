import { createContext, useContext, useState, type ReactNode } from 'react'
import { authService } from '../services/authService'
import type { LoginRequest, RbacModulo, UsuarioAutenticado } from '../types'

interface AuthContextType {
  usuario: UsuarioAutenticado | null
  menu: RbacModulo[]
  isAuthenticated: boolean
  login: (data: LoginRequest) => Promise<UsuarioAutenticado>
  logout: () => void
}

const AuthContext = createContext<AuthContextType | undefined>(undefined)

function leerUsuarioGuardado(): UsuarioAutenticado | null {
  const raw = localStorage.getItem('usuario')
  return raw ? JSON.parse(raw) : null
}

function leerMenuGuardado(): RbacModulo[] {
  const raw = localStorage.getItem('menu')
  return raw ? JSON.parse(raw) : []
}

export function AuthProvider({ children }: { children: ReactNode }) {
  const [usuario, setUsuario] = useState<UsuarioAutenticado | null>(leerUsuarioGuardado())
  const [menu, setMenu] = useState<RbacModulo[]>(leerMenuGuardado())

  const login = async (data: LoginRequest) => {
    const response = await authService.login(data)
    const { token, usuario: usuarioAutenticado, menu: menuRecibido } = response.data

    localStorage.setItem('token', token)
    localStorage.setItem('usuario', JSON.stringify(usuarioAutenticado))
    localStorage.setItem('menu', JSON.stringify(menuRecibido))

    setUsuario(usuarioAutenticado)
    setMenu(menuRecibido)

    return usuarioAutenticado
  }

  const logout = () => {
    authService.logout().catch(() => {})
    localStorage.clear()
    setUsuario(null)
    setMenu([])
  }

  return (
    <AuthContext.Provider value={{ usuario, menu, isAuthenticated: !!usuario, login, logout }}>
      {children}
    </AuthContext.Provider>
  )
}

export function useAuth() {
  const ctx = useContext(AuthContext)
  if (!ctx) throw new Error('useAuth debe usarse dentro de un AuthProvider')
  return ctx
}
