package com.acmoed.api.error;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.*;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable exception) {

        if (exception instanceof NotFoundException) {
            ErrorResponse error = new ErrorResponse(
                    "https://api.acmoed.com/errors/not-found",
                    "Recurso no encontrado",
                    404,
                    exception.getMessage(),
                    ""
            );

            return Response.status(Response.Status.NOT_FOUND)
                    .entity(error)
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        ErrorResponse error = new ErrorResponse(
                "https://api.acmoed.com/errors/internal",
                "Error interno",
                500,
                exception.getMessage(),
                ""
        );

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}