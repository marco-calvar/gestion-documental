package com.sistema.gestion_documental.service;

import java.util.List;

import com.sistema.gestion_documental.dto.DocumentoRequestDto;
import com.sistema.gestion_documental.dto.DocumentoResponseDto;

public interface DocumentoService {
    List<DocumentoResponseDto> listar();

    DocumentoResponseDto obtenerPorId(Integer id);

    DocumentoResponseDto crear(DocumentoRequestDto dto);

    DocumentoResponseDto actualizar(Integer id, DocumentoRequestDto dto);

    void eliminar(Integer id);
}
