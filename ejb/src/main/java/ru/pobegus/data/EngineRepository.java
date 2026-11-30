package ru.pobegus.data;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import ru.pobegus.model.Engine;

import java.util.List;

@ApplicationScoped
public class EngineRepository {

    @Inject
    private EntityManager em;

    public Engine findById(Long id) {
        return em.find(Engine.class, id);
    }

    public List<Engine> getAll(String sort) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Engine> criteria = cb.createQuery(Engine.class);
        Root<Engine> engine = criteria.from(Engine.class);
        criteria.select(engine).orderBy(cb.asc(engine.get(sort)));

        return em.createQuery(criteria).getResultList();
    }

}
