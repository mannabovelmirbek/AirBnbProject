package peaksoft.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import peaksoft.config.HibernateConfig;
import peaksoft.entity.Customer;
import peaksoft.repository.CustomerRep;

import java.util.List;

public class CustomerRepImpl implements CustomerRep {
    @Override
    public void saveCustomer(Customer customer) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(customer);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Customer findById(Long id) {
        EntityManager em = HibernateConfig.getEntityManager();
        Customer customer = em.find(Customer.class, id);
        em.close();
        return customer;
    }

    @Override
    public List<Customer> findAll() {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Customer> customers = em.createQuery(
                "select a from Customer a", Customer.class
        ).getResultList();
        em.close();
        return customers;
    }

    @Override
    public void update(Customer customer) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        em.merge(customer);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void deleteById(Long id) {
        EntityManager em = HibernateConfig.getEntityManager();
        em.getTransaction().begin();
        Customer customer = em.find(Customer.class, id);
        em.remove(customer);
        em.getTransaction().commit();
        em.close();
    }
}
