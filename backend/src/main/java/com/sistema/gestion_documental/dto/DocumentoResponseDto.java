package com.sistema.gestion_documental.dto;

import java.time.LocalDate;

public record DocumentoResponseDto(
        Integer idDocumento,
        String codigoSerie,
        String tituloDocumento,
        Integer gestion,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        Integer numeroEjemplares,
        Integer cantidadFojas,
        Integer idSoporte,
        Integer idEstado,
        String nombreSoporte,
        String nombreEstado,
        String observaciones
) {
}
