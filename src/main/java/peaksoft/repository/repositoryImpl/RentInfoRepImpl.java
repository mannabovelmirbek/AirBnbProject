package peaksoft.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.RentInfo;
import peaksoft.repository.RentInfoRep;

import java.time.LocalDate;
import java.util.List;

public class RentInfoRepImpl implements RentInfoRep {
    @Override
    public List<RentInfo> findByCheckOutBetween(LocalDate from, LocalDate to) {
        EntityManager em = HibernateConfig.getEntityManager();
        List<RentInfo> rents = em.createQuery(
                        "select r from RentInfo r " +
                                "where r.checkOut between :from and :to",
                        RentInfo.class
                ).setParameter("from", from)
                .setParameter("to", to)
                .getResultList();
        em.close();
        return rents;
    }

    @Override
    public Long countRentedHousesTodayByAgencyId(Long agencyId) {
        EntityManager em = HibernateConfig.getEntityManager();

        Long count = em.createQuery(
                        "select count(distinct r.house) from RentInfo r " +
                                "where r.agency.id = :id " +
                                "and r.checkIn <= current_date " +
                                "and r.checkOut >= current_date",
                        Long.class
                ).setParameter("id", agencyId)
                .getSingleResult();

        em.close();
        return count;
    }
}
