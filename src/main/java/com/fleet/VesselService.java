package com.fleet;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Stateless
public class VesselService {

    @PersistenceContext(unitName = "fleetPU")
    private EntityManager em;

    public List<Vessel> findAll() {
        return em.createQuery("SELECT v FROM Vessel v ORDER BY v.id", Vessel.class)
                 .getResultList();
    }

    public List<Vessel> findByFlag(String flagCode) {
        return em.createQuery("SELECT v FROM Vessel v WHERE v.flagCode = :flag ORDER BY v.name", Vessel.class)
                 .setParameter("flag", flagCode)
                 .getResultList();
    }

    public Optional<Vessel> findById(Long id) {
        return Optional.ofNullable(em.find(Vessel.class, id));
    }

    public Vessel create(Vessel vessel) {
        em.persist(vessel);
        return vessel;
    }

    public Optional<Vessel> update(Long id, Vessel incoming) {
        Vessel existing = em.find(Vessel.class, id);
        if (existing == null) {
            return Optional.empty();
        }

        existing.setName(incoming.getName());
        existing.setFlagCode(incoming.getFlagCode());
        existing.setImoNumber(incoming.getImoNumber());

        return Optional.of(existing);
    }

    public boolean delete(Long id) {
        Vessel existing = em.find(Vessel.class, id);
        if (existing == null) {
            return false;
        }
        em.remove(existing);
        return true;
    }
}
