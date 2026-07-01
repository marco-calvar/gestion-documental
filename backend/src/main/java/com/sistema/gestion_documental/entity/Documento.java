package com.sistema.gestion_documental.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Documentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_documento")
    private Integer idDocumento;

    @Column(name = "codigo_serie", nullable = false, length = 100)
    private String codigoSerie;

    @Column(name = "titulo_documento", nullable = false, length = 255)
    private String tituloDocumento;

    @Column(name = "gestion")
    private Integer gestion;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "numero_ejemplares")
    private Integer numeroEjemplares;

    @Column(name = "cantidad_fojas")
    private Integer cantidadFojas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_soporte", referencedColumnName = "id_soporte")
    private TipoSoporte soporte;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado", referencedColumnName = "id_estado")
    private EstadoConservacion estadoConservacion;

    @Column(name = "observaciones", columnDefinition = "VARCHAR(MAX)")
    private String observaciones;
}
