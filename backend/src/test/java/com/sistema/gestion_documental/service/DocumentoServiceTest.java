package com.sistema.gestion_documental.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sistema.gestion_documental.dto.DocumentoResponseDto;
import com.sistema.gestion_documental.entity.Documento;
import com.sistema.gestion_documental.entity.EstadoConservacion;
import com.sistema.gestion_documental.entity.TipoSoporte;
import com.sistema.gestion_documental.repository.DocumentoRepository;
import com.sistema.gestion_documental.repository.EstadoConservacionRepository;
import com.sistema.gestion_documental.repository.TipoSoporteRepository;

@ExtendWith(MockitoExtension.class)
class DocumentoServiceTest {

    @Mock
    private DocumentoRepository documentoRepository;

    @Mock
    private TipoSoporteRepository tipoSoporteRepository;

    @Mock
    private EstadoConservacionRepository estadoConservacionRepository;

    @InjectMocks
    private DocumentoServiceImpl documentoService;

    @Test
    void shouldListDocumentsWithCatalogNames() {
        TipoSoporte soporte = new TipoSoporte(1, "Empastado");
        EstadoConservacion estado = new EstadoConservacion(2, "Bueno");
        Documento documento = new Documento();
        documento.setIdDocumento(10);
        documento.setCodigoSerie("SER-001");
        documento.setTituloDocumento("Acta de constitución");
        documento.setGestion(2024);
        documento.setFechaInicio(LocalDate.of(2024, 1, 1));
        documento.setFechaFin(LocalDate.of(2024, 12, 31));
        documento.setNumeroEjemplares(2);
        documento.setCantidadFojas(10);
        documento.setSoporte(soporte);
        documento.setEstadoConservacion(estado);
        documento.setObservaciones("Observación de prueba");

        when(documentoRepository.findAll()).thenReturn(List.of(documento));

        List<DocumentoResponseDto> resultado = documentoService.listar();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).tituloDocumento()).isEqualTo("Acta de constitución");
        assertThat(resultado.get(0).nombreSoporte()).isEqualTo("Empastado");
        assertThat(resultado.get(0).nombreEstado()).isEqualTo("Bueno");
    }
}
