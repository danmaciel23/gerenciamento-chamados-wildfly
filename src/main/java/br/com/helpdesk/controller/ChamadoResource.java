
package br.com.helpdesk.controller;

import br.com.helpdesk.model.Chamado;
import br.com.helpdesk.service.ChamadoService;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/chamados")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class ChamadoResource {

    @EJB
    private ChamadoService chamadoService;

    // GET /api/chamados
    // Listar todos os chamados
    @GET
    public Response listarTodos() {
        return Response.ok(chamadoService.listarTodos()).build();
    }

    // GET /api/chamados/{id}
    // Buscar chamado por ID
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {

        Chamado chamado = chamadoService.buscarPorId(id);

        if (chamado == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Chamado não encontrado.")
                    .build();
        }

        return Response.ok(chamado).build();
    }

    // POST /api/chamados
    // Cadastrar chamado
    @POST
    public Response cadastrar(Chamado chamado) {

        try {
            Chamado novoChamado = chamadoService.cadastrar(chamado);

            return Response.status(Response.Status.CREATED)
                    .entity(novoChamado)
                    .build();

        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
    }

    // PUT /api/chamados/{id}
    // Atualizar dados do chamado
    @PUT
    @Path("/{id}")
    public Response atualizar(
            @PathParam("id") Long id,
            Chamado dadosAtualizados) {

        try {
            Chamado chamado = chamadoService.atualizar(id, dadosAtualizados);

            if (chamado == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Chamado não encontrado.")
                        .build();
            }

            return Response.ok(chamado).build();

        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
    }

    // PATCH /api/chamados/{id}/status
    // Atualizar somente o status
    @PATCH
    @Path("/{id}/status")
    public Response atualizarStatus(
            @PathParam("id") Long id,
            String novoStatus) {

        try {
            Chamado chamado = chamadoService.atualizarStatus(
                    id,
                    novoStatus.replace("\"", "")
            );

            if (chamado == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Chamado não encontrado.")
                        .build();
            }

            return Response.ok(chamado).build();

        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
    }

    // DELETE /api/chamados/{id}
    // Excluir chamado
    @DELETE
    @Path("/{id}")
    public Response excluir(@PathParam("id") Long id) {

        boolean excluido = chamadoService.excluir(id);

        if (!excluido) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Chamado não encontrado.")
                    .build();
        }

        return Response.noContent().build();
    }
}
