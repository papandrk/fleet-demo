package com.fleet;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.net.URI;
import java.util.List;

@Path("/vessels")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VesselResource {

    @Inject
    private VesselService vesselService;

    @GET
    public List<Vessel> list(@QueryParam("flag") String flag) {
        if (flag != null && !flag.isBlank()) {
            return vesselService.findByFlag(flag);
        }
        return vesselService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getOne(@PathParam("id") Long id) {
        return vesselService.findById(id)
                .map(v -> Response.ok(v).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    public Response create(Vessel vessel) {
        if (vessel == null || vessel.getName() == null || vessel.getImoNumber() == null
                || !vessel.getImoNumber().startsWith("IMO")) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Valid name and IMO number (starting with IMO) are required\"}")
                    .build();
        }

        Vessel saved = vesselService.create(vessel);
        return Response.created(URI.create("/api/vessels/" + saved.getId()))
                .entity(saved)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Vessel incoming) {
        return vesselService.update(id, incoming)
                .map(updated -> Response.ok(updated).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        if (!vesselService.delete(id)) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
