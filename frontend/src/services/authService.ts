import api from './api'
import type { LoginRequest, LoginResponse } from '../types'

export const authService = {
  login: (data: LoginRequest) => api.post<LoginResponse>('/auth/login', data),
  // El backend identifica la sesion por el JWT que ya manda el interceptor
  // de api.ts -- no hace falta mandar el usuario en el body.
  logout: () => api.post('/auth/logout'),
}
