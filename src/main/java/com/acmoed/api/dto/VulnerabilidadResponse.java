package com.acmoed.api.dto;

import com.acmoed.api.model.Severidad;

public class VulnerabilidadResponse {
    public Long id;
    public String descripcion;
    public Severidad severidad;
    public Long activoId;
}
