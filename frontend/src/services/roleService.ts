import { createCrudService } from './crudService'
import type { Role } from '../types'

export const roleService = createCrudService<Role>('roles')
