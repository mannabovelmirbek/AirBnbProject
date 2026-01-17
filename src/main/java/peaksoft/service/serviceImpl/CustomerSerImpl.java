package peaksoft.service.serviceImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.Agency;
import peaksoft.entity.Customer;
import peaksoft.entity.House;
import peaksoft.entity.RentInfo;
import peaksoft.repository.CustomerRep;
import peaksoft.repository.repositoryImpl.CustomerRepImpl;
import peaksoft.service.CustomerSer;

import java.time.LocalDate;
import java.util.List;

public class CustomerSerImpl implements CustomerSer {
    CustomerRep customerRep = new CustomerRepImpl();

    @Override
    public void saveCustomer(Customer customer) {
        customerRep.saveCustomer(customer);
    }

    @Override
    public Customer findById(Long id) {
        return customerRep.findById(id);
    }

    @Override
    public List<Customer> findAll() {
        return customerRep.findAll();
    }

    @Override
    public void update(Customer customer) {
        customerRep.update(customer);
    }

    @Override
    public void deleteById(Long id) {
        customerRep.deleteById(id);
    }

    public void saveCustomerWithRent(
            Customer customer,
            Long houseId,
            Long agencyId,
            LocalDate checkIn,
            LocalDate checkOut
    ) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(customer);
        House house = em.find(House.class, houseId);
        Agency agency = em.find(Agency.class, agencyId);

        RentInfo rentInfo = new RentInfo();
        rentInfo.setCustomer(customer);
        rentInfo.setHouse(house);
        rentInfo.setAgency(agency);
        rentInfo.setOwner(house.getOwner());
        rentInfo.setCheckIn(checkIn);
        rentInfo.setCheckOut(checkOut);

        em.persist(rentInfo);

        em.getTransaction().commit();
        em.close();


    }

    public void rentHouse(
            Long customerId,
            Long houseId,
            Long agencyId,
            LocalDate checkIn,
            LocalDate checkOut

    ) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();

        Customer customer = em.find(Customer.class, customerId);
        House house = em.find(House.class, houseId);
        Agency agency = em.find(Agency.class, agencyId);

        RentInfo rentInfo = new RentInfo();
        rentInfo.setCustomer(customer);
        rentInfo.setHouse(house);
        rentInfo.setAgency(agency);
        rentInfo.setOwner(house.getOwner());
        rentInfo.setCheckIn(checkIn);
        rentInfo.setCheckOut(checkOut);

        em.persist(rentInfo);

        em.getTransaction().commit();
        em.close();
    }

    public void deleteCustomer(Long customerId) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        Customer customer = em.find(Customer.class, customerId);
        List<RentInfo> rents = customer.getRentInfos();

        if (rents == null || rents.isEmpty()) {
            em.remove(customer);
        } else {
            boolean canDelete = true;

            for (RentInfo rent : rents) {
                if (rent.getCheckOut().isAfter(LocalDate.now())) {
                    canDelete = false;
                    break;
                }
            }
            if (canDelete) {
                for (RentInfo rent : rents) {
                    em.remove(rent);
                }
                em.remove(customer);
            } else {
                throw new RuntimeException(
                        "Customer has active rent"
                );
            }
        }
        em.getTransaction().commit();
        em.close();
    }
}
