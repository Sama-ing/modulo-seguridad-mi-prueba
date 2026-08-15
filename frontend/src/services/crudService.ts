import api from './api'

/** Fabrica un servicio CRUD generico para un recurso REST /api/<resource>. */
export function createCrudService<T>(resource: string) {
  return {
    getAll: () => api.get<T[]>(`/${resource}`),
    getById: (id: number) => api.get<T>(`/${resource}/${id}`),
    create: (data: T) => api.post<T>(`/${resource}`, data),
    update: (id: number, data: T) => api.put<T>(`/${resource}/${id}`, data),
    remove: (id: number) => api.delete<void>(`/${resource}/${id}`),
  }
}
