package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.SupportRequest;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemorySupportRequestRepository implements SupportRequestRepository {

    // All three request types share one set of IDs.
    private final Map<Long, SupportRequest> requests = new HashMap<>();
    private long nextId = 1L;

    @Override
    public synchronized SupportRequest save(SupportRequest request) {
        // Skip IDs already used by sample data.
        if (request.getId() == null) {
            while (requests.containsKey(nextId)) {
                nextId++;
            }
            request.setId(nextId++);
        }
        // Saving an existing ID replaces that request.
        requests.put(request.getId(), request);
        return request;
    }

    @Override
    public synchronized Optional<SupportRequest> findById(Long id) {
        return Optional.ofNullable(requests.get(id));
    }

    @Override
    public synchronized List<SupportRequest> findAll() {
        // Callers can read the list without changing the map.
        return List.copyOf(requests.values());
    }

    @Override
    public synchronized void deleteById(Long id) {
        requests.remove(id);
    }
}
