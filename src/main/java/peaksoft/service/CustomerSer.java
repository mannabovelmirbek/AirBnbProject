package peaksoft.service;

import peaksoft.entity.Customer;

import java.util.List;

public interface CustomerSer {
    void saveCustomer(Customer customer);

    Customer findById(Long id);

    List<Customer> findAll();

    void update(Customer customer);

    void deleteById(Long id);
}
