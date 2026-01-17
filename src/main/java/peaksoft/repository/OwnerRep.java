package peaksoft.repository;

import peaksoft.entity.Customer;
import peaksoft.entity.Owner;

import java.util.List;

public interface OwnerRep {

    void save(Owner owner);

    Owner findById(Long id);

    void delete(Owner owner);

    List<Owner> findAll();

    List<Owner> findOwnersByAgencyId(Long agencyId);
}
