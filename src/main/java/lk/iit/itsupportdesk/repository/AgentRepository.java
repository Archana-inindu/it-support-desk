package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.Agent;

import java.util.List;
import java.util.Optional;

public interface AgentRepository {
    Agent save(Agent agent);

    Optional<Agent> findById(Long id);

    List<Agent> findAll();

    void deleteById(Long id);
}
