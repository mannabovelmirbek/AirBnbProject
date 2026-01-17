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
        em.getTransaction().begin();
        ;
        em.persist(owner);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Owner findById(Long id) {
        EntityManager em = HibernateConfig.getEntityManager();
        Owner owner = em.find(Owner.class, id);
        em.close();
        return owner;
    }

    @Override
    public void delete(Owner owner) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        Owner owner1 = em.find(Owner.class, owner);
        em.remove(owner1);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Owner> findAll() {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Owner> owners = em.createQuery(
                "select a from Owner a", Owner.class
        ).getResultList();
        em.close();
        return owners;
    }

    @Override
    public List<Owner> findOwnersByAgencyId(Long agencyId) {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Owner> owners = em.createQuery(
                        "SELECT o FROM Owner o " +
                                "JOIN o.agencies a " +
                                "WHERE a.id = :agencyId", Owner.class)
                .setParameter("agencyId", agencyId)
                .getResultList();
        em.close();
        return owners;
    }
}
