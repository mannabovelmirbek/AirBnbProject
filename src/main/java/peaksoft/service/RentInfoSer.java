package peaksoft.service;

import peaksoft.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public interface RentInfoSer {
    List<RentInfo> findByCheckOutBetween(
            LocalDate from,
            LocalDate to
    );

    Long getRentedHouseCountToday(Long agencyId);
}
