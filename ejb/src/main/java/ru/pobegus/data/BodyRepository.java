package ru.pobegus.data;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import ru.pobegus.model.Body;

import java.util.List;

@ApplicationScoped
public class BodyRepository {

    @Inject
    private EntityManager em;

    public Body findById(Long id) {
        return em.find(Body.class, id);
    }

    public List<Body> getAll(String sort) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Body> criteria = cb.createQuery(Body.class);
        Root<Body> body = criteria.from(Body.class);
        criteria.select(body).orderBy(cb.asc(body.get(sort)));

        return em.createQuery(criteria).getResultList();
    }

}
