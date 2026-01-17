package peaksoft.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.Address;
import peaksoft.repository.AddressRep;

import java.util.List;

public class AddressRepImpl implements AddressRep {
    @Override
    public List<Address> findAllWithAgency() {
        EntityManager em = HibernateConfig.getEntityManager();

        List<Address> addresses = em.createQuery(
                "select a from Address a join fetch a.agency",
                Address.class
        ).getResultList();
        em.close();
        return addresses;
    }

    @Override
    public void update(Address address) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.merge(address);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Long countAgenciesByCity(String city) {
        EntityManager em = HibernateConfig.getEntityManager();
        Long count = em.createQuery(
                "select count(a) from Agency a where a.address.city = :city",
                Long.class
        ).setParameter("city", city).getSingleResult();
        em.close();
        return count;
    }

    @Override
    public boolean existsByStreetExceptId(String street, Long id) {
        EntityManager em = HibernateConfig.getEntityManager();

        Long count = em.createQuery(
                        "select count(a) from Address a where a.street = :street and a.id <> :id",
                        Long.class
                )
                .setParameter("street", street)
                .setParameter("id", id)
                .getSingleResult();

        em.close();
        return count > 0;
    }
}
