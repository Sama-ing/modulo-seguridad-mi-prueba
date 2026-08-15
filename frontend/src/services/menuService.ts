import { createCrudService } from './crudService'
import type { Menu } from '../types'

export const menuService = createCrudService<Menu>('menus')
