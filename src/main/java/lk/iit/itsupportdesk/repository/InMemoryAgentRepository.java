package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.Agent;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryAgentRepository implements AgentRepository {

    private final Map<Long, Agent> agents = new HashMap<>();
    private long nextId = 1L;

    @Override
    public synchronized Agent save(Agent agent) {
        // Skip IDs already used by sample data.
        if (agent.getId() == null) {
            while (agents.containsKey(nextId)) {
                nextId++;
            }
            agent.setId(nextId++);
        }
        agents.put(agent.getId(), agent);
        return agent;
    }

    @Override
    public synchronized Optional<Agent> findById(Long id) {
        return Optional.ofNullable(agents.get(id));
    }

    @Override
    public synchronized List<Agent> findAll() {
        return List.copyOf(agents.values());
    }

    @Override
    public synchronized void deleteById(Long id) {
        agents.remove(id);
    }
}
