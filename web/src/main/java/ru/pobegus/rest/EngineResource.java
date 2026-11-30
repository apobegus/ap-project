package ru.pobegus.rest;

import jakarta.ejb.EJB;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import ru.pobegus.model.Engine;
import ru.pobegus.service.EngineService;

import java.util.List;

@Path("/rest-engine")
public class EngineResource {

    @EJB
    EngineService engineService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Engine> engineList() {
        return engineService.getAll("id");
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Engine getEngine(@PathParam("id") String id) {
        return engineService.findById(Long.parseLong(id));
    }

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_JSON)
    public String saveEngine(Engine engine) {
        engineService.save(engine);
        return engine.toString();
    }

    @DELETE
    @Path("/{id}")
    public String deleteEngine(@PathParam("id") String id) {
        Engine engine = engineService.findById(Long.parseLong(id));
        engineService.delete(engine);

        return "OK";
    }

}
