package com.sistema.gestion_documental.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistema.gestion_documental.entity.EstadoConservacion;
import com.sistema.gestion_documental.entity.TipoSoporte;
import com.sistema.gestion_documental.repository.EstadoConservacionRepository;
import com.sistema.gestion_documental.repository.TipoSoporteRepository;

@RestController
@RequestMapping("/api/catalogos")
@CrossOrigin(origins = "http://localhost:5173")
public class CatalogoController {

    private final TipoSoporteRepository tipoSoporteRepository;
    private final EstadoConservacionRepository estadoConservacionRepository;

    public CatalogoController(TipoSoporteRepository tipoSoporteRepository,
                             EstadoConservacionRepository estadoConservacionRepository) {
        this.tipoSoporteRepository = tipoSoporteRepository;
        this.estadoConservacionRepository = estadoConservacionRepository;
    }

    @GetMapping("/soportes")
    public List<TipoSoporte> listarSoportes() {
        return tipoSoporteRepository.findAll();
    }

    @GetMapping("/estados")
    public List<EstadoConservacion> listarEstados() {
        return estadoConservacionRepository.findAll();
    }
}
