package peaksoft.repository;

import peaksoft.entity.Address;

import java.util.List;

public interface AddressRep {
    List<Address> findAllWithAgency();

    void update(Address address);

    Long countAgenciesByCity(String city);

    boolean existsByStreetExceptId(String street, Long id);
}
