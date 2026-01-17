package peaksoft.service.serviceImpl;

import peaksoft.entity.House;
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
}
