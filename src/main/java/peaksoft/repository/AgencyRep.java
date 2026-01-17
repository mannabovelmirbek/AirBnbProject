package peaksoft.repository;

import peaksoft.entity.Agency;

import java.util.List;

public interface AgencyRep {
    void saveAgency(Agency agency);

    Agency findById(Long id);

    List<Agency> findAll();

    void update(Agency agency);

    void deleteById(Long id);

    List<Agency> findAllWithAddress();
}
