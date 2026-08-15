import { createCrudService } from './crudService'
import type { Opcion } from '../types'

export const opcionService = createCrudService<Opcion>('opciones')
