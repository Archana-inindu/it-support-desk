package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.Agent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryAgentRepositoryTest {
    private final AgentRepository repository = new InMemoryAgentRepository();

    @Test
    void assignsDifferentIdsAndSkipsExistingAgents() {
        repository.save(new Agent(1L, "Sam", "Networking", true));
        Agent alex = repository.save(new Agent(null, "Alex", "Hardware", false));
        Agent kim = repository.save(new Agent(null, "Kim", "Software", true));

        assertNotNull(alex.getId());
        assertNotNull(kim.getId());
        assertNotEquals(alex.getId(), kim.getId());
        assertEquals("Sam", repository.findById(1L).orElseThrow().getName());
        assertEquals("Hardware", repository.findById(alex.getId()).orElseThrow().getSkill());
        assertEquals(3, repository.findAll().size());
    }

    @Test
    void updatesSkillAndAvailabilityWithoutAddingAnotherAgent() {
        repository.save(new Agent(7L, "Sam", "Hardware", true));
        repository.save(new Agent(7L, "Sam", "Networking", false));

        Agent updated = repository.findById(7L).orElseThrow();
        assertFalse(updated.isAvailable());
        assertEquals("Networking", updated.getSkill());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void deletesOnlyTheRequestedAgent() {
        repository.save(new Agent(1L, "Alex", "Hardware", true));
        repository.save(new Agent(2L, "Kim", "Software", false));
        repository.deleteById(1L);

        assertTrue(repository.findById(1L).isEmpty());
        assertEquals(1, repository.findAll().size());
        assertEquals("Kim", repository.findById(2L).orElseThrow().getName());
    }

    @Test
    void emptyRepositoryReturnsEmptyResults() {
        assertTrue(repository.findAll().isEmpty());
        assertTrue(repository.findById(99L).isEmpty());
    }
}
