package peaksoft.repository;

import peaksoft.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public interface RentInfoRep {
    List<RentInfo> findByCheckOutBetween(
            LocalDate from,
            LocalDate to
    );

    Long countRentedHousesTodayByAgencyId(Long agencyId);
}
