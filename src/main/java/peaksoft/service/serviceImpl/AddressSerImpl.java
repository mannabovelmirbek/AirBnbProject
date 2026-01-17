package peaksoft.service.serviceImpl;

import peaksoft.entity.Address;
import peaksoft.repository.AddressRep;
import peaksoft.repository.repositoryImpl.AddressRepImpl;
import peaksoft.service.AddressSer;

import java.util.List;

public class AddressSerImpl implements AddressSer {
    private final AddressRep addressRep = new AddressRepImpl();

    @Override
    public List<Address> findAllWithAgency() {
        return addressRep.findAllWithAgency();
    }

    @Override
    public void update(Address address) {
        if (addressRep.existsByStreetExceptId(
                address.getStreet(),
                address.getId()
        )) {
            throw new RuntimeException("Street must be unique");
        }
        addressRep.update(address);
    }

    @Override
    public Long countAgenciesByCity(String city) {
        return addressRep.countAgenciesByCity(city);
    }

}
