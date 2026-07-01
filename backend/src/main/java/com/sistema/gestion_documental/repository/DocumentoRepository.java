package com.sistema.gestion_documental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistema.gestion_documental.entity.Documento;

@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Integer> {
}
