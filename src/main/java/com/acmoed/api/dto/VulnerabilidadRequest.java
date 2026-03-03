package com.acmoed.api.dto;

import com.acmoed.api.model.Criticidad;
import com.acmoed.api.model.Severidad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class VulnerabilidadRequest {
    @NotBlank
    public String descripcion;

    @NotNull
    public Severidad severidad;

    @NotNull
    public Long activoId;
}
