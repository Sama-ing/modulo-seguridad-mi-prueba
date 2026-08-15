import { Navigate, Route, Routes } from 'react-router-dom'
import ProtectedRoute from '../components/layout/ProtectedRoute'

import Login from '../pages/Login/Login'
import Bienvenida from '../pages/Bienvenida/Bienvenida'
import Consola from '../pages/Consola/Consola'
import Perfil from '../pages/Perfil/Perfil'
import CambioPassword from '../pages/CambioPassword/CambioPassword'
import RecuperarPassword from '../pages/RecuperarPassword/RecuperarPassword'

import Empresas from '../pages/Empresas/Empresas'
import Sucursales from '../pages/Sucursales/Sucursales'
import Generos from '../pages/Generos/Generos'
import EstatusUsuario from '../pages/EstatusUsuario/EstatusUsuario'
import Roles from '../pages/Roles/Roles'
import Modulos from '../pages/Modulos/Modulos'
import Menus from '../pages/Menus/Menus'
import Opciones from '../pages/Opciones/Opciones'
import Usuarios from '../pages/Usuarios/Usuarios'
import AsignarOpcionesRol from '../pages/AsignarOpcionesRol/AsignarOpcionesRol'

/**
 * Rutas de la aplicacion. TODO: una vez este el menu dinamico (ROLE_OPCION),
 * ocultar/mostrar los links de navegacion segun el permiso "Consultar" de cada Opcion.
 */
export default function AppRoutes() {
  return (
    <Routes>
      <Route path="/login" element={<Login />} />
      <Route path="/recuperar-password" element={<RecuperarPassword />} />

      <Route path="/bienvenida" element={<ProtectedRoute><Bienvenida /></ProtectedRoute>} />
      <Route path="/consola" element={<ProtectedRoute><Consola /></ProtectedRoute>} />
      <Route path="/perfil" element={<ProtectedRoute><Perfil /></ProtectedRoute>} />
      <Route path="/cambio-password" element={<ProtectedRoute><CambioPassword /></ProtectedRoute>} />

      {/* Parametros Generales */}
      <Route path="/empresas" element={<ProtectedRoute><Empresas /></ProtectedRoute>} />
      <Route path="/sucursales" element={<ProtectedRoute><Sucursales /></ProtectedRoute>} />
      <Route path="/generos" element={<ProtectedRoute><Generos /></ProtectedRoute>} />
      <Route path="/estatus-usuario" element={<ProtectedRoute><EstatusUsuario /></ProtectedRoute>} />
      <Route path="/roles" element={<ProtectedRoute><Roles /></ProtectedRoute>} />
      <Route path="/modulos" element={<ProtectedRoute><Modulos /></ProtectedRoute>} />
      <Route path="/menus" element={<ProtectedRoute><Menus /></ProtectedRoute>} />
      <Route path="/opciones" element={<ProtectedRoute><Opciones /></ProtectedRoute>} />

      {/* Acciones */}
      <Route path="/usuarios" element={<ProtectedRoute><Usuarios /></ProtectedRoute>} />
      <Route path="/asignar-opciones-rol" element={<ProtectedRoute><AsignarOpcionesRol /></ProtectedRoute>} />

      <Route path="*" element={<Navigate to="/login" replace />} />
    </Routes>
  )
}
