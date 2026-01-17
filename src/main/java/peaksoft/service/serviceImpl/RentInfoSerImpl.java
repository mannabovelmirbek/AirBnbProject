package peaksoft.service.serviceImpl;

import peaksoft.entity.RentInfo;
import peaksoft.repository.RentInfoRep;
import peaksoft.repository.repositoryImpl.RentInfoRepImpl;
import peaksoft.service.RentInfoSer;

import java.time.LocalDate;
import java.util.List;

public class RentInfoSerImpl implements RentInfoSer {
    RentInfoRep rentInfoRep = new RentInfoRepImpl();

    @Override
    public List<RentInfo> findByCheckOutBetween(LocalDate from, LocalDate to) {
        return rentInfoRep.findByCheckOutBetween(from, to);

    }

    public Long getRentedHouseCountToday(Long agencyId) {
        return rentInfoRep.countRentedHousesTodayByAgencyId(agencyId);
    }
}
