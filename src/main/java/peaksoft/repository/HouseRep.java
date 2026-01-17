package peaksoft.repository;

import peaksoft.entity.House;

import java.time.LocalDate;
import java.util.List;

public interface HouseRep {
    void save(House house);

    House findById(Long id);

    List<House> findAll();

    void update(House house);

    void delete(House house);

    //read
    List<House> findHouseByRegion(String region);

    List<House> findHouseByAgencyId(Long agencyId);

    List<House> findHousesByOwnerId(Long ownerId);

    List<House> findHousesByCheckInBetween(
            LocalDate from, LocalDate to
    );
}
