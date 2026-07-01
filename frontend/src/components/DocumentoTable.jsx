function DocumentoTable({ documentos, onEdit, onDelete }) {
  return (
    <table>
      <thead>
        <tr>
          <th>Código</th>
          <th>Título</th>
          <th>Gestión</th>
          <th>Soporte</th>
          <th>Estado</th>
          <th>Acciones</th>
        </tr>
      </thead>
      <tbody>
        {documentos.map((documento) => (
          <tr key={documento.idDocumento}>
            <td>{documento.codigoSerie}</td>
            <td>{documento.tituloDocumento}</td>
            <td>{documento.gestion}</td>
            <td>{documento.nombreSoporte}</td>
            <td>{documento.nombreEstado}</td>
            <td>
              <div className="actions">
                <button className="secondary" type="button" onClick={() => onEdit(documento)}>
                  Editar
                </button>
                <button className="danger" type="button" onClick={() => onDelete(documento.idDocumento)}>
                  Eliminar
                </button>
              </div>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}

export default DocumentoTable
