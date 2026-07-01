package com.sistema.gestion_documental.dto;

import java.time.LocalDate;

public record DocumentoRequestDto(
        String codigoSerie,
        String tituloDocumento,
        Integer gestion,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        Integer numeroEjemplares,
        Integer cantidadFojas,
        Integer idSoporte,
        Integer idEstado,
        String observaciones
) {
}
