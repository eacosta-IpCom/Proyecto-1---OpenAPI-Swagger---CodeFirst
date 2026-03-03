package com.acmoed.api.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Activo extends PanacheEntity {
    @NotBlank
    public String nombre;

    @NotNull
    @Enumerated(EnumType.STRING)
    public Criticidad criticidad; //ALTA, MEDIA y BAJA
}
