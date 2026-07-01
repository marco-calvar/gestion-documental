package com.sistema.gestion_documental.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistema.gestion_documental.dto.DocumentoRequestDto;
import com.sistema.gestion_documental.dto.DocumentoResponseDto;
import com.sistema.gestion_documental.entity.Documento;
import com.sistema.gestion_documental.entity.EstadoConservacion;
import com.sistema.gestion_documental.entity.TipoSoporte;
import com.sistema.gestion_documental.repository.DocumentoRepository;
import com.sistema.gestion_documental.repository.EstadoConservacionRepository;
import com.sistema.gestion_documental.repository.TipoSoporteRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DocumentoServiceImpl implements DocumentoService {

    private final DocumentoRepository documentoRepository;
    private final TipoSoporteRepository tipoSoporteRepository;
    private final EstadoConservacionRepository estadoConservacionRepository;

    public DocumentoServiceImpl(
            DocumentoRepository documentoRepository,
            TipoSoporteRepository tipoSoporteRepository,
            EstadoConservacionRepository estadoConservacionRepository) {
        this.documentoRepository = documentoRepository;
        this.tipoSoporteRepository = tipoSoporteRepository;
        this.estadoConservacionRepository = estadoConservacionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentoResponseDto> listar() {
        return documentoRepository.findAll().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentoResponseDto obtenerPorId(Integer id) {
        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Documento no encontrado con id: " + id));
        return toResponseDto(documento);
    }

    @Override
    @Transactional
    public DocumentoResponseDto crear(DocumentoRequestDto dto) {
        Documento documento = new Documento();
        mapear(dto, documento);
        return toResponseDto(documentoRepository.save(documento));
    }

    @Override
    @Transactional
    public DocumentoResponseDto actualizar(Integer id, DocumentoRequestDto dto) {
        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Documento no encontrado con id: " + id));
        mapear(dto, documento);
        return toResponseDto(documentoRepository.save(documento));
    }

    @Override
    @Transactional
    public void eliminar(Integer id) {
        if (!documentoRepository.existsById(id)) {
            throw new EntityNotFoundException("Documento no encontrado con id: " + id);
        }
        documentoRepository.deleteById(id);
    }

    private void mapear(DocumentoRequestDto dto, Documento documento) {
        documento.setCodigoSerie(dto.codigoSerie());
        documento.setTituloDocumento(dto.tituloDocumento());
        documento.setGestion(dto.gestion());
        documento.setFechaInicio(dto.fechaInicio());
        documento.setFechaFin(dto.fechaFin());
        documento.setNumeroEjemplares(dto.numeroEjemplares());
        documento.setCantidadFojas(dto.cantidadFojas());
        documento.setObservaciones(dto.observaciones());

        TipoSoporte soporte = tipoSoporteRepository.findById(dto.idSoporte())
                .orElseThrow(() -> new EntityNotFoundException("Tipo de soporte no encontrado con id: " + dto.idSoporte()));
        documento.setSoporte(soporte);

        EstadoConservacion estado = estadoConservacionRepository.findById(dto.idEstado())
                .orElseThrow(() -> new EntityNotFoundException("Estado de conservación no encontrado con id: " + dto.idEstado()));
        documento.setEstadoConservacion(estado);
    }

    private DocumentoResponseDto toResponseDto(Documento documento) {
        return new DocumentoResponseDto(
                documento.getIdDocumento(),
                documento.getCodigoSerie(),
                documento.getTituloDocumento(),
                documento.getGestion(),
                documento.getFechaInicio(),
                documento.getFechaFin(),
                documento.getNumeroEjemplares(),
                documento.getCantidadFojas(),
                documento.getSoporte() != null ? documento.getSoporte().getId() : null,
                documento.getEstadoConservacion() != null ? documento.getEstadoConservacion().getId() : null,
                documento.getSoporte() != null ? documento.getSoporte().getNombre() : null,
                documento.getEstadoConservacion() != null ? documento.getEstadoConservacion().getNombre() : null,
                documento.getObservaciones());
    }
}
