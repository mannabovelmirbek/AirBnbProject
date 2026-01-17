package peaksoft.service;

import peaksoft.entity.Owner;

import java.util.List;

public interface OwnerSer {
    void save(Owner owner);

    Owner findById(Long id);

    void delete(Owner owner);

    List<Owner> findAll();

    List<Owner> findOwnersByAgencyId(Long agencyId);
}
