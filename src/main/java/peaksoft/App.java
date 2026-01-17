package peaksoft;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.*;

import java.math.BigDecimal;
import java.time.LocalDate;


public class App {
    public static void main(String[] args) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();

        // 1️⃣ ADDRESS
        Address address = new Address();
        address.setCity("Bishkek");
        address.setRegion("Chui");
        address.setStreet("Manas 123");
        em.persist(address);

        // 2️⃣ AGENCY
        Agency agency = new Agency();
        agency.setName("PeakSoft Agency");
        agency.setPhoneNumber("+996700000000");
        agency.setAddress(address);
        em.persist(agency);

        // 3️⃣ OWNER
        Owner owner = new Owner();
        owner.setFirstName("Asan");
        owner.setLastName("Asanov");
        owner.setEmail("asan@mail.com");
        owner.setDateOfBirth(LocalDate.of(1990, 5, 10));
        em.persist(owner);

        // 4️⃣ HOUSE
        House house = new House();
        house.setDescription("Big house");
        house.setRoom(4);
        house.setPrice(BigDecimal.valueOf(500));
        house.setOwner(owner);
        house.setAddress(address);
        em.persist(house);

        // 5️⃣ CUSTOMER
        Customer customer = new Customer();
        customer.setFirstName("Aibek");
        customer.setLastName("Aibekov");
        customer.setEmail("aibek@mail.com");
        customer.setDateOfBirth(LocalDate.of(2000, 1, 1));
        em.persist(customer);

        // 6️⃣ RENT INFO
        RentInfo rentInfo = new RentInfo();
        rentInfo.setCustomer(customer);
        rentInfo.setHouse(house);
        rentInfo.setAgency(agency);
        rentInfo.setOwner(owner);
        rentInfo.setCheckIn(LocalDate.now().minusDays(10));
        rentInfo.setCheckOut(LocalDate.now().minusDays(1));
        em.persist(rentInfo);

        em.getTransaction().commit();
        em.close();

        System.out.println("TEST SUCCESSFULLY FINISHED");

    }
}
