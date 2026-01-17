package peaksoft.service;

import peaksoft.entity.Address;

import java.util.List;

public interface AddressSer {
    List<Address> findAllWithAgency();

    void update(Address address);

    Long countAgenciesByCity(String city);
}
