package ru.pobegus.data;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import ru.pobegus.model.Transmission;

import java.util.List;

@ApplicationScoped
public class TransmissionRepository {

    @Inject
    private EntityManager em;

    public Transmission findById(Long id) {
        return em.find(Transmission.class, id);
    }

    public List<Transmission> getAll(String sort) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transmission> criteria = cb.createQuery(Transmission.class);
        Root<Transmission> transmission = criteria.from(Transmission.class);
        criteria.select(transmission).orderBy(cb.asc(transmission.get(sort)));

        return em.createQuery(criteria).getResultList();
    }

}
