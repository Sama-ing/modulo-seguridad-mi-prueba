import { createCrudService } from './crudService'
import type { Genero } from '../types'

export const generoService = createCrudService<Genero>('generos')
