package ru.pobegus.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import ru.pobegus.data.BodyRepository;
import ru.pobegus.model.Body;

import java.util.List;

@Stateless
public class BodyService {

    @Inject
    private EntityManager em;

    @Inject
    private BodyRepository bodyRepository;

    public void save(Body body) {
        if (body.getId() == null) em.persist(body);
        else em.merge(body);
    }

    public void delete(Body body) {
        em.remove(em.contains(body) ? body : em.merge(body));
    }

    public Body findById(Long id) {
        return bodyRepository.findById(id);
    }

    public List<Body> getAll(String sort) {
        return bodyRepository.getAll(sort);
    }

}
