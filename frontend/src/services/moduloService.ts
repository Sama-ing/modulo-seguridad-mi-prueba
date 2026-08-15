import { createCrudService } from './crudService'
import type { Modulo } from '../types'

export const moduloService = createCrudService<Modulo>('modulos')
