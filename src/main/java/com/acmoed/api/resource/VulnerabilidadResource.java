package com.acmoed.api.resource;

import com.acmoed.api.dto.VulnerabilidadRequest;
import com.acmoed.api.dto.VulnerabilidadResponse;
import com.acmoed.api.model.Activo;
import com.acmoed.api.model.Vulnerabilidad;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/v1/vulnerabilidades")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VulnerabilidadResource {

    //Listar todas las vulnerabilidades
    @GET
    public List<VulnerabilidadResponse> listarVulnerabilidades() {
        return Vulnerabilidad.<Vulnerabilidad>listAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    //Crear una vulnerabilidad
    @POST
    @Transactional
    public Response crearVulnerabilidad(@Valid VulnerabilidadRequest request) {

        Activo activo = Activo.findById(request.activoId);
        if (activo == null) {
            throw new NotFoundException("Activo no encontrado");
        }

        Vulnerabilidad vulnerabilidad = new Vulnerabilidad();
        vulnerabilidad.descripcion = request.descripcion;
        vulnerabilidad.severidad = request.severidad;
        vulnerabilidad.activo = activo;

        vulnerabilidad.persist();

        return Response.status(Response.Status.CREATED)
                .entity(toResponse(vulnerabilidad))
                .build();
    }

    private VulnerabilidadResponse toResponse(Vulnerabilidad vulnerabilidad) {
        VulnerabilidadResponse response = new VulnerabilidadResponse();
        response.id = vulnerabilidad.id;
        response.descripcion = vulnerabilidad.descripcion;
        response.severidad = vulnerabilidad.severidad;
        response.activoId = vulnerabilidad.activo.id;
        return response;
    }
}