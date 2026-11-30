package ru.pobegus.rest;

import jakarta.ejb.EJB;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import ru.pobegus.model.Car;
import ru.pobegus.service.CarService;

import java.util.List;

@Path("/rest-car")
public class CarResource {

    @EJB
    CarService carService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Car> carList() {
        return carService.getAll("id");
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Car getCar(@PathParam("id") String id) {
        return carService.findById(Long.parseLong(id));
    }

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_JSON)
    public String saveCar(Car car) {
        carService.save(car);
        return car.toString();
    }

    @DELETE
    @Path("/{id}")
    public String deleteCar(@PathParam("id") String id) {
        Car car = carService.findById(Long.parseLong(id));
        carService.delete(car);

        return "OK";
    }

}
