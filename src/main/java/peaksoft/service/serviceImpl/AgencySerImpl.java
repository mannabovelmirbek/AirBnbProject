package peaksoft.service.serviceImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.Address;
import peaksoft.entity.Agency;
import peaksoft.entity.RentInfo;
import peaksoft.repository.AgencyRep;
import peaksoft.repository.repositoryImpl.AgencyRepImpl;
import peaksoft.service.AgencySer;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AgencySerImpl implements AgencySer {
    AgencyRep agencyRep = new AgencyRepImpl();

    /**
     * Agency тузулуп жатканда адреси кошо тузулсун!
     * Constraint: phoneNumber (+996) and length(13)
     */
    @Override
    public void saveAgency(Agency agency) {
        if (!agency.getPhoneNumber().startsWith("+996") ||
                agency.getPhoneNumber().length() != 13) {
            throw new RuntimeException("Phone number must start with +996 and be 13 characters long!");
        }

        if (agency.getAddress() == null) {
            throw new RuntimeException("Agency must have an address!");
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
        if (!agency.getPhoneNumber().startsWith("+996") ||
                agency.getPhoneNumber().length() != 13) {
            throw new RuntimeException("Phone number must start with +996 and be 13 characters long!");
        }
        agencyRep.update(agency);
    }

    /**
     * Agency очкондо адреси жана rent_info кошо очсун
     */
    @Override
    public void deleteById(Long id) {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            em.getTransaction().begin();

            Agency agency = em.find(Agency.class, id);
            if (agency == null) {
                throw new RuntimeException("Agency not found with id: " + id);
            }

            // RentInfo-лорду очурабыз (CASCADE.REMOVE тукунунан автоматтык)
            List<RentInfo> rentInfos = agency.getRentInfos();
            if (rentInfos != null) {
                for (RentInfo rentInfo : rentInfos) {
                    em.remove(rentInfo);
                }
            }

            // Address чогу очот (CascadeType.ALL тукунунан)
            em.remove(agency);

            em.getTransaction().commit();
            System.out.println("✅ Agency, its address and rent_infos deleted successfully");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error deleting agency: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Ар бир регион жана ошол региондун агентсволары баары чыксын
     * Map<String, List<Agency>> groupByRegion
     */
    public Map<String, List<Agency>> groupByRegion() {
        List<Agency> agencies = agencyRep.findAllWithAddress();
        return agencies.stream()
                .filter(a -> a.getAddress() != null)
                .collect(Collectors.groupingBy(
                        a -> a.getAddress().getRegion()
                ));
    }

    /**
     * Agency тузулуп жатканда адреси кошо тузулсун!
     */
    public void saveAgencyWithAddress(Agency agency, Address address) {
        if (!agency.getPhoneNumber().startsWith("+996") ||
                agency.getPhoneNumber().length() != 13) {
            throw new RuntimeException("Phone number must start with +996 and be 13 characters long!");
        }

        EntityManager em = HibernateConfig.getEntityManager();
        try {
            em.getTransaction().begin();

            // Адрести сактайбыз
            em.persist(address);

            // Agency-ге адрести коебыз
            agency.setAddress(address);
            em.persist(agency);

            em.getTransaction().commit();
            System.out.println("✅ Agency with address saved successfully");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error saving agency with address: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}