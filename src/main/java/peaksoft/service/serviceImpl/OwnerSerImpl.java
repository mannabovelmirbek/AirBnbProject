package peaksoft.service.serviceImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.Agency;
import peaksoft.entity.House;
import peaksoft.entity.Owner;
import peaksoft.entity.RentInfo;
import peaksoft.repository.OwnerRep;
import peaksoft.repository.repositoryImpl.OwnerRepImpl;
import peaksoft.service.OwnerSer;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class OwnerSerImpl implements OwnerSer {
    OwnerRep ownerRep = new OwnerRepImpl();

    @Override
    public void save(Owner owner) {
        if (Period.between(owner.getDateOfBirth(), LocalDate.now()).getYears() < 18) {
            throw new RuntimeException("Owner age must be 18+");
        }
        ownerRep.save(owner);
    }

    @Override
    public Owner findById(Long id) {
        return ownerRep.findById(id);
    }

    @Override
    public void delete(Owner owner) {
        ownerRep.delete(owner);
    }

    @Override
    public List<Owner> findAll() {
        return ownerRep.findAll();
    }

    @Override
    public List<Owner> findOwnersByAgencyId(Long agencyId) {
        return ownerRep.findOwnersByAgencyId(agencyId);
    }

    public void saveOwnerWithHouse(Owner owner, House house) {
        if (Period.between(owner.getDateOfBirth(), LocalDate.now()).getYears() < 18) {
            throw new RuntimeException("Owner age must be 18+");
        }
        owner.getHouses().add(house);
        house.setOwner(owner);
        ownerRep.save(owner);
    }

    public void assignOwnerToAgency(Long ownerId, Long agencyId) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            Owner owner = em.find(Owner.class, ownerId);
            Agency agency = em.find(Agency.class, agencyId);

            if (owner == null || agency == null) {
                throw new RuntimeException("Owner or Agency not found");
            }

            owner.getAgencies().add(agency);
            agency.getOwners().add(owner);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error assigning owner to agency: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void deleteOwner(Long ownerId) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            Owner owner = em.find(Owner.class, ownerId);

            if (owner == null) {
                throw new RuntimeException("Owner not found");
            }

            for (House house : owner.getHouses()) {
                List<RentInfo> rents = house.getRentInfos();

                if (rents != null && !rents.isEmpty()) {
                    for (RentInfo rent : rents) {
                        if (rent.getCheckOut().isAfter(LocalDate.now())) {
                            throw new RuntimeException("Owner has active rent");
                        }
                        em.remove(rent);
                    }
                }
                em.remove(house);
            }
            em.remove(owner);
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

    // ИСПРАВЛЕНО: добавлен пробел между фамилией и возрастом
    public void printOwnerNamesAndAges() {
        List<Owner> owners = ownerRep.findAll();

        for (Owner o : owners) {
            int age = Period.between(
                    o.getDateOfBirth(),
                    LocalDate.now()
            ).getYears();
            System.out.println(
                    o.getFirstName() + " " + o.getLastName() + " " + age // ИСПРАВЛЕНО
            );
        }
    }
}