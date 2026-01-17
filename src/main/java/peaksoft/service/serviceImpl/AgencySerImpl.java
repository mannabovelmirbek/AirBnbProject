package peaksoft.service.serviceImpl;

import peaksoft.entity.Agency;
import peaksoft.repository.AgencyRep;
import peaksoft.repository.repositoryImpl.AgencyRepImpl;
import peaksoft.service.AgencySer;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AgencySerImpl implements AgencySer {
    AgencyRep agencyRep = new AgencyRepImpl();

    @Override
    public void saveAgency(Agency agency) {
        if (!agency.getPhoneNumber().startsWith("+996") || agency.getPhoneNumber().length() != 13) {
            throw new RuntimeException("Error phone number!");
        }
        agencyRep.saveAgency(agency);
    }

    @Override
    public Agency findById(Long id) {
        return agencyRep.findById(id);
    }

    @Override
    public List<Agency> findAll() {
        return agencyRep.findAll();
    }

    @Override
    public void update(Agency agency) {
        agencyRep.update(agency);
    }

    @Override
    public void deleteById(Long id) {
        agencyRep.deleteById(id);
    }

    public Map<String, List<Agency>> groupByRegion() {
        List<Agency> agencies = agencyRep.findAllWithAddress();
        return agencies.stream()
                .collect(Collectors.groupingBy(
                        a -> a.getAddress().getRegion()
                ));
    }
}

