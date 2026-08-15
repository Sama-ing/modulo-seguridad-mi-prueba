import { createCrudService } from './crudService'
import type { Empresa } from '../types'

export const empresaService = createCrudService<Empresa>('empresas')
