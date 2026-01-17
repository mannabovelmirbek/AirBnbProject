package peaksoft.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.Agency;
import peaksoft.repository.AgencyRep;

import java.util.List;

public class AgencyRepImpl implements AgencyRep {

    @Override
    public void saveAgency(Agency agency) {
        EntityManager em =
                HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(agency);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Agency findById(Long id) {
        EntityManager em =
                HibernateConfig.getEntityManager();
        Agency agency = em.find(Agency.class, id);
        em.close();
        return agency;
    }

    @Override
    public List<Agency> findAll() {
        EntityManager em =
                HibernateConfig.getEntityManager();
        List<Agency> agencies = em.createQuery(
                "select a from Agency a", Agency.class
        ).getResultList();
        em.close();
        return agencies;
    }

    @Override
    public void update(Agency agency) {
        EntityManager em =
                HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.merge(agency);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void deleteById(Long id) {
        EntityManager em =
                HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        Agency agency = em.find(Agency.class, id);
        em.remove(agency);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Agency> findAllWithAddress() {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Agency> agencies = em.createQuery(
                "select a from Agency a join fetch a.address",
                Agency.class
        ).getResultList();
        em.close();
        return agencies;
    }
}
