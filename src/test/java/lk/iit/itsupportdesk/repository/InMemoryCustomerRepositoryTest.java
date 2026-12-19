package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.Customer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryCustomerRepositoryTest {
    private final CustomerRepository repository = new InMemoryCustomerRepository();

    @Test
    void savesAndFindsCustomerByGeneratedId() {
        Customer saved = repository.save(new Customer(null, "Alex", "alex@example.com"));
        assertNotNull(saved.getId());
        assertEquals("Alex", repository.findById(saved.getId()).orElseThrow().getName());
    }

    @Test
    void generatedIdsSkipExistingCustomers() {
        repository.save(new Customer(1L, "Alex", "alex@example.com"));
        Customer second = repository.save(new Customer(null, "Sam", "sam@example.com"));
        assertNotEquals(1L, second.getId());
        assertEquals(2, repository.findAll().size());
        assertEquals("Alex", repository.findById(1L).orElseThrow().getName());
    }

    @Test
    void updatesAnExistingCustomerWithoutAddingADuplicate() {
        repository.save(new Customer(7L, "Alex", "alex@example.com"));
        repository.save(new Customer(7L, "Alex", "new@example.com"));
        assertEquals(1, repository.findAll().size());
        assertEquals("new@example.com", repository.findById(7L).orElseThrow().getEmail());
    }

    @Test
    void deletionRemovesTheCustomerFromBothLookups() {
        repository.save(new Customer(4L, "Kim", "kim@example.com"));
        repository.deleteById(4L);
        assertTrue(repository.findById(4L).isEmpty());
        assertTrue(repository.findAll().isEmpty());
    }
}
