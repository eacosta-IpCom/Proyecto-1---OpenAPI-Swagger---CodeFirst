package com.acmoed.api.model;

import com.acmoed.api.dto.ActivoRequest;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Vulnerabilidad extends PanacheEntity {
    @NotBlank
    public String descripcion;

    @NotNull
    @Enumerated(EnumType.STRING)
    public Severidad severidad; //CRÍTICA, ALTA, MEDIA y BAJA

    @ManyToOne(optional = false)
    @JoinColumn(name = "activo_id")
    public Activo activo;

}
