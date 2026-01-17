package peaksoft.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.House;
import peaksoft.repository.HouseRep;


import java.time.LocalDate;
import java.util.List;

public class HouseRepImpl implements HouseRep {
    @Override
    public void save(House house) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(house);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public House findById(Long id) {
        EntityManager em = HibernateConfig.getEntityManager();
        House house = em.find(House.class, id);
        em.close();
        return house;
    }

    @Override
    public List<House> findAll() {
        EntityManager em = HibernateConfig.getEntityManager();
        List<House> houses = em.createQuery(
                "select a from House a", House.class
        ).getResultList();
        em.close();
        return houses;
    }

    @Override
    public void update(House house) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.merge(house);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(House house) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        House house1 = em.find(House.class, house.getId());
        em.remove(house1);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<House> findHouseByRegion(String region) {
        EntityManager em = HibernateConfig.getEntityManager();

        List<House> houses = em.createQuery(
                "select h from House h where h.address.region = :region",
                House.class
        ).setParameter("region", region).getResultList();
        em.close();
        return houses;
    }

    @Override
    public List<House> findHouseByAgencyId(Long agencyId) {
        EntityManager em = HibernateConfig.getEntityManager();
        List<House> houses = em.createQuery(
                        "SELECT DISTINCT r.house " +
                                "FROM RentInfo r " +
                                "WHERE r.agency.id = :agencyId",
                        House.class
                )
                .setParameter("agencyId", agencyId)
                .getResultList();
        em.close();
        return houses;
    }

    @Override
    public List<House> findHousesByOwnerId(Long ownerId) {
        EntityManager em = HibernateConfig.getEntityManager();
        List<House> houses = em.createQuery(
                "select h from House h where h.owner.id = :id",
                House.class
        ).setParameter("id", ownerId).getResultList();
        em.close();
        return houses;
    }

    @Override
    public List<House> findHousesByCheckInBetween(LocalDate from, LocalDate to) {
        EntityManager em = HibernateConfig.getEntityManager();

        List<House> houses = em.createQuery(
                "select distinct r.house from RentInfo r " +
                        "where r.checkIn between :from and :to",
                House.class
        ).setParameter("from", from).setParameter("to", to).getResultList();
        em.close();
        return houses;
    }
}
