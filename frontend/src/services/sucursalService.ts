import { createCrudService } from './crudService'
import type { Sucursal } from '../types'

export const sucursalService = createCrudService<Sucursal>('sucursales')
