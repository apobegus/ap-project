package ru.pobegus.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import ru.pobegus.data.EngineRepository;
import ru.pobegus.model.Engine;

import java.util.List;

@Stateless
public class EngineService {

    @Inject
    private EntityManager em;

    @Inject
    private EngineRepository engineRepository;

    public void save(Engine engine) {
        if (engine.getId() == null) em.persist(engine);
        else em.merge(engine);
    }

    public void delete(Engine engine) {
        em.remove(em.contains(engine) ? engine : em.merge(engine));
    }

    public Engine findById(Long id) {
        return engineRepository.findById(id);
    }

    public List<Engine> getAll(String sort) {
        return engineRepository.getAll(sort);
    }

}
