import { useEffect, useState } from 'react'
import './App.css'
import DocumentoForm from './components/DocumentoForm'
import DocumentoTable from './components/DocumentoTable'
import {
  createDocumento,
  deleteDocumento,
  getCatalogos,
  getDocumentos,
  updateDocumento,
} from './services/documentoService'

const initialFormState = {
  codigoSerie: '',
  tituloDocumento: '',
  gestion: new Date().getFullYear(),
  fechaInicio: '',
  fechaFin: '',
  numeroEjemplares: 1,
  cantidadFojas: 1,
  idSoporte: '',
  idEstado: '',
  observaciones: '',
}

function App() {
  const [documentos, setDocumentos] = useState([])
  const [catalogos, setCatalogos] = useState({ soportes: [], estados: [] })
  const [selectedDocumento, setSelectedDocumento] = useState(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const cargarDatos = async () => {
    try {
      setLoading(true)
      const [documentosData, catalogosData] = await Promise.all([
        getDocumentos(),
        getCatalogos(),
      ])
      setDocumentos(documentosData)
      setCatalogos(catalogosData)
      setError('')
    } catch (err) {
      setError('No se pudo conectar con el backend. Verifica que Spring Boot esté ejecutándose.')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    cargarDatos()
  }, [])

  const handleSubmit = async (formData) => {
    try {
      if (selectedDocumento) {
        await updateDocumento(selectedDocumento.idDocumento, formData)
      } else {
        await createDocumento(formData)
      }
      setSelectedDocumento(null)
      await cargarDatos()
    } catch (err) {
      setError('No se pudo guardar el documento.')
    }
  }

  const handleDelete = async (id) => {
    if (!window.confirm('¿Desea eliminar este documento?')) return
    try {
      await deleteDocumento(id)
      await cargarDatos()
    } catch (err) {
      setError('No se pudo eliminar el documento.')
    }
  }

  return (
    <div className="app-shell">
      <header className="app-header">
        <div>
          <p className="eyebrow">Sistema de Gestión Documental</p>
          <h1>Gestión de documentos</h1>
          <p>Registra, edita y elimina documentos con soporte y estado de conservación.</p>
        </div>
      </header>

      {error && <div className="alert">{error}</div>}

      <main className="content-grid">
        <section className="panel">
          <DocumentoForm
            initialData={selectedDocumento ?? initialFormState}
            catalogos={catalogos}
            onSubmit={handleSubmit}
            onCancel={() => setSelectedDocumento(null)}
            isEditing={Boolean(selectedDocumento)}
          />
        </section>

        <section className="panel">
          <div className="panel-header">
            <h2>Documentos registrados</h2>
            <span>{documentos.length} registros</span>
          </div>

          {loading ? (
            <p className="empty">Cargando documentos...</p>
          ) : documentos.length === 0 ? (
            <p className="empty">Aún no hay documentos registrados.</p>
          ) : (
            <DocumentoTable
              documentos={documentos}
              onEdit={setSelectedDocumento}
              onDelete={handleDelete}
            />
          )}
        </section>
      </main>
    </div>
  )
}

export default App
