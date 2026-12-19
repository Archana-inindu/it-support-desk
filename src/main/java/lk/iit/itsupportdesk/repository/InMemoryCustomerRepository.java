package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryCustomerRepository implements CustomerRepository {

    private final Map<Long, Customer> customers = new HashMap<>();
    private long nextId = 1L;

    @Override
    public synchronized Customer save(Customer customer) {
        // Skip IDs already used by sample data.
        if (customer.getId() == null) {
            while (customers.containsKey(nextId)) {
                nextId++;
            }
            customer.setId(nextId++);
        }
        customers.put(customer.getId(), customer);
        return customer;
    }

    @Override
    public synchronized Optional<Customer> findById(Long id) {
        return Optional.ofNullable(customers.get(id));
    }

    @Override
    public synchronized List<Customer> findAll() {
        return List.copyOf(customers.values());
    }

    @Override
    public synchronized void deleteById(Long id) {
        customers.remove(id);
    }
}
