package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.Customer;
import java.util.Optional;
import java.util.List;



public interface CustomerRepository {

    // save or update a customer
    Customer save(Customer customer);

    // find a customer using their id
    Optional<Customer> findById(Long id);

    // get all customers
    List<Customer> findAll();

    // delete a customer using their id
    void deleteById(Long id);
}
