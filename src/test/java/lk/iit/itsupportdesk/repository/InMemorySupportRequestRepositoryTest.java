package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.ChangeRequest;
import lk.iit.itsupportdesk.model.Incident;
import lk.iit.itsupportdesk.model.ServiceRequest;
import lk.iit.itsupportdesk.model.SupportRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemorySupportRequestRepositoryTest {
    private final SupportRequestRepository repository = new InMemorySupportRequestRepository();

    @Test
    void savesDifferentRequestTypesWithoutOverwritingSampleData() {
        // ID 1 is already taken when the next two requests come in.
        repository.save(new Incident(1L, "Wi-Fi down", "No signal", "OPEN", "Networking"));
        SupportRequest service = repository.save(
                new ServiceRequest(null, "New account", "Email access", "OPEN", "Accounts"));
        SupportRequest change = repository.save(
                new ChangeRequest(null, "Upgrade", "Update browser", "OPEN", "Software"));

        assertNotNull(service.getId());
        assertNotNull(change.getId());
        assertNotEquals(service.getId(), change.getId());
        assertEquals(3, repository.findAll().size());
        assertEquals("INCIDENT", repository.findById(1L).orElseThrow().getRequestType());
        assertEquals("SERVICE_REQUEST", repository.findById(service.getId()).orElseThrow().getRequestType());
        assertEquals("CHANGE_REQUEST", repository.findById(change.getId()).orElseThrow().getRequestType());
    }

    @Test
    void savingTheSameIdUpdatesOneRequest() {
        repository.save(new Incident(4L, "Wi-Fi down", "No signal", "OPEN", "Networking"));
        repository.save(new Incident(4L, "Wi-Fi down", "Signal restored", "CLOSED", "Networking"));

        assertEquals(1, repository.findAll().size());
        assertEquals("CLOSED", repository.findById(4L).orElseThrow().getStatus());
    }

    @Test
    void deletingOneRequestKeepsTheOther() {
        repository.save(new Incident(2L, "Screen", "Flickering", "OPEN", "Hardware"));
        repository.save(new Incident(3L, "Mouse", "Disconnected", "OPEN", "Hardware"));
        repository.deleteById(2L);

        assertTrue(repository.findById(2L).isEmpty());
        assertEquals(1, repository.findAll().size());
        assertEquals("Mouse", repository.findById(3L).orElseThrow().getTitle());
    }
}
