package ru.pobegus.rest;

import jakarta.ejb.EJB;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import ru.pobegus.model.Body;
import ru.pobegus.service.BodyService;

import java.util.List;

@Path("/rest-body")
public class BodyResource {

    @EJB
    BodyService bodyService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Body> bodyList() {
        return bodyService.getAll("id");
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Body getBody(@PathParam("id") String id) {
        return bodyService.findById(Long.parseLong(id));
    }

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_JSON)
    public String saveBody(Body body) {
        bodyService.save(body);
        return body.toString();
    }

    @DELETE
    @Path("/{id}")
    public String deleteBody(@PathParam("id") String id) {
        Body body = bodyService.findById(Long.parseLong(id));
        bodyService.delete(body);

        return "OK";
    }

}
