package ru.pobegus.rest;

import jakarta.ejb.EJB;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import ru.pobegus.model.Transmission;
import ru.pobegus.service.TransmissionService;

import java.util.List;

@Path("/rest-transmission")
public class TransmissionResource {

    @EJB
    TransmissionService transmissionService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Transmission> transmissionList() {
        return transmissionService.getAll("id");
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Transmission getTransmission(@PathParam("id") String id) {
        return transmissionService.findById(Long.parseLong(id));
    }

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_JSON)
    public String saveTransmission(Transmission transmission) {
        transmissionService.save(transmission);
        return transmission.toString();
    }

    @DELETE
    @Path("/{id}")
    public String deleteTransmission(@PathParam("id") String id) {
        Transmission transmission = transmissionService.findById(Long.parseLong(id));
        transmissionService.delete(transmission);

        return "OK";
    }

}
