import { useEffect, useState } from 'react'

const emptyForm = {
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

function DocumentoForm({ initialData, catalogos, onSubmit, onCancel, isEditing }) {
  const [form, setForm] = useState(emptyForm)

  useEffect(() => {
    setForm({
      ...emptyForm,
      ...initialData,
      idSoporte: initialData?.idSoporte ?? '',
      idEstado: initialData?.idEstado ?? '',
    })
  }, [initialData])

  const handleChange = (event) => {
    const { name, value } = event.target
    setForm((prev) => ({ ...prev, [name]: value }))
  }

  const handleSubmit = (event) => {
    event.preventDefault()
    const payload = {
      ...form,
      gestion: Number(form.gestion),
      numeroEjemplares: Number(form.numeroEjemplares),
      cantidadFojas: Number(form.cantidadFojas),
      idSoporte: Number(form.idSoporte),
      idEstado: Number(form.idEstado),
    }
    onSubmit(payload)
  }

  return (
    <form onSubmit={handleSubmit}>
      <h2>{isEditing ? 'Editar documento' : 'Registrar documento'}</h2>

      <label>
        Código de serie
        <input name="codigoSerie" value={form.codigoSerie} onChange={handleChange} required />
      </label>

      <label>
        Título del documento
        <input name="tituloDocumento" value={form.tituloDocumento} onChange={handleChange} required />
      </label>

      <label>
        Gestión
        <input name="gestion" type="number" value={form.gestion} onChange={handleChange} required />
      </label>

      <label>
        Fecha de inicio
        <input name="fechaInicio" type="date" value={form.fechaInicio} onChange={handleChange} required />
      </label>

      <label>
        Fecha de fin
        <input name="fechaFin" type="date" value={form.fechaFin} onChange={handleChange} required />
      </label>

      <label>
        Número de ejemplares
        <input name="numeroEjemplares" type="number" min="1" value={form.numeroEjemplares} onChange={handleChange} required />
      </label>

      <label>
        Cantidad de fojas
        <input name="cantidadFojas" type="number" min="1" value={form.cantidadFojas} onChange={handleChange} required />
      </label>

      <label>
        Soporte
        <select name="idSoporte" value={form.idSoporte} onChange={handleChange} required>
          <option value="">Seleccione un soporte</option>
          {catalogos.soportes.map((item) => (
            <option key={item.id} value={item.id}>
              {item.nombre}
            </option>
          ))}
        </select>
      </label>

      <label>
        Estado de conservación
        <select name="idEstado" value={form.idEstado} onChange={handleChange} required>
          <option value="">Seleccione un estado</option>
          {catalogos.estados.map((item) => (
            <option key={item.id} value={item.id}>
              {item.nombre}
            </option>
          ))}
        </select>
      </label>

      <label>
        Observaciones
        <textarea name="observaciones" value={form.observaciones} onChange={handleChange} />
      </label>

      <div className="actions">
        <button className="primary" type="submit">{isEditing ? 'Guardar cambios' : 'Registrar'}</button>
        {isEditing && (
          <button className="secondary" type="button" onClick={onCancel}>
            Cancelar
          </button>
        )}
      </div>
    </form>
  )
}

export default DocumentoForm
