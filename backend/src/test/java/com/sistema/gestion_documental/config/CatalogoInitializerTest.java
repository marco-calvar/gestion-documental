package com.sistema.gestion_documental.config;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sistema.gestion_documental.repository.EstadoConservacionRepository;
import com.sistema.gestion_documental.repository.TipoSoporteRepository;

@ExtendWith(MockitoExtension.class)
class CatalogoInitializerTest {

    @Mock
    private TipoSoporteRepository tipoSoporteRepository;

    @Mock
    private EstadoConservacionRepository estadoConservacionRepository;

    @InjectMocks
    private CatalogoInitializer catalogoInitializer;

    @Test
    void shouldSeedDefaultCatalogValuesWhenRepositoryIsEmpty() {
        when(tipoSoporteRepository.findAll()).thenReturn(Collections.emptyList());
        when(estadoConservacionRepository.findAll()).thenReturn(Collections.emptyList());

        catalogoInitializer.run(new org.springframework.boot.DefaultApplicationArguments(new String[0]));

        verify(tipoSoporteRepository, times(3)).save(org.mockito.ArgumentMatchers.any());
        verify(estadoConservacionRepository, times(3)).save(org.mockito.ArgumentMatchers.any());
    }
}
