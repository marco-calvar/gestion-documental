package com.sistema.gestion_documental.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.sistema.gestion_documental.dto.DocumentoRequestDto;
import com.sistema.gestion_documental.dto.DocumentoResponseDto;
import com.sistema.gestion_documental.service.DocumentoService;

@RestController
@RequestMapping("/api/documentos")
@CrossOrigin(origins = "http://localhost:5173")
public class DocumentoController {

    private final DocumentoService documentoService;

    public DocumentoController(DocumentoService documentoService) {
        this.documentoService = documentoService;
    }

    @GetMapping
    public List<DocumentoResponseDto> listar() {
        return documentoService.listar();
    }

    @GetMapping("/{id}")
    public DocumentoResponseDto obtenerPorId(@PathVariable Integer id) {
        return documentoService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentoResponseDto crear(@RequestBody DocumentoRequestDto dto) {
        return documentoService.crear(dto);
    }

    @PutMapping("/{id}")
    public DocumentoResponseDto actualizar(@PathVariable Integer id, @RequestBody DocumentoRequestDto dto) {
        return documentoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        documentoService.eliminar(id);
    }
}
