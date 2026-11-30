package ru.pobegus.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import ru.pobegus.data.CarRepository;
import ru.pobegus.model.Car;

import java.util.List;

@Stateless
public class CarService {

    @Inject
    private EntityManager em;

    @Inject
    private CarRepository carRepository;

    public void save(Car car) {
        if (car.getId() == null) em.persist(car);
        else em.merge(car);
    }

    public void delete(Car car) {
        em.remove(em.contains(car) ? car : em.merge(car));
    }

    public Car findById(Long id) {
        return carRepository.findById(id);
    }

    public List<Car> getAll(String sort) {
        return carRepository.getAll(sort);
    }

}
