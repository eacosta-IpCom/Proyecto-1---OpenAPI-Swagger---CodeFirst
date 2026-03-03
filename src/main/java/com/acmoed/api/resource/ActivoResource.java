package com.acmoed.api.resource;

import com.acmoed.api.dto.ActivoRequest;
import com.acmoed.api.dto.ActivoResponse;
import com.acmoed.api.model.Activo;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/v1/activos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ActivoResource {

    //Listar todos los activos
    @GET
    public List<ActivoResponse> listarActivos() {
        return Activo.<Activo>listAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    //Listar activo por ID
    @GET
    @Path("/{id}")
    public ActivoResponse obtenerActivo(@PathParam("id") Long id) {
        Activo activo = Activo.findById(id);
        if (activo == null) {
            throw new NotFoundException();
        }
        return toResponse(activo);
    }

    //Crear nuevo activo
    @POST
    @Transactional
    public Response crear(@Valid ActivoRequest request) {

        Activo activo = new Activo();
        activo.nombre = request.nombre;
        activo.criticidad = request.criticidad;

        activo.persist();

        return Response.status(Response.Status.CREATED)
                .entity(toResponse(activo))
                .build();
    }

    //Eliminar activo por ID
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response eliminar(@PathParam("id") Long id) {

        Activo activo = Activo.findById(id);
        if (activo == null) {
            throw new NotFoundException();
        }

        activo.delete();
        return Response.noContent().build();
    }

    //Convierte una entidad (Activo) en un DTO de respuesta (ActivoResponse)
    //Activo = modelo de base de datos
    //ActivoResponse = lo que exponemos en la API
    private ActivoResponse toResponse(Activo activo) {
        ActivoResponse response = new ActivoResponse();
        response.id = activo.id;
        response.nombre = activo.nombre;
        response.criticidad = activo.criticidad;
        return response;
    }

}
