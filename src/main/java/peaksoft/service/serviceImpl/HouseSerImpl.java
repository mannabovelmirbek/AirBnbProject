package peaksoft.service.serviceImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.House;
import peaksoft.entity.RentInfo;
import peaksoft.repository.HouseRep;
import peaksoft.repository.repositoryImpl.HouseRepImpl;
import peaksoft.service.HouseSer;

import java.time.LocalDate;
import java.util.List;

public class HouseSerImpl implements HouseSer {
    HouseRep houseRep = new HouseRepImpl();

    @Override
    public void save(House house) {
        houseRep.save(house);
    }

    @Override
    public House findById(Long id) {
        return houseRep.findById(id);
    }

    @Override
    public List<House> findAll() {
        return houseRep.findAll();
    }

    @Override
    public void update(House house) {
        houseRep.update(house);
    }

    @Override
    public void delete(House house) {
        houseRep.delete(house);
    }

    @Override
    public List<House> findHouseByRegion(String region) {
        return houseRep.findHouseByRegion(region);
    }

    @Override
    public List<House> findHouseByAgencyId(Long agencyId) {
        return houseRep.findHouseByAgencyId(agencyId);
    }

    @Override
    public List<House> findHousesByOwnerId(Long ownerId) {
        return houseRep.findHousesByOwnerId(ownerId);
    }

    @Override
    public List<House> findHousesByCheckInBetween(LocalDate from, LocalDate to) {
        return houseRep.findHousesByCheckInBetween(from, to);
    }

    /**
     * House-ту очуруп жатканда адреси чогу очсун.
     * Бирок ижарасы жок болсо очсун, эгерде ижарасы бар болсо checkout датасын текшерсин.
     * Учурдагы датадан мурун болсо rent_info менен чогу очуп кетсин.
     */
    public void deleteHouseWithAddress(Long houseId) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            em.getTransaction().begin();

            House house = em.find(House.class, houseId);
            if (house == null) {
                throw new RuntimeException("House not found with id: " + houseId);
            }

            List<RentInfo> rents = house.getRentInfos();

            if (rents != null && !rents.isEmpty()) {
                for (RentInfo rent : rents) {
                    // Учурдагы датадан мурун экенин текшерабыз
                    if (rent.getCheckOut().isAfter(LocalDate.now())) {
                        throw new RuntimeException(
                                "House has active rent until: " + rent.getCheckOut()
                        );
                    }
                    // Эгер check out озгорсо, rent_info очурабыз
                    em.remove(rent);
                }
            }

            // Address чогу очот (CascadeType.ALL тукунунан)
            em.remove(house);

            em.getTransaction().commit();
            System.out.println("✅ House and its address deleted successfully");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error deleting house: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}