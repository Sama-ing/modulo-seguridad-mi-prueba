import { createCrudService } from './crudService'
import type { StatusUsuario } from '../types'

export const statusUsuarioService = createCrudService<StatusUsuario>('estatus-usuario')
