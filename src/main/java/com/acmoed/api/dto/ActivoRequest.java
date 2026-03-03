package com.acmoed.api.dto;

import com.acmoed.api.model.Criticidad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ActivoRequest {

    @NotBlank
    public String nombre;

    @NotNull
    public Criticidad criticidad;
}
