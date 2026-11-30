package ru.pobegus.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import ru.pobegus.data.TransmissionRepository;
import ru.pobegus.model.Transmission;

import java.util.List;

@Stateless
public class TransmissionService {

    @Inject
    private EntityManager em;

    @Inject
    private TransmissionRepository transmissionRepository;

    public void save(Transmission transmission) {
        if (transmission.getId() == null) em.persist(transmission);
        else em.merge(transmission);
    }

    public void delete(Transmission transmission) {
        em.remove(em.contains(transmission) ? transmission : em.merge(transmission));
    }

    public Transmission findById(Long id) {
        return transmissionRepository.findById(id);
    }

    public List<Transmission> getAll(String sort) {
        return transmissionRepository.getAll(sort);
    }
}
