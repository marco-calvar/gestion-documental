package com.sistema.gestion_documental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistema.gestion_documental.entity.EstadoConservacion;

@Repository
public interface EstadoConservacionRepository extends JpaRepository<EstadoConservacion, Integer> {
}
