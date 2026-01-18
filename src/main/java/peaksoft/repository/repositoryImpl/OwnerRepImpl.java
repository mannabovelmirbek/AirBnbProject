package peaksoft.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.Owner;
import peaksoft.repository.OwnerRep;

import java.util.List;

public class OwnerRepImpl implements OwnerRep {
    @Override
    public void save(Owner owner) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(owner);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error saving owner: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public Owner findById(Long id) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            return em.find(Owner.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(Owner owner) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            Owner ownerToDelete = em.find(Owner.class, owner.getId()); // ИСПРАВЛЕНО
            if (ownerToDelete != null) {
                em.remove(ownerToDelete);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error deleting owner: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Owner> findAll() {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            return em.createQuery("select o from Owner o", Owner.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Owner> findOwnersByAgencyId(Long agencyId) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT o FROM Owner o " +
                                    "JOIN o.agencies a " +
                                    "WHERE a.id = :agencyId", Owner.class)
                    .setParameter("agencyId", agencyId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}