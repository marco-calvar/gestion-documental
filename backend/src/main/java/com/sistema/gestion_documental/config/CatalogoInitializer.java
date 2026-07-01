package com.sistema.gestion_documental.config;

import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.sistema.gestion_documental.entity.EstadoConservacion;
import com.sistema.gestion_documental.entity.TipoSoporte;
import com.sistema.gestion_documental.repository.EstadoConservacionRepository;
import com.sistema.gestion_documental.repository.TipoSoporteRepository;

@Component
public class CatalogoInitializer implements ApplicationRunner {

    private final TipoSoporteRepository tipoSoporteRepository;
    private final EstadoConservacionRepository estadoConservacionRepository;

    public CatalogoInitializer(TipoSoporteRepository tipoSoporteRepository,
                              EstadoConservacionRepository estadoConservacionRepository) {
        this.tipoSoporteRepository = tipoSoporteRepository;
        this.estadoConservacionRepository = estadoConservacionRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        seedSoportes();
        seedEstados();
    }

    private void seedSoportes() {
        List<String> nombres = List.of("Empastado", "Anillado", "Suelto");
        for (String nombre : nombres) {
            boolean existe = tipoSoporteRepository.findAll().stream()
                    .anyMatch(soporte -> soporte.getNombre() != null
                            && soporte.getNombre().equalsIgnoreCase(nombre));
            if (!existe) {
                TipoSoporte soporte = new TipoSoporte();
                soporte.setNombre(nombre);
                tipoSoporteRepository.save(soporte);
            }
        }
    }

    private void seedEstados() {
        List<String> nombres = List.of("Bueno", "Regular", "Malo");
        for (String nombre : nombres) {
            boolean existe = estadoConservacionRepository.findAll().stream()
                    .anyMatch(estado -> estado.getNombre() != null
                            && estado.getNombre().equalsIgnoreCase(nombre));
            if (!existe) {
                EstadoConservacion estado = new EstadoConservacion();
                estado.setNombre(nombre);
                estadoConservacionRepository.save(estado);
            }
        }
    }
}
