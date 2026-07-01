import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8081/api',
  timeout: 10000,
})

export const getDocumentos = async () => {
  const { data } = await api.get('/documentos')
  return data
}

export const getCatalogos = async () => {
  const [soportesRes, estadosRes] = await Promise.all([
    api.get('/catalogos/soportes'),
    api.get('/catalogos/estados'),
  ])

  return {
    soportes: soportesRes.data,
    estados: estadosRes.data,
  }
}

export const createDocumento = async (payload) => {
  const { data } = await api.post('/documentos', payload)
  return data
}

export const updateDocumento = async (id, payload) => {
  const { data } = await api.put(`/documentos/${id}`, payload)
  return data
}

export const deleteDocumento = async (id) => {
  await api.delete(`/documentos/${id}`)
}
