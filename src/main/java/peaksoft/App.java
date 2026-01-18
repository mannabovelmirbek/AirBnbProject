package peaksoft;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.*;
import peaksoft.enums.FamilyStatus;
import peaksoft.enums.Gender;
import peaksoft.enums.HouseType;
import peaksoft.service.OwnerSer;
import peaksoft.service.serviceImpl.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {

        AgencySerImpl agencyService = new AgencySerImpl();
        AddressSerImpl addressService = new AddressSerImpl();
        OwnerSerImpl ownerService = new OwnerSerImpl();
        HouseSerImpl houseService = new HouseSerImpl();
        CustomerSerImpl customerService = new CustomerSerImpl();
        RentInfoSerImpl rentInfoService = new RentInfoSerImpl();


        setupTestData();

        ownerService.assignOwnerToAgency(1L, 1L);
        ownerService.assignOwnerToAgency(2L, 1L);
        ownerService.assignOwnerToAgency(1L, 2L);

        testAgencyMethods(agencyService, addressService);
        testOwnerMethods(ownerService);
        testHouseMethods(houseService);
        testCustomerMethods(customerService);
        testRentInfoMethods(rentInfoService);
    }

    private static void setupTestData() {
        EntityManager em = HibernateConfig.getEntityManager();
        try {
            em.getTransaction().begin();

            Address addr1 = new Address(null, "Bishkek", "Chui", "Manas 123", null, null);
            Address addr2 = new Address(null, "Osh", "Osh", "Lenin 456", null, null);
            Address addr3 = new Address(null, "Bishkek", "Chui", "Chui 789", null, null);
            Address addr4 = new Address(null, "Jalal-Abad", "Jalal-Abad", "Toktogul 111", null, null);
            em.persist(addr1);
            em.persist(addr2);
            em.persist(addr3);
            em.persist(addr4);

            Agency agency1 = new Agency(null, "PeakSoft Agency", "+996700000001", addr1, null, null);
            Agency agency2 = new Agency(null, "Dream House", "+996550000002", addr2, null, null);
            em.persist(agency1);
            em.persist(agency2);

            Owner owner1 = new Owner(null, "Asan", "Asanov", "asan@mail.com",
                    LocalDate.of(1990, 5, 10), Gender.MALE, null, null);
            Owner owner2 = new Owner(null, "Aizada", "Aizadova", "aizada@mail.com",
                    LocalDate.of(1985, 3, 15), Gender.FEMALE, null, null);
            em.persist(owner1);
            em.persist(owner2);

            House house1 = new House(null, HouseType.HOUSE, BigDecimal.valueOf(500),
                    4.5, "Big house", 4, true, addr3, null, owner1);
            House house2 = new House(null, HouseType.APARTMENT, BigDecimal.valueOf(300),
                    4.0, "Cozy apartment", 2, false, addr4, null, owner2);
            em.persist(house1);
            em.persist(house2);
            Customer customer1 = new Customer(null, "Aibek", "Aibekov", "aibek@mail.com",
                    LocalDate.of(2000, 1, 1), Gender.MALE,
                    "Kyrgyz", FamilyStatus.UNMARRIED, null);
            Customer customer2 = new Customer(null, "Gulnara", "Sultanova", "gulnara@mail.com",
                    LocalDate.of(1995, 6, 20), Gender.FEMALE,
                    "Kyrgyz", FamilyStatus.MARRIED, null);
            em.persist(customer1);
            em.persist(customer2);
            RentInfo rent1 = new RentInfo(null, LocalDate.now().minusDays(30),
                    LocalDate.now().minusDays(1), owner1, house1, customer1, agency1);
            RentInfo rent2 = new RentInfo(null, LocalDate.now().minusDays(10),
                    LocalDate.now().plusDays(20), owner2, house2, customer2, agency2);
            em.persist(rent1);
            em.persist(rent2);

            em.getTransaction().commit();
            System.out.println("Test data created successfully!");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Error creating test data: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    private static void testAgencyMethods(AgencySerImpl agencyService, AddressSerImpl addressService) {
        Map<String, List<Agency>> byRegion = agencyService.groupByRegion();
        System.out.println("Agencies grouped by region:");
        byRegion.forEach((region, agencies) -> {
            System.out.println("  Region: " + region);
            agencies.forEach(a -> System.out.println("    - " + a.getName()));
        });
        System.out.println("\nAddresses with their agencies:");
        List<Address> addresses = addressService.findAllWithAgency();
        addresses.forEach(addr -> {
            if (addr.getAgency() != null) {
                System.out.println("  " + addr.getStreet() + " -> " + addr.getAgency().getName());
            }
        });
        Long bishkekCount = addressService.countAgenciesByCity("Bishkek");
        System.out.println("\nAgencies in Bishkek: " + bishkekCount);

        System.out.println();
    }

    private static void testOwnerMethods(OwnerSerImpl ownerService) {
        System.out.println("Owners with ages:");
        ownerService.printOwnerNamesAndAges();
        List<Owner> agencyOwners = ownerService.findOwnersByAgencyId(1L);
        System.out.println("\nOwners in agency 1: " + agencyOwners.size());
        System.out.println();
    }

    private static void testHouseMethods(HouseSerImpl houseService) {
        List<House> chuiHouses = houseService.findHouseByRegion("Chui");
        System.out.println("Houses in Chui region: " + chuiHouses.size());
        chuiHouses.forEach(h -> System.out.println("  - " + h.getDescription()));
        List<House> ownerHouses = houseService.findHousesByOwnerId(1L);
        System.out.println("\nHouses of owner 1: " + ownerHouses.size());
        List<House> agencyHouses = houseService.findHouseByAgencyId(1L);
        System.out.println("Houses rented through agency 1: " + agencyHouses.size());
        List<House> housesInPeriod = houseService.findHousesByCheckInBetween(
                LocalDate.now().minusDays(40), LocalDate.now());
        System.out.println("Houses checked in during last 40 days: " + housesInPeriod.size());

        System.out.println();
    }

    private static void testCustomerMethods(CustomerSerImpl customerService) {
        List<Customer> customers = customerService.findAll();
        System.out.println("Total customers: " + customers.size());
        customers.forEach(c -> System.out.println("  - " + c.getFirstName() + " " + c.getLastName()));

        System.out.println();
    }

    private static void testRentInfoMethods(RentInfoSerImpl rentInfoService) {
        List<RentInfo> checkouts = rentInfoService.findByCheckOutBetween(
                LocalDate.now().minusDays(5), LocalDate.now().plusDays(30));
        System.out.println("Rent infos with checkout in next 30 days: " + checkouts.size());
        Long rentedToday = rentInfoService.getRentedHouseCountToday(2L);
        System.out.println("Houses rented today via agency 2: " + rentedToday);

        System.out.println();
    }


}